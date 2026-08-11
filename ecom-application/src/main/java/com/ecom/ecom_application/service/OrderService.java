package com.ecom.ecom_application.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecom.ecom_application.dto.OrderItemRes;
import com.ecom.ecom_application.dto.OrderRes;
import com.ecom.ecom_application.entity.CartItems;
import com.ecom.ecom_application.entity.Order;
import com.ecom.ecom_application.entity.OrderItem;
import com.ecom.ecom_application.entity.OrderStatus;
import com.ecom.ecom_application.entity.User;
import com.ecom.ecom_application.repo.OrderRepo;
import com.ecom.ecom_application.repo.UserRepo;

@Service
public class OrderService {

    @Autowired
    OrderRepo orderRepo;
    @Autowired
    CartService cartService;
    @Autowired
    UserRepo userRepo;
    public Optional<OrderRes> createOrder(String uId) {
        List<CartItems> items = cartService.getCartItems(uId);

        if(items.isEmpty()){
            return Optional.empty();
        }
        Optional<User> u = userRepo.findById(Long.valueOf(uId));

        if(u.isEmpty()){
            return Optional.empty();
        }
        User user = u.get();
        BigDecimal total = items.stream()
        .map(i -> i.getPrice())
        .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = new Order();
        order.setUser(user);
        order.setOrderStatus(OrderStatus.CONFIRMED);
        order.setTotalAmount(total);
        List<OrderItem> orderItems = items.stream().
        map(item->new OrderItem(
            null,
            item.getProduct(),
            item.getQuantity(),
            item.getPrice(),
            order
        )).toList();
        order.setItems(orderItems);
        Order savedOrder = orderRepo.save(order);
        cartService.clearCart(uId);
        return Optional.of(mapToOrderRes(savedOrder));
    }


    private OrderRes mapToOrderRes(Order order) {
    OrderRes orderRes = new OrderRes();
    orderRes.setId(order.getId());
    orderRes.setOrderStatus(order.getOrderStatus());
    orderRes.setTotalAmount(order.getTotalAmount());
    orderRes.setCreatedAt(order.getCreatedAt());
    orderRes.setOrderItemRes(
            order.getItems()
            .stream()
            .map(this::mapToOrderItemRes)
            .collect(Collectors.toList())
    );
    return orderRes;
}
    private OrderItemRes mapToOrderItemRes(OrderItem item){
    OrderItemRes res = new OrderItemRes();
    res.setId(item.getId());
    res.setProductId(item.getProduct().getId());
    res.setPrice(item.getPrice());
    res.setQuantity(item.getQuantity());
    return res;
}
}
