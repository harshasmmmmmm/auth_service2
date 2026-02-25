package com.example.demo.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class RegisterRequest {
    @NotBlank private String customerName;
    @NotBlank private String mobileNo;
    @Email @NotBlank private String emailId;
    @NotBlank private String address;

    @NotBlank @Size(min = 6)
    private String password;
}