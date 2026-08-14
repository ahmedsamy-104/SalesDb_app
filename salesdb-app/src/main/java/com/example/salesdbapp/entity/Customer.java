package com.example.salesdbapp.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

// Table lives in the 'sales' schema (not the default 'dbo'), and its
// column names are capitalized while Java fields are camelCase.
// Both facts are stated explicitly below via @Table(schema=...) and @Column(name=...).
@Entity
@Table(name = "Customer", schema = "sales")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CustomerId")
    private Integer customerId;

    @Column(name = "UserName", nullable = false, unique = true, length = 50)
    private String userName;

    @Column(name = "PasswordHash", nullable = false)
    private byte[] passwordHash;

    @Column(name = "CreatedAt", nullable = false)
    private LocalDateTime createdAt;

    public Customer() {
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public byte[] getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(byte[] passwordHash) {
        this.passwordHash = passwordHash;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
