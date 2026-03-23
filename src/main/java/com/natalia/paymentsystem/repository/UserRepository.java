package com.natalia.paymentsystem.repository;


import com.natalia.paymentsystem.model.UserData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserData, String> {
}
