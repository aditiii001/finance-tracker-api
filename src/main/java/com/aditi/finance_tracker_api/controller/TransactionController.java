package com.aditi.finance_tracker_api.controller;

import com.aditi.finance_tracker_api.dto.TransactionRequest;
import com.aditi.finance_tracker_api.model.Transaction;
import com.aditi.finance_tracker_api.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping
    public Transaction addTransaction(
            @RequestBody TransactionRequest request
    ) {

        return service.addTransaction(
                request.amount,
                request.type,
                request.category
        );
    }

    @GetMapping
    public List<Transaction> getAllTransactions() {
        return service.getAllTransactions();
    }

    @GetMapping("/balance")
    public double getBalance() {
        return service.getBalance();
    }

    @GetMapping("/summary")
    public Map<String, Double> getSummary() {
        return service.getSummary();
    }
}