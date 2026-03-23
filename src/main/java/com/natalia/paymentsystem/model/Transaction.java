package com.natalia.paymentsystem.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;

import java.time.Instant;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {
    @Id
    private String id;

    private String userId;
    private double amount;
    private String currency;

    @Enumerated(EnumType.STRING)
    private TransactionStatus status;

    private Instant timestamp;
}
