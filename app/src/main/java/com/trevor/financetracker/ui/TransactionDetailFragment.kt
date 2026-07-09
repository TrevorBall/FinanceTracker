package com.trevor.financetracker.ui

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.trevor.financetracker.R
import com.trevor.financetracker.databinding.FragmentTransactionDetailBinding
import com.trevor.financetracker.formatters.DateFormatter
import com.trevor.financetracker.model.Category
import androidx.fragment.app.viewModels
import com.trevor.financetracker.model.Transaction
import com.trevor.financetracker.model.TransactionType
import com.trevor.financetracker.viewmodel.TransactionViewModel
import com.google.android.material.datepicker.MaterialDatePicker
import java.time.ZoneId
import java.time.Instant
import java.time.LocalDate
import androidx.core.widget.doOnTextChanged
import androidx.navigation.fragment.navArgs
import androidx.appcompat.app.AlertDialog
import com.google.android.material.button.MaterialButton

class TransactionDetailFragment : Fragment(R.layout.fragment_transaction_detail) {

    private var _binding: FragmentTransactionDetailBinding? = null
    private val binding
        get() = checkNotNull(_binding)

    private var selectedDate: LocalDate = LocalDate.now()

    private val transactionViewModel: TransactionViewModel by viewModels()

    private val args: TransactionDetailFragmentArgs by navArgs()

    private var editingTransactionId: String = ""

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentTransactionDetailBinding.bind(view)

        setupCategoryDropdown()
        setupDefaults()
        setupButtons()
        setupValidation()
        loadTransactionIfEditing()
    }

    private fun setupCategoryDropdown() {
        val categoryNames = Category.entries.map { it.displayName }

        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            categoryNames
        )

        binding.categoryAutoCompleteTextView.setAdapter(adapter)
    }

    private fun setupDefaults() {
        binding.expenseButton.isChecked = true
        binding.dateEditText.setText(DateFormatter.format(selectedDate))
    }

    private fun setupButtons() {
        binding.cancelButton.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.saveButton.setOnClickListener {
            saveTransaction()
        }

        binding.dateEditText.setOnClickListener {
            showDatePicker()
        }

        binding.dateEditText.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) {
                showDatePicker()
            }
        }

        binding.deleteButton.setOnClickListener {
            showDeleteDialog()
        }
    }

    private fun showDatePicker() {

        val picker = MaterialDatePicker.Builder.datePicker()
            .setTitleText("Select Transaction Date")
            .build()

        picker.addOnPositiveButtonClickListener { selection ->

            selectedDate = Instant.ofEpochMilli(selection)
                .atZone(ZoneId.systemDefault())
                .toLocalDate()

            binding.dateEditText.setText(
                DateFormatter.format(selectedDate)
            )
        }

        picker.show(parentFragmentManager, "date_picker")
    }

    private fun showDeleteDialog() {

        AlertDialog.Builder(requireContext())
            .setTitle("Delete Transaction")
            .setMessage("Are you sure you want to delete this transaction?")
            .setPositiveButton("Delete") { _, _ ->

                val transaction =
                    transactionViewModel.getTransaction(editingTransactionId)

                if (transaction != null) {
                    transactionViewModel.deleteTransaction(transaction)
                }

                findNavController().popBackStack()

            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun updateSaveButton() {

        val merchantValid =
            binding.merchantEditText.text?.isNotBlank() == true

        val amountValid =
            binding.amountEditText.text?.isNotBlank() == true

        val categoryValid =
            binding.categoryAutoCompleteTextView.text?.isNotBlank() == true

        binding.saveButton.isEnabled =
            merchantValid &&
                    amountValid &&
                    categoryValid
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun setupValidation() {

        binding.merchantEditText.doOnTextChanged { _, _, _, _ ->
            updateSaveButton()
        }

        binding.amountEditText.doOnTextChanged { _, _, _, _ ->
            updateSaveButton()
        }

        binding.categoryAutoCompleteTextView.doOnTextChanged { _, _, _, _ ->
            updateSaveButton()
        }

    }

    private fun saveTransaction() {
        val merchant = binding.merchantEditText.text.toString()
        val note = binding.noteEditText.text.toString()
        val amount = binding.amountEditText.text.toString().toDouble()
        val categoryName = binding.categoryAutoCompleteTextView.text.toString()

        val category = Category.entries.first {
            it.displayName == categoryName
        }

        val type = if (binding.incomeButton.isChecked) {
            TransactionType.INCOME
        } else {
            TransactionType.EXPENSE
        }

        val transaction = Transaction(
            id = if (editingTransactionId.isBlank()) {
                java.util.UUID.randomUUID()
            } else {
                java.util.UUID.fromString(editingTransactionId)
            },
            merchant = merchant,
            note = note,
            amount = amount,
            category = category,
            type = type,
            date = selectedDate
        )

        if (editingTransactionId.isBlank()) {
            transactionViewModel.addTransaction(transaction)
        } else {
            transactionViewModel.updateTransaction(transaction)
        }

        findNavController().popBackStack()
    }

    private fun loadTransactionIfEditing() {
        editingTransactionId = args.transactionId

        if (editingTransactionId.isBlank()) {
            return
        }

        val transaction =
            transactionViewModel.getTransaction(editingTransactionId) ?: return

        binding.merchantEditText.setText(transaction.merchant)
        binding.noteEditText.setText(transaction.note)
        binding.amountEditText.setText(transaction.amount.toString())
        binding.categoryAutoCompleteTextView.setText(transaction.category.displayName, false)

        if (transaction.type == TransactionType.INCOME) {
            binding.incomeButton.isChecked = true
        } else {
            binding.expenseButton.isChecked = true
        }

        selectedDate = transaction.date
        binding.dateEditText.setText(DateFormatter.format(selectedDate))

        binding.saveButton.text = getString(R.string.update)
        binding.deleteButton.visibility = View.VISIBLE
        updateSaveButton()
    }

}