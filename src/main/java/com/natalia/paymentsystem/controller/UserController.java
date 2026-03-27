package com.natalia.paymentsystem.controller;

import com.natalia.paymentsystem.dto.UserRequest;
import com.natalia.paymentsystem.model.UserData;
import com.natalia.paymentsystem.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public UserData createUser(@RequestBody UserRequest request) {
        return userService.createUser(
                request.getName(),
                request.getBalance(),
                request.getCurrency()
        );
    }

    @GetMapping("/{id}")
    public UserData getUser(@PathVariable String id){
        return userService.getUser(id);
    }
}