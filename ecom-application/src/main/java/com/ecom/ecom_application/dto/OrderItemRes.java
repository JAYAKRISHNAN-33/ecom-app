package com.ecom.ecom_application.dto;

import java.math.BigDecimal;

import com.ecom.ecom_application.entity.Order;
import com.ecom.ecom_application.entity.Product;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor

public class OrderItemRes {
    private Long id;
    private Long productId;
    private BigDecimal price;
    private int quantity;
}
