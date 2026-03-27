package com.natalia.paymentsystem.service;

import com.natalia.paymentsystem.model.UserData;
import com.natalia.paymentsystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserData createUser(String name, double balance, String currency){
        UserData userData = UserData.builder()
                .id(UUID.randomUUID().toString())
                .name(name)
                .balance(balance)
                .currency(currency)
                .build();

        return userRepository.save(userData);
    }


    public UserData getUser(String id){
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
