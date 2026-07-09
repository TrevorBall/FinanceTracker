package com.trevor.financetracker.ui

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch
import com.trevor.financetracker.R
import com.trevor.financetracker.databinding.FragmentDashboardBinding
import com.trevor.financetracker.formatters.CurrencyFormatter
import com.trevor.financetracker.viewmodel.TransactionViewModel

class DashboardFragment : Fragment(R.layout.fragment_dashboard) {

    private var _binding: FragmentDashboardBinding? = null
    private val binding
        get() = checkNotNull(_binding)

    private val transactionViewModel: TransactionViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentDashboardBinding.bind(view)

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                transactionViewModel.transactions.collect {
                    updateDashboard()
                }
            }
        }
    }

    private fun updateDashboard() {
        binding.currentBalanceAmountTextView.text =
            CurrencyFormatter.format(transactionViewModel.balance)

        binding.totalDepositsAmountTextView.text =
            CurrencyFormatter.format(transactionViewModel.totalIncome)

        binding.totalSpentAmountTextView.text =
            CurrencyFormatter.format(transactionViewModel.totalExpenses)

        // Temporary until we build the Goals feature
        binding.savedGoalsAmountTextView.text =
            CurrencyFormatter.format(0.0)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}