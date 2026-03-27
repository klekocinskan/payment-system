package com.natalia.paymentsystem.service;

import com.natalia.paymentsystem.model.Transaction;
import com.natalia.paymentsystem.model.TransactionStatus;
import com.natalia.paymentsystem.model.UserData;
import com.natalia.paymentsystem.repository.TransactionRepository;
import com.natalia.paymentsystem.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.mockito.Mockito.when;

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


}
