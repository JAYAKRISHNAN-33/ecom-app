package com.ecom.ecom_application.dto;

import org.springframework.beans.factory.annotation.Autowired;

import com.ecom.ecom_application.entity.UserRoles;

import lombok.Data;

@Data
public class UserResponse {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private UserRoles role = UserRoles.CUSTOMER;
    @Autowired
    addressDTO addressDTO;
    private addressDTO address;
}
