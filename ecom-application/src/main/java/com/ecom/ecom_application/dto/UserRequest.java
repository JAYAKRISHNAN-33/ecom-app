package com.ecom.ecom_application.dto;

import org.springframework.beans.factory.annotation.Autowired;

import com.ecom.ecom_application.entity.UserRoles;

import lombok.Data;

@Data
public class UserRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private UserRoles role;
    @Autowired
    addressDTO addess;
    private addressDTO address;
}
