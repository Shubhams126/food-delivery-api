package com.fooddelivery.api.repository;

import com.fooddelivery.api.entity.Order;
import com.fooddelivery.api.entity.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Get all orders for a specific customer
    List<Order> findByCustomerName(String customerName);

    // Get all orders with a specific status
    List<Order> findByStatus(OrderStatus status);

}