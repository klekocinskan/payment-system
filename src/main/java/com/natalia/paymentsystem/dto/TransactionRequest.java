package com.natalia.paymentsystem.dto;

import lombok.Data;

@Data
public class TransactionRequest {
    private String userId;
    private double amount;
    private String currency;
}
