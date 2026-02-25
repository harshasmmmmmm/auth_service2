package com.example.demo.service;

import com.example.demo.dto.*;
import com.example.demo.entity.Customer;
import com.example.demo.repo.CustomerRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepo customerRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthResponse register(RegisterRequest req) {
        if (customerRepo.existsByEmailId(req.getEmailId())) {
            throw new RuntimeException("Email already registered");
        }

        Customer c = Customer.builder()
                .customerName(req.getCustomerName())
                .mobileNo(req.getMobileNo())
                .emailId(req.getEmailId())
                .address(req.getAddress())
                .password(passwordEncoder.encode(req.getPassword()))
                .build();

        customerRepo.save(c);

        String token = jwtService.generateToken(c.getEmailId());
        return AuthResponse.builder().emailId(c.getEmailId()).token(token).build();
    }

    public AuthResponse login(LoginRequest req) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getEmailId(), req.getPassword())
        );

        String token = jwtService.generateToken(req.getEmailId());
        return AuthResponse.builder().emailId(req.getEmailId()).token(token).build();
    }

    public String logout() {
        // JWT is stateless; client just deletes token.
        return "Logged out (client should delete JWT token).";
    }
}