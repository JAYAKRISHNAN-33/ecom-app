package com.ecom.ecom_application.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ecom.ecom_application.entity.Product;


@Repository
public interface ProductRepo extends JpaRepository<Product,Long>{
    List<Product>findByActiveTrue();

    @Query("SELECT p FROM product p WHERE p.active = true AND p.quantity > 0 AND LOWER(p.name) LIKE LOWER(CONCAT('%',:keyword,'%'))")
    List<Product> searchProduct(@Param("keyword") String keyword);
}
