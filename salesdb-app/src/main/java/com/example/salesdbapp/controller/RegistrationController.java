package com.example.salesdbapp.controller;

import com.example.salesdbapp.dto.RegisterRequestDto;
import com.example.salesdbapp.dto.RegisterResponseDto;
import com.example.salesdbapp.entity.Customer;
import com.example.salesdbapp.repository.writer.CustomerWriterRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

@RestController
public class RegistrationController {

    private final CustomerWriterRepository customerWriterRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistrationController(CustomerWriterRepository customerWriterRepository) {
        this.customerWriterRepository = customerWriterRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    @Transactional("writerTransactionManager")
    @PostMapping("/register")
    public ResponseEntity<RegisterResponseDto> register(@Valid @RequestBody RegisterRequestDto request) {

        Customer customer = new Customer();
        customer.setUserName(request.getUserName());
        customer.setPasswordHash(
                passwordEncoder.encode(request.getPassword()).getBytes(StandardCharsets.UTF_8)
        );
        customer.setCreatedAt(LocalDateTime.now());

        Customer saved = customerWriterRepository.save(customer);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new RegisterResponseDto(saved.getCustomerId(), saved.getUserName()));
    }
}