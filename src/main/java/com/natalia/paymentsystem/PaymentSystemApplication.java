package com.natalia.paymentsystem;

import com.natalia.paymentsystem.model.UserData;
import com.natalia.paymentsystem.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PaymentSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(PaymentSystemApplication.class, args);
    }


    @Bean
    CommandLineRunner init(UserRepository userRepository) {
        return args -> {
            userRepository.save(
                    UserData.builder()
                            .id("1")
                            .name("Natalia")
                            .balance(1000)
                            .currency("PLN")
                            .build()
            );
        };
    }

}
