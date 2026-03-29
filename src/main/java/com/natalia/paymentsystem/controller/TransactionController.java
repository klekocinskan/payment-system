package com.natalia.paymentsystem.controller;


import com.natalia.paymentsystem.dto.TransactionRequest;
import com.natalia.paymentsystem.dto.TransactionResponse;
import com.natalia.paymentsystem.model.Transaction;
import com.natalia.paymentsystem.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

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
            @RequestParam(required = false) String userId,
            Pageable pageable
    ) {
        Page<Transaction> page;

        if (userId != null) {
            page = transactionService.getTransactionsByUserId(userId, pageable);
        } else {
            page = transactionService.getAllTransactions(pageable);
        }

        return new TransactionResponse(
                page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements()
        );
    }

}
