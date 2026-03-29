package com.natalia.paymentsystem.dto;

import com.natalia.paymentsystem.model.Transaction;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class TransactionResponse {

        private List<Transaction> data;
        private int page;
        private int size;
        private long totalElements;

}
