package com.amar.banktest.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import com.amar.banktest.R
import com.amar.banktest.databinding.ActivityTransactionListBinding
import com.amar.banktest.models.CategoryItem
import com.amar.banktest.models.Resource
import com.amar.banktest.models.TransactionItem
import com.amar.banktest.ui.adapters.CategoryRecyclerViewAdapter
import com.amar.banktest.ui.adapters.OnCategoryItemClicked
import com.amar.banktest.ui.adapters.OnTransactionItemClicked
import com.amar.banktest.ui.adapters.TransactionsRecyclerViewAdapter
import com.amar.banktest.viewmodels.TransactionsViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import kotlin.getValue

@AndroidEntryPoint
class TransactionListActivity : AppCompatActivity() {

    lateinit var binding: ActivityTransactionListBinding

    var transactionsAdapter: TransactionsRecyclerViewAdapter? = null
    var transactionList = mutableListOf<TransactionItem>()

    var categoriesAdapter: CategoryRecyclerViewAdapter? = null
    var categoriesList = mutableListOf<CategoryItem>()

    private val transactionsViewModel: TransactionsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityTransactionListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        transactionsAdapter = TransactionsRecyclerViewAdapter(transactionList, object: OnTransactionItemClicked {
            override fun onTransactionClicked(transactionItem: TransactionItem) {
                val intent = Intent(this@TransactionListActivity, TransactionDetailsActivity::class.java)
                startActivity(intent)
            }

        })
        binding.transactionsRecyclerView.adapter = transactionsAdapter

        binding.backIcon.setOnClickListener {
            finish()
        }

        observeTransactions()

        binding.errorView.setOnClickListener {
            transactionsViewModel.fetchTransactions()
        }

        transactionsViewModel.fetchTransactions()

        categoriesList.add(CategoryItem("Water", true))
        categoriesList.add(CategoryItem("Internet", false))
        categoriesList.add(CategoryItem("Mobile", false))
        categoriesList.add(CategoryItem("Electricity", false))

        categoriesAdapter = CategoryRecyclerViewAdapter(applicationContext, categoriesList, object: OnCategoryItemClicked {
            override fun onCategoryClicked(position: Int) {
                categoriesList.forEach {
                    it.is_selected = false
                }
                categoriesList[position].is_selected = true
                categoriesAdapter?.notifyDataSetChanged()
            }

        })
        binding.categoriesRecyclerView.adapter = categoriesAdapter
    }

    private fun observeTransactions() {
        lifecycleScope.launch {
            transactionsViewModel.transactions.collect { resource ->
                when (resource) {
                    is Resource.Loading -> {
                        binding.progressBar.isVisible = true
                        binding.errorView.isVisible = false
                    }
                    is Resource.Success -> {
                        binding.progressBar.isVisible = false
                        binding.errorView.isVisible = false
                        transactionList = resource.data as MutableList<TransactionItem>
                        transactionsAdapter?.setData(transactionList)
                    }
                    is Resource.Error -> {
                        binding.errorView.isVisible = true
                        binding.progressBar.isVisible = false
                    }
                }
            }
        }
    }
}