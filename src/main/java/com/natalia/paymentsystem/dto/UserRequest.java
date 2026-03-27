package com.natalia.paymentsystem.dto;

import lombok.Data;

@Data
public class UserRequest {
    private String name;
    private double balance;
    private String currency;
}
