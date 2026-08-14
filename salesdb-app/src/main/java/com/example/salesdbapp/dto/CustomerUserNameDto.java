package com.example.salesdbapp.dto;

// Only ever carries the user name. PasswordHash must never appear
// in the API response, so it is never referenced here.
public class CustomerUserNameDto {

    private String userName;

    public CustomerUserNameDto(String userName) {
        this.userName = userName;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}
