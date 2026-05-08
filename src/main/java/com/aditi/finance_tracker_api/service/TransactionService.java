package com.aditi.finance_tracker_api.service;

import com.aditi.finance_tracker_api.model.Transaction;
import com.aditi.finance_tracker_api.model.TransactionType;
import com.aditi.finance_tracker_api.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TransactionService {

    private final TransactionRepository repository;

    public TransactionService(TransactionRepository repository) {
        this.repository = repository;
    }

    public Transaction addTransaction(
            double amount,
            String type,
            String category
    ) {

        Transaction transaction = new Transaction();

        transaction.setAmount(amount);
        transaction.setCategory(category);
        transaction.setDate(LocalDate.now());

        try {
            transaction.setType(
                    TransactionType.valueOf(type.toUpperCase())
            );
        } catch (Exception e) {
            transaction.setType(TransactionType.EXPENSE);
        }

        return repository.save(transaction);
    }

    public List<Transaction> getAllTransactions() {
        return repository.findAll();
    }

    public double getBalance() {

        return repository.findAll()
                .stream()
                .mapToDouble(transaction ->
                        transaction.getType() == TransactionType.INCOME
                                ? transaction.getAmount()
                                : -transaction.getAmount())
                .sum();
    }

    public Map<String, Double> getSummary() {

        Map<String, Double> map = new HashMap<>();

        for (Transaction transaction : repository.findAll()) {

            if (transaction.getType() == TransactionType.EXPENSE) {

                map.put(
                        transaction.getCategory(),
                        map.getOrDefault(
                                transaction.getCategory(),
                                0.0
                        ) + transaction.getAmount()
                );
            }
        }

        return map;
    }
}