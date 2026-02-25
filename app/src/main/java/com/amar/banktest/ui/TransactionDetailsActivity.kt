package com.amar.banktest.ui

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import com.amar.banktest.R
import com.amar.banktest.databinding.ActivityTransactionDetailsBinding
import com.amar.banktest.models.Helper
import com.amar.banktest.models.Resource
import com.amar.banktest.models.TransactionDetails
import com.amar.banktest.viewmodels.TransactionsViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import kotlin.getValue

@AndroidEntryPoint
class TransactionDetailsActivity : AppCompatActivity() {

    lateinit var binding: ActivityTransactionDetailsBinding
    private val transactionsViewModel: TransactionsViewModel by viewModels()

    var transactionDetails: TransactionDetails? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityTransactionDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        observeTransactionDetails()
        transactionsViewModel.fetchTransactionDetails()

        binding.errorView.setOnClickListener {
            transactionsViewModel.fetchTransactionDetails()
        }

        binding.backIcon.setOnClickListener {
            finish()
        }
    }

    private fun observeTransactionDetails() {
        lifecycleScope.launch {
            transactionsViewModel.transactionDetails.collect { resource ->
                when (resource) {
                    is Resource.Loading -> {
                        binding.progressBar.isVisible = true
                        binding.errorView.isVisible = false
                        binding.cardView.isVisible = false
                    }
                    is Resource.Success -> {
                        binding.progressBar.isVisible = false
                        binding.cardView.isVisible = true
                        binding.errorView.isVisible = false
                        transactionDetails = resource.data[0]
                        showData()
                    }
                    is Resource.Error -> {
                        binding.errorView.isVisible = true
                        binding.progressBar.isVisible = false
                    }
                }
            }
        }
    }

    fun showData() {
        binding.nameTV.text = transactionDetails?.name
        binding.addressTV.text = "${transactionDetails?.street}\n${transactionDetails?.city}"
        binding.phoneTV.text = transactionDetails?.phone
        binding.codeTV.text = transactionDetails?.transactionId
        binding.fromTV.text = Helper.formatDate(transactionDetails?.createdAt ?: "")
        binding.toTV.text = Helper.formatDate(transactionDetails?.createdAt ?: "")
        binding.totalTV.text = transactionDetails?.amount
    }
}