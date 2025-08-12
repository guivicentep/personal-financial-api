package com.gvp.financial.service;

import com.gvp.financial.dto.TransactionDTO;
import com.gvp.financial.model.Category;
import com.gvp.financial.model.Transaction;
import com.gvp.financial.repository.CategoryRepository;
import com.gvp.financial.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {
    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public Transaction getTransactionById(Long id) {
        return transactionRepository.findById(id).orElse(null);
    }

    public Transaction createTransaction(TransactionDTO transactionDTO) {
        Category category = categoryRepository.findById(transactionDTO.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada!"));

        Transaction transaction = new Transaction();
        transaction.setDate(transactionDTO.getDate());
        transaction.setValue(transactionDTO.getValue());
        transaction.setIncomeOutcome(transactionDTO.getIncomeOutcome());
        transaction.setCategory(category);
        transaction.setDescription(transactionDTO.getDescription());

        return transactionRepository.save(transaction);
    }

    public void deleteTransaction(Long id) {
        transactionRepository.deleteById(id);
    }
}
