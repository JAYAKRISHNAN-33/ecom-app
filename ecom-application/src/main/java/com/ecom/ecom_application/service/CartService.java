package com.ecom.ecom_application.service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecom.ecom_application.dto.CartReq;
import com.ecom.ecom_application.dto.CartRes;
import com.ecom.ecom_application.entity.CartItems;
import com.ecom.ecom_application.entity.Product;
import com.ecom.ecom_application.entity.User;
import com.ecom.ecom_application.repo.CartRepo;
import com.ecom.ecom_application.repo.ProductRepo;
import com.ecom.ecom_application.repo.UserRepo;
@Transactional
@Service
public class CartService {
    @Autowired
    CartRepo cartRepo;
    @Autowired
    ProductRepo productRepo;
    @Autowired
    UserRepo userRepo;

    public List<CartItems> getCartItems(String uId){
        return cartRepo.findCartItemsByUserId(Long.valueOf(uId));
    }
    public boolean addToCart(String Uid, CartReq cartReq) {
        Optional<Product> p = productRepo.findById(cartReq.getProductId());
        if(p.isEmpty()){
            return false;
        }
        Product product = p.get();
        if(product.getQuantity() < cartReq.getQuantity()){
            return false;
        }
        Optional<User> user = userRepo.findById((Long.valueOf(Uid)));
        if(user.isEmpty()){
            return false;
        }
        User u = user.get();
        CartItems cartItem = cartRepo.findByUserAndProduct(u, product);
        if(cartItem != null){
            int newQuantity = cartItem.getQuantity() + cartReq.getQuantity();
            cartItem.setQuantity(newQuantity);
            // compute total price as product unit price * total quantity
            if (product.getPrice() != null) {
                cartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(newQuantity)));
            }
            cartRepo.save(cartItem);
        } else {
            cartItem = new CartItems();
            cartItem.setUser(u);
            cartItem.setProduct(product);
            cartItem.setQuantity(cartReq.getQuantity());
            // set price = product unit price * quantity
            if (product.getPrice() != null) {
                cartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity())));
            }
            cartRepo.save(cartItem);
        }
        return true;
    }

    public boolean deleteItemFromCart(String id, Long productId) {
        Optional<Product> p = productRepo.findById(productId);
        if(p.isEmpty()){
            return false;
        }
        Product product = p.get();
        Optional<User> user = userRepo.findById((Long.valueOf(id)));
        if(user.isEmpty()){
            return false;
        }
        User u = user.get();
        CartItems cartItem = cartRepo.findByUserAndProduct(u, product);
        if(cartItem != null){
            cartRepo.delete(cartItem);
            return true;
        }
        return false;
    }
    private CartRes mapToCartRes(CartItems items){
        CartRes cartRes = new CartRes();
        cartRes.setProductId(items.getProduct().getId());
        cartRes.setProductName(items.getProduct().getName());
        cartRes.setQuantity(items.getQuantity());
        cartRes.setPrice(items.getPrice());
        return cartRes;
    }
    public void clearCart(String uId) {
        Optional<User> user = userRepo.findById(Long.valueOf(uId));
        if(!user.isEmpty()){
            User u = user.get();
            cartRepo.deleteByUser(u);
        }
    }
}