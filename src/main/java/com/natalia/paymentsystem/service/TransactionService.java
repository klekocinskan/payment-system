package com.natalia.paymentsystem.service;

import com.natalia.paymentsystem.exception.TransactionNotFoundException;
import com.natalia.paymentsystem.model.Transaction;
import com.natalia.paymentsystem.model.TransactionStatus;
import com.natalia.paymentsystem.repository.TransactionRepository;
import com.natalia.paymentsystem.repository.UserRepository;
import lombok.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

import java.time.Instant;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
@Slf4j
public class TransactionService {

    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;

    public Transaction executeTransaction(String userId, double amount, String currency){
        var userOptional = userRepository.findById(userId);

        if(userOptional.isEmpty()){

            log.warn("UserData not found: {}", userId);

            return Transaction.builder()
                    .id(UUID.randomUUID().toString())
                    .userId(userId)
                    .amount(amount)
                    .currency(currency)
                    .status(TransactionStatus.FAILED)
                    .timestamp(Instant.now())
                    .build();
        }

        var user = userOptional.get();

        if (!user.getCurrency().equals(currency)) {
            log.error("Currency mismatch: user={}, transaction={}", user.getCurrency(), currency);
            throw new IllegalArgumentException("Currency mismatch between user and transaction");
        }

        TransactionStatus status;

        if(amount <= 0){
            log.error("Amount is lower than 0");
            status = TransactionStatus.FAILED;
        } else if( user.getBalance() < amount){
            log.error("Account balance is lower than amount");
            status = TransactionStatus.FAILED;
        } else if (amount > 10000){
            log.warn("Suspicious transaction. Fraud check necessary.");
            status = TransactionStatus.FLAGGED;
        } else {
            status = TransactionStatus.SUCCESS;
        }


        if( status == TransactionStatus.SUCCESS){
            user.setBalance(user.getBalance() - amount);
            userRepository.save(user);
        }

        Transaction transaction = Transaction.builder()
                .id(UUID.randomUUID().toString())
                .userId(userId)
                .amount(amount)
                .currency(currency)
                .status(status)
                .timestamp(Instant.now())
                .build();

        return transactionRepository.save(transaction);


    }

    public Page<Transaction> getAllTransactions(Pageable pageable) {
        return transactionRepository.findAll(pageable);
    }

    public Transaction getTransactionById(String id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new TransactionNotFoundException(id));
    }

    public Page<Transaction> getTransactionsByUserId(String userId, Pageable pageable) {
        return transactionRepository.findByUserId(userId, pageable);
    }
}
