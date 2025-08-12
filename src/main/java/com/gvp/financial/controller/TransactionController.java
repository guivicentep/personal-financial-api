package com.gvp.financial.controller;

import com.gvp.financial.dto.TransactionDTO;
import com.gvp.financial.model.Transaction;
import com.gvp.financial.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    @Autowired
    private TransactionService transactionService;

    @GetMapping
    public List<Transaction> getAllTransactions() {
        return transactionService.getAllTransactions();
    }

    @GetMapping("/{id}")
    public Transaction getTransactionById(@PathVariable Long id) {
        return transactionService.getTransactionById(id);
    }

    @PostMapping
    public Transaction createTransaction(@RequestBody TransactionDTO transactionDTO) {
        return transactionService.createTransaction(transactionDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteTransaction (@PathVariable Long id) {
        transactionService.deleteTransaction(id);
    }
}
