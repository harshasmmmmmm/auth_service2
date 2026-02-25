package com.example.demo.controller;

import com.example.demo.dto.*;
import com.example.demo.repo.CustomerRepo;
import com.example.demo.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;
    private final CustomerRepo customerRepo; // ✅ ADD THIS

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse register(@Valid @RequestBody RegisterRequest req) {
        return customerService.register(req);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest req) {
        return customerService.login(req);
    }

    @PostMapping("/logout")
    public String logout() {
        return customerService.logout();
    }

    @GetMapping("/internal/user")
    public InternalUserResponse internalUser(@RequestParam String email) {
        var c = customerRepo.findByEmailId(email)
                .orElseThrow(() -> new RuntimeException("Customer not found: " + email));

        return InternalUserResponse.builder()
                .emailId(c.getEmailId())
                .password(c.getPassword()) // bcrypt hash stored in DB
                .role("ROLE_USER")
                .build();
    }
}