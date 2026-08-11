package com.ecom.ecom_application.controler;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.ecom_application.dto.OrderRes;
import com.ecom.ecom_application.service.OrderService;

@RestController
@RequestMapping("/order/api")
public class OrderControler {

    @Autowired
    OrderService orderService;
    
    @PostMapping("/create")
    public ResponseEntity<Optional<OrderRes>> createOrder(@RequestHeader("X_USER_ID") String uId){
        Optional<OrderRes> order = orderService.createOrder(uId);
        return new ResponseEntity<>(order,HttpStatus.CREATED);
    } 
}
