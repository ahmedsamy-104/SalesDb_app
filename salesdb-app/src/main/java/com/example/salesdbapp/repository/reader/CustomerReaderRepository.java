package com.example.salesdbapp.repository.reader;

import com.example.salesdbapp.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerReaderRepository extends JpaRepository<Customer, Integer> {
}