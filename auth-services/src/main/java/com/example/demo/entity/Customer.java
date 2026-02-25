package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Table(name = "customers")
public class Customer {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    @Column(nullable = false)
    private String customerName;

    @Column(nullable = false)
    private String mobileNo;

    @Column(nullable = false, unique = true)
    private String emailId;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private String password; // needed for secure login
}