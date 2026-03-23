package com.natalia.paymentsystem.repository;

import com.natalia.paymentsystem.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, String> {
}
