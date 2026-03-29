package com.natalia.paymentsystem.repository;

import com.natalia.paymentsystem.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TransactionRepository extends JpaRepository<Transaction, String> {

    Page<Transaction> findAll(Pageable pageable);

    Page<Transaction> findByUserId(String userId, Pageable pageable);
}
