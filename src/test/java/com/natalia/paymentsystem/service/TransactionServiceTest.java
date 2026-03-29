package com.natalia.paymentsystem.service;

import com.natalia.paymentsystem.model.Transaction;
import com.natalia.paymentsystem.model.TransactionStatus;
import com.natalia.paymentsystem.model.UserData;
import com.natalia.paymentsystem.repository.TransactionRepository;
import com.natalia.paymentsystem.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;


import static org.mockito.Mockito.when;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;

public class TransactionServiceTest {
    private final UserRepository userRepository = Mockito.mock(UserRepository.class);
    private final TransactionRepository transactionRepository = Mockito.mock(TransactionRepository.class);

    private final TransactionService transactionService =
            new TransactionService(userRepository, transactionRepository);

    @Test
    void shouldFailWhenUserNotFound() {
        when(userRepository.findById("1")).thenReturn(Optional.empty());

        Transaction result = transactionService.executeTransaction("1", 100, "PLN");

        assertThat(result.getStatus()).isEqualTo(TransactionStatus.FAILED);
    }

    @Test
    void shouldProcessSuccessfulTransaction() {
        UserData user = UserData.builder()
                .id("1")
                .balance(1000)
                .currency("PLN")
                .build();

        when(userRepository.findById("1")).thenReturn(Optional.of(user));
        when(transactionRepository.save(Mockito.any())).thenAnswer(i -> i.getArgument(0));


        Transaction result = transactionService.executeTransaction("1", 100, "PLN");

        assertThat(result.getStatus()).isEqualTo(TransactionStatus.SUCCESS);
        assertThat(user.getBalance()).isEqualTo(900);
    }

    @Test
    void shouldFlagSuspiciousTransaction() {
        UserData user = UserData.builder()
                .id("1")
                .balance(50000)
                .currency("PLN")
                .build();

        when(userRepository.findById("1")).thenReturn(Optional.of(user));
        when(transactionRepository.save(Mockito.any())).thenAnswer(i -> i.getArgument(0));

        Transaction result = transactionService.executeTransaction("1", 20000, "PLN");

        assertThat(result.getStatus()).isEqualTo(TransactionStatus.FLAGGED);
    }

    @Test
    void shouldReturnTransactionsByUserId() {
        Transaction t1 = Transaction.builder()
                .id("1")
                .userId("1")
                .amount(100)
                .currency("PLN")
                .status(TransactionStatus.SUCCESS)
                .timestamp(Instant.now())
                .build();

        Transaction t2 = Transaction.builder()
                .id("2")
                .userId("1")
                .amount(200)
                .currency("PLN")
                .status(TransactionStatus.SUCCESS)
                .timestamp(Instant.now())
                .build();

        PageRequest pageable = PageRequest.of(0, 2);
        Page<Transaction> page = new PageImpl<>(List.of(t1, t2));

        when(transactionRepository.findByUserId("1", pageable))
                .thenReturn(page);

        Page<Transaction> result = transactionService.getTransactionsByUserId("1", pageable);

        assertThat(result.getContent()).hasSize(2);
    }

}
