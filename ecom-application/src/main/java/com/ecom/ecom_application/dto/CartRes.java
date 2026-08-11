package com.ecom.ecom_application.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class CartRes {
    private Long productId;
    private String productName;
    private int quantity;
    private BigDecimal price;
}
