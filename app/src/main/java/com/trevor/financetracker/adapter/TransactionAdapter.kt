package com.trevor.financetracker.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.trevor.financetracker.R
import com.trevor.financetracker.databinding.ItemTransactionBinding
import com.trevor.financetracker.formatters.CurrencyFormatter
import com.trevor.financetracker.formatters.DateFormatter
import com.trevor.financetracker.model.Transaction
import com.trevor.financetracker.model.TransactionType

class TransactionAdapter(
    private val onTransactionClicked: (Transaction) -> Unit
) : RecyclerView.Adapter<TransactionAdapter.TransactionHolder>() {

    private val transactions = mutableListOf<Transaction>()

    inner class TransactionHolder(
        private val binding: ItemTransactionBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(transaction: Transaction) {
            binding.merchantTextView.text = transaction.merchant
            binding.noteTextView.text = transaction.note
            binding.categoryTextView.text = transaction.category.displayName
            binding.dateTextView.text = DateFormatter.format(transaction.date)

            binding.amountTextView.text = getAmountText(transaction)

            val color = binding.root.context.getColor(
                getAmountColor(transaction.type)
            )

            binding.amountTextView.setTextColor(color)

            binding.root.setOnClickListener {
                onTransactionClicked(transaction)
            }
        }
    }

    private fun getAmountText(transaction: Transaction): String {
        return if (transaction.type == TransactionType.INCOME) {
            "+${CurrencyFormatter.format(transaction.amount)}"
        } else {
            "-${CurrencyFormatter.format(transaction.amount)}"
        }
    }

    private fun getAmountColor(type: TransactionType): Int {
        return if (type == TransactionType.INCOME) {
            R.color.income
        } else {
            R.color.expense
        }
    }

    fun updateTransactions(newTransactions: List<Transaction>) {

        transactions.clear()
        transactions.addAll(newTransactions)

        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionHolder {
        val binding = ItemTransactionBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TransactionHolder(binding)
    }

    override fun onBindViewHolder(holder: TransactionHolder, position: Int) {
        holder.bind(transactions[position])
    }

    override fun getItemCount(): Int = transactions.size
}