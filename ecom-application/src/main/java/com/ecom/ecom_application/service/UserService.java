package com.ecom.ecom_application.service;

import java.util.*;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecom.ecom_application.dto.UserRequest;
import com.ecom.ecom_application.dto.UserResponse;
import com.ecom.ecom_application.dto.addressDTO;
import com.ecom.ecom_application.entity.Adresses;
import com.ecom.ecom_application.entity.User;
import com.ecom.ecom_application.repo.UserRepo;

@Service
public class UserService {
    @Autowired
    UserRepo userRepo;
    public List<UserResponse>getAllUsers(){
        // List<UserResponse> res = mapToUserResponse(userRepo.findAll());
        // return res;
        return userRepo.findAll().stream().
        map(this::mapToUserResponse).collect(Collectors.toList());
    }
    public Optional<UserResponse> getUserById(Long id) {
        return userRepo.findById(id).stream().findAny().map(this::mapToUserResponse);
    }
    public void addUser(UserRequest userRequest){
        User user = new User();
        updateUserRequest(user, userRequest);
        userRepo.save(user);
    }
    public boolean updateUsers(Long id,UserRequest userRequest){
        Optional<User> u = userRepo.findById(id);
        if(u.equals(Optional.empty())){
            return false;
        }
        u.get().setFirstName(userRequest.getFirstName());
        u.get().setLastName(userRequest.getLastName());
        u.get().setEmail(userRequest.getEmail());
        u.get().setPhone(userRequest.getPhone());
        u.get().setRole(userRequest.getRole());
        userRepo.save(u.get());
        return true;
        
    }
    public void deleteAll() {
        userRepo.deleteAll();
    }
    public boolean deleteUser(Long id) {
        if(userRepo.findById(id) != null){
            userRepo.deleteById(id);
            return true;
        }
        return false;
    }
    private void updateUserRequest(User req, UserRequest userRequest) {
        req.setFirstName(userRequest.getFirstName());
        req.setLastName(userRequest.getLastName());
        req.setEmail(userRequest.getEmail());
        req.setPhone(userRequest.getPhone());
        req.setRole(userRequest.getRole());
        if(userRequest.getAddress() != null){
            Adresses address = new Adresses();
            address.setStreet(userRequest.getAddress().getStreet());
            address.setCity(userRequest.getAddress().getCity());
            address.setState(userRequest.getAddress().getState());
            address.setCountry(userRequest.getAddress().getCountry());
            address.setPincode(userRequest.getAddress().getPincode());
            req.setAddress(address);
        }
    }
    private UserResponse mapToUserResponse(User user){
        UserResponse res = new UserResponse();
        res.setId(String.valueOf(user.getId()));
        res.setFirstName(user.getFirstName());
        res.setLastName(user.getLastName());
        res.setEmail(user.getEmail());
        res.setPhone(user.getPhone());
        res.setRole(user.getRole());
        if(user.getAddress() != null){
            addressDTO address = new addressDTO();
            address.setStreet(user.getAddress().getStreet());
            address.setCity(user.getAddress().getCity());
            address.setState(user.getAddress().getState());
            address.setCountry(user.getAddress().getCountry());
            address.setPincode(user.getAddress().getPincode());
            res.setAddress(address);
        }
        return res;
    }
}
