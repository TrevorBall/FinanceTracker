package com.trevor.financetracker.ui

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch
import com.trevor.financetracker.R
import com.trevor.financetracker.adapter.TransactionAdapter
import com.trevor.financetracker.databinding.FragmentTransactionsBinding
import com.trevor.financetracker.viewmodel.TransactionViewModel

class TransactionsFragment : Fragment(R.layout.fragment_transactions) {

    private var _binding: FragmentTransactionsBinding? = null
    private lateinit var transactionAdapter: TransactionAdapter
    private val binding
        get() = checkNotNull(_binding)

    private val transactionViewModel: TransactionViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentTransactionsBinding.bind(view)

        binding.transactionRecyclerView.layoutManager =
            LinearLayoutManager(requireContext())

        transactionAdapter = TransactionAdapter { transaction ->

            val action =
                TransactionsFragmentDirections
                    .actionTransactionsFragmentToTransactionDetailFragment(
                        transaction.id.toString()
                    )

            findNavController().navigate(action)

        }

        binding.transactionRecyclerView.adapter = transactionAdapter

        viewLifecycleOwner.lifecycleScope.launch {

            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {

                transactionViewModel.transactions.collect { transactions ->

                    transactionAdapter.updateTransactions(transactions)
                }
            }
        }

        binding.addTransactionFab.setOnClickListener {

            findNavController().navigate(
                R.id.action_transactionsFragment_to_transactionDetailFragment
            )

        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}