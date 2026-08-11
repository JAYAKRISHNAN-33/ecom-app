package com.ecom.ecom_application.controler;

import com.ecom.ecom_application.repo.CartRepo;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.ecom_application.dto.CartReq;
import com.ecom.ecom_application.dto.CartRes;
import com.ecom.ecom_application.entity.CartItems;
import com.ecom.ecom_application.service.CartService;

import lombok.NoArgsConstructor;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;


@RestController
@RequestMapping("/cart/api")
public class CartControler {

    private final CartRepo cartRepo;
    @Autowired
    CartService cartService;

    CartControler(CartRepo cartRepo) {
        this.cartRepo = cartRepo;
    }

    @GetMapping("/cart")
    public ResponseEntity<List<CartItems>> getCartItems(@RequestHeader("X-USER-ID") String Uid){
        return new ResponseEntity<>(cartService.getCartItems(Uid), HttpStatus.OK);
    }
    @PostMapping("/create")
    public ResponseEntity<String> addToCart(
        @RequestHeader("X-USER-ID") String id,
         @RequestBody CartReq cartReq) {
            cartService.addToCart(id,cartReq);
        return new ResponseEntity<>("Created Successfully",HttpStatus.CREATED);
    }
    @DeleteMapping("/delete/{productId}")
    public ResponseEntity<String>removeFromCart(@RequestHeader("X-USER-ID") String id, @PathVariable Long productId) {
        boolean removed = cartService.deleteItemFromCart(id, productId);
        if (removed) {
            return new ResponseEntity<>("Removed Successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Failed to remove item from cart", HttpStatus.BAD_REQUEST);
        }
    }
}
