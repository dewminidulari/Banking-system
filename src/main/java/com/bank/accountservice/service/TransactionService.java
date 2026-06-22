package com.bank.accountservice.service;

import com.bank.accountservice.model.Transaction;
import com.bank.accountservice.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository repository;

    public TransactionService(TransactionRepository repository) {
        this.repository = repository;
    }

    public List<Transaction> getAllTransactions() {
        return repository.findAll();
    }

    public Transaction saveTransaction(Transaction transaction) {
        return repository.save(transaction);
    }

    public Transaction getTransactionById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Transaction updateTransaction(Long id, Transaction transaction) {

        Transaction existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setAmount(transaction.getAmount());
            existing.setTransactionType(transaction.getTransactionType());
            existing.setTransactionDate(transaction.getTransactionDate());

            return repository.save(existing);
        }

        return null;
    }

    public void deleteTransaction(Long id) {
        repository.deleteById(id);
    }
}