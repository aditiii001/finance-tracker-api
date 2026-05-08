package com.aditi.finance_tracker_api.repository;

import com.aditi.finance_tracker_api.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository
        extends JpaRepository<Transaction, String> {
}
