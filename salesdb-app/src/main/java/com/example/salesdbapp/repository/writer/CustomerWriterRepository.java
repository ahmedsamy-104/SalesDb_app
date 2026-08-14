package com.example.salesdbapp.repository.writer;

import com.example.salesdbapp.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerWriterRepository extends JpaRepository<Customer, Integer> {
}