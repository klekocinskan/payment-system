package com.natalia.paymentsystem.controller;


import com.natalia.paymentsystem.dto.TransactionRequest;
import com.natalia.paymentsystem.model.Transaction;
import com.natalia.paymentsystem.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
