package com.ecom.ecom_application.dto;

import lombok.Data;

@Data
public class CartReq {
    private Long productId;
    private int quantity;
}
