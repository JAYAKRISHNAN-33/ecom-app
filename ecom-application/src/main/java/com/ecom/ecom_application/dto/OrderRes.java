package com.ecom.ecom_application.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.ecom.ecom_application.entity.OrderItem;
import com.ecom.ecom_application.entity.OrderStatus;

import lombok.Data;

@Data
public class OrderRes {
    private Long id;
    private OrderStatus orderStatus = OrderStatus.PENDING;
    private BigDecimal totalAmount;
    private List<OrderItemRes> orderItemRes;
    private LocalDateTime createdAt;
}
