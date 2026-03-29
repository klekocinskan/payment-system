package com.natalia.paymentsystem.controller;


import com.natalia.paymentsystem.dto.TransactionRequest;
import com.natalia.paymentsystem.dto.TransactionResponse;
import com.natalia.paymentsystem.model.Transaction;
import com.natalia.paymentsystem.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {


    private final TransactionService transactionService;

    @PostMapping
    public Transaction createTransaction(@RequestBody TransactionRequest request){
        return transactionService.executeTransaction(
                request.getUserId(),
                request.getAmount(),
                request.getCurrency()
        );
    }



    @GetMapping("/{id}")
    public Transaction getTransactionById(@PathVariable String id) {
        return transactionService.getTransactionById(id);
    }

    @GetMapping
    public TransactionResponse getTransactions(
            @RequestParam(required = false) String userId
    ) {
        List<Transaction> transactions;

        if (userId != null) {
            transactions = transactionService.getTransactionsByUserId(userId);
        } else {
            transactions = transactionService.getAllTransactions();
        }

        return new TransactionResponse(transactions, transactions.size());
    }

}
