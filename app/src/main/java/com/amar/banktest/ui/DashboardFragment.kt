package com.amar.banktest.ui

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.Menu
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.amar.banktest.R
import com.amar.banktest.databinding.FragmentDashboardBinding
import com.amar.banktest.models.Card
import com.amar.banktest.models.MenuItem
import com.amar.banktest.models.Resource
import com.amar.banktest.models.applyScaleEffect
import com.amar.banktest.models.snapToCenter
import com.amar.banktest.ui.adapters.CardRecyclerViewAdapter
import com.amar.banktest.ui.adapters.MenuRecyclerViewAdapter
import com.amar.banktest.ui.adapters.OnMenuItemClicked
import com.amar.banktest.ui.adapters.OverlapDecoration
import com.amar.banktest.viewmodels.CardViewModel
import com.amar.banktest.viewmodels.UserViewModel
import com.bumptech.glide.Glide
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import kotlin.getValue

@AndroidEntryPoint
class DashboardFragment : Fragment() {

    lateinit var binding: FragmentDashboardBinding

    private val userViewModel: UserViewModel by viewModels()
    private val cardViewModel: CardViewModel by viewModels()

    var cardsAdapter: CardRecyclerViewAdapter? = null
    var menuItemsAdapter: MenuRecyclerViewAdapter? = null
    var cards = mutableListOf<Card>()
    var menuItems = mutableListOf<MenuItem>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentDashboardBinding.inflate(layoutInflater)

        cardsAdapter = CardRecyclerViewAdapter(cards)
        binding.cardsRecyclerView.adapter = cardsAdapter

        setupRecyclerView()

        menuItems.add(MenuItem(1,"Account and Card", R.drawable.ic_wallet))
        menuItems.add(MenuItem(2, "Transfer", R.drawable.ic_transfer))
        menuItems.add(MenuItem(3, "Withdraw", R.drawable.ic_credit_card))
        menuItems.add(MenuItem(4,"Mobile Prepaid", R.drawable.ic_prepaid))
        menuItems.add(MenuItem(5,"Pay the bill", R.drawable.ic_bill))
        menuItems.add(MenuItem(6,"Save online", R.drawable.ic_save))
        menuItems.add(MenuItem(7, "Credit card", R.drawable.ic_credit_card_menu))
        menuItems.add(MenuItem(8, "Transaction report", R.drawable.ic_report))
        menuItems.add(MenuItem(9,"Beneficiary", R.drawable.ic_beneficiary))

        menuItemsAdapter = MenuRecyclerViewAdapter(menuItems, object: OnMenuItemClicked {
            override fun onMenuClicked(menuItem: MenuItem) {
                if (menuItem.id == 8) {
                    openPaymentHistory()
                }
            }

        })
        binding.menuRecyclerView.adapter = menuItemsAdapter

        observeUsers()
        observeCards()

        binding.errorView.setOnClickListener {
            getData()
        }

        binding.userImage.setOnClickListener {
            showLogOutPopUp()
        }

        getData()

        return binding.root
    }

    fun openPaymentHistory() {
        val intent = Intent(activity, TransactionListActivity::class.java)
        startActivity(intent)
    }

    private fun setupRecyclerView() {

        val layoutManager = LinearLayoutManager(activity, RecyclerView.VERTICAL, false)
        binding.cardsRecyclerView.layoutManager = layoutManager

        binding.cardsRecyclerView.clipToPadding = false
        binding.cardsRecyclerView.overScrollMode = View.OVER_SCROLL_NEVER

        binding.cardsRecyclerView.post {

            val recyclerHeight = binding.cardsRecyclerView.height
            val cardHeight = resources.getDimensionPixelSize(R.dimen.card_height)

            val verticalPadding = (recyclerHeight - cardHeight) / 2
            binding.cardsRecyclerView.setPadding(0, verticalPadding, 0, verticalPadding)

            binding.cardsRecyclerView.addItemDecoration(
                OverlapDecoration(overlapHeight  = (cardHeight * 0.90f).toInt())
            )
        }

        binding.cardsRecyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener() {

            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                super.onScrollStateChanged(recyclerView, newState)

                if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                    recyclerView.snapToCenter()
                }
            }

            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                recyclerView.applyScaleEffect()
            }
        })
    }

    fun getData() {
        lifecycleScope.launch {
            userViewModel.fetchUsers()
            cardViewModel.fetchCards()
        }
    }

    private fun observeUsers() {
        lifecycleScope.launch {
            userViewModel.users.collect { resource ->
                when (resource) {
                    is Resource.Loading -> {
                        // showLoadingSpinner() or start shimmer
                    }
                    is Resource.Success -> {
                        val user = resource.data.get(0)
                        binding.titleTV.text = "Hi, ${user.name}"
                        Glide.with(requireContext()).load(user.avatar)
                            .circleCrop()
                            .into(binding.userImage)
                    }
                    is Resource.Error -> {
                        // Handle error (e.g., Toast or snackbar)
                        //showErrorMessage(resource.message)
                    }
                }
            }
        }
    }

    private fun observeCards() {
        lifecycleScope.launch {
            cardViewModel.cards.collect { resource ->
                when (resource) {
                    is Resource.Loading -> {
                        binding.cardsProgressBar.isVisible = true
                        binding.errorView.isVisible = false
                    }
                    is Resource.Success -> {
                        binding.cardsProgressBar.isVisible = false
                        binding.errorView.isVisible = false
                        cards = resource.data as MutableList<Card>
                        cardsAdapter?.setData(cards.subList(0, 3))
                    }
                    is Resource.Error -> {
                        binding.errorView.isVisible = true
                        binding.cardsProgressBar.isVisible = false
                    }
                }
            }
        }
    }

    fun showLogOutPopUp() {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Logout")
            .setMessage("Are you sure you want to log out of BankTest?")
            .setNeutralButton("Cancel") { dialog, _ ->
                dialog.dismiss()
            }
            .setPositiveButton("Logout") { _, _ ->
                performLogout()
            }
            // Apply one of your red shades for the "Logout" action
            .show()
    }

    private fun performLogout() {
        userViewModel.logOutUser()

        val intent = Intent(activity, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
    }

    companion object {

        @JvmStatic
        fun newInstance() =
            DashboardFragment().apply {
                arguments = Bundle().apply {

                }
            }
    }
}