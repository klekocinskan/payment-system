package com.natalia.paymentsystem.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserData {
    @Id
    private String id;
    private String name;
    private double balance;
    private String currency;
}
