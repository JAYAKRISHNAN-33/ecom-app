package com.ecom.ecom_application.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import com.ecom.ecom_application.entity.CartItems;
import com.ecom.ecom_application.entity.Product;
import com.ecom.ecom_application.entity.User;

@Repository
public interface CartRepo extends JpaRepository<CartItems, Long> {

    CartItems findByUserAndProduct(User user, Product product);

    List<CartItems> findCartItemsByUserId(Long userId);

    void deleteAllItemsByUserId(Long valueOf);

    void deleteByUser(User u);;

}
