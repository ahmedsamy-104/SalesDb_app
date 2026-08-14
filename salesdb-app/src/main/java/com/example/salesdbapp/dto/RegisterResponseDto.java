package com.example.salesdbapp.dto;

public class RegisterResponseDto {

    private final Integer customerId;
    private final String userName;

    public RegisterResponseDto(Integer customerId, String userName) {
        this.customerId = customerId;
        this.userName = userName;
    }

    public Integer getCustomerId() { return customerId; }
    public String getUserName() { return userName; }
}