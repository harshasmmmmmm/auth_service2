package com.example.demo.service;

import com.example.demo.entity.Customer;
import com.example.demo.repo.CustomerRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final CustomerRepo customerRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Customer c = customerRepo.findByEmailId(username)
                .orElseThrow(() -> new UsernameNotFoundException("Customer not found: " + username));

        return new org.springframework.security.core.userdetails.User(
                c.getEmailId(),
                c.getPassword(),
                List.of(new SimpleGrantedAuthority("ROLE_USER"))
        );
    }
}