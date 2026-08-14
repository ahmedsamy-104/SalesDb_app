package com.example.salesdbapp.controller;

import com.example.salesdbapp.dto.CustomerUserNameDto;
import com.example.salesdbapp.entity.Customer;
import com.example.salesdbapp.repository.reader.CustomerReaderRepository;
import com.example.salesdbapp.repository.writer.CustomerWriterRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class CustomerController {

    private final CustomerReaderRepository customerReaderRepository;
    private final CustomerWriterRepository customerWriterRepository;

    public CustomerController(CustomerReaderRepository customerReaderRepository,
                              CustomerWriterRepository customerWriterRepository) {
        this.customerReaderRepository = customerReaderRepository;
        this.customerWriterRepository = customerWriterRepository;
    }

    @GetMapping("/customers")
    public List<CustomerUserNameDto> getCustomerUserNames() {
        return customerReaderRepository.findAll()
                .stream()
                .map(c -> new CustomerUserNameDto(c.getUserName()))
                .collect(Collectors.toList());
    }

    // Task 7 - experimental endpoint, now uncommented and using
    // customerWriterRepository (app_writer) so it actually succeeds.
    @PostMapping("/customers")
    public Customer insertCustomer() {
        Customer c = new Customer();
        c.setUserName("will_fail_" + System.currentTimeMillis());
        c.setPasswordHash(new byte[]{0x00});
        c.setCreatedAt(LocalDateTime.now());
        return customerWriterRepository.save(c);
    }
}