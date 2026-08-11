package com.ecom.ecom_application.controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.ecom_application.dto.UserRequest;
import com.ecom.ecom_application.dto.UserResponse;
import com.ecom.ecom_application.entity.User;
import com.ecom.ecom_application.service.UserService;

import java.util.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/user/api")
public class UserControler {
    @Autowired
    UserService userService;
    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>>getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }
    @GetMapping("/users/{id}")
    public ResponseEntity<Optional<UserResponse>> getUsers(@PathVariable Long id){
        Optional<UserResponse> user = userService.getUserById(id);
        if(user.equals(Optional.empty())){
            return ResponseEntity.notFound().build();
        }
        return  ResponseEntity.ok(user);
    }
    @PostMapping("/create")
    public ResponseEntity<String> addUser(@RequestBody UserRequest userRequest) {
        userService.addUser(userRequest);
        return ResponseEntity.ok("user added successfully");
    }
    
    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateUser(@PathVariable Long id, @RequestBody UserRequest userRequest) {
        boolean status =  userService.updateUsers(id,userRequest);
        if(status)
        return ResponseEntity.ok("updated successfully!");
        return ResponseEntity.notFound().build();
    }
    @DeleteMapping("/delete")
    public ResponseEntity<String>deleteAll(){
        userService.deleteAll();
        return ResponseEntity.ok("Deleted successfully!");
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String>deleteUser(@PathVariable Long id){
        boolean state =  userService.deleteUser(id);
        if(state)
        return ResponseEntity.ok("Deleted successfully!");
        return ResponseEntity.notFound().build();
    }
}

// package com.ecom.ecom_application.controler;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.DeleteMapping;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.bind.annotation.RestController;

// import com.ecom.ecom_application.entity.User;
// import com.ecom.ecom_application.service.UserService;

// import java.util.*;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.PutMapping;


// @RestController
// @RequestMapping("/user/api")
// public class UserControler {
//     @Autowired
//     UserService userService;
//     @GetMapping("/users")
//     public ResponseEntity<List<User>>getAllUsers(){
//         return ResponseEntity.ok(userService.getAllUsers());
//     }
//     @GetMapping("/users/{id}")
//     public ResponseEntity<Optional<User>> getUsers(@PathVariable Long id){
//         Optional<User> user = userService.getUserById(id);
//         if(user.equals(Optional.empty())){
//             return ResponseEntity.notFound().build();
//         }
//         return  ResponseEntity.ok(user);
//     }
//     @PostMapping("/create")
//     public ResponseEntity<String> addUser(@RequestBody User user) {
//         userService.addUser(user);
//         return ResponseEntity.ok("user added successfully");
//     }
    
//     @PutMapping("/update/{id}")
//     public ResponseEntity<String> updateUser(@PathVariable Long id, @RequestBody User user) {
//         boolean status =  userService.updateUsers(id,user);
//         if(status)
//         return ResponseEntity.ok("updated successfully!");
//         return ResponseEntity.notFound().build();
//     }
//     @DeleteMapping("/delete")
//     public ResponseEntity<String>deleteAll(){
//         userService.deleteAll();
//         return ResponseEntity.ok("Deleted successfully!");
//     }
//     @DeleteMapping("/delete/{id}")
//     public ResponseEntity<String>deleteUser(@PathVariable Long id){
//         boolean state =  userService.deleteUser(id);
//         if(state)
//         return ResponseEntity.ok("Deleted successfully!");
//         return ResponseEntity.notFound().build();
//     }
// }
