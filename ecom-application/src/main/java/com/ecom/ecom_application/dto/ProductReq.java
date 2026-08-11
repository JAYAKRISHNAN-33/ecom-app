package com.ecom.ecom_application.dto;
import java.math.BigDecimal;
import lombok.Data;

@Data
public class ProductReq {
    private String name;
    private String description;
    private BigDecimal price;
    private int quantity;
    private String category;
    private String imageUrl;
}
