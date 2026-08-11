package com.ecom.ecom_application.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecom.ecom_application.dto.OrderRes;
import com.ecom.ecom_application.entity.Order;

public interface OrderRepo extends JpaRepository<Order,Long>{

    List<OrderRes> findProductsByUserId(Long uId);
}
