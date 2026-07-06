package com.fooddelivery.api.controller;

import com.fooddelivery.api.entity.Order;
import com.fooddelivery.api.entity.OrderStatus;
import com.fooddelivery.api.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Place a new order
    // Body: { "customerName": "Shubham", "items": [{"menuItemId": 1, "quantity": 2}] }
    @PostMapping
    public ResponseEntity<Order> placeOrder(@RequestBody Map<String, Object> request) {
        String customerName = (String) request.get("customerName");
        List<Map<String, Integer>> items = (List<Map<String, Integer>>) request.get("items");
        return new ResponseEntity<>(orderService.placeOrder(customerName, items), HttpStatus.CREATED);
    }

    // Get all orders
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    // Get order by ID
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    // Update order status
    // URL: PUT /api/orders/1/status?status=CONFIRMED
    @PutMapping("/{id}/status")
    public ResponseEntity<Order> updateStatus(@PathVariable Long id,
                                              @RequestParam OrderStatus status) {
        return ResponseEntity.ok(orderService.updateStatus(id, status));
    }

    // Get orders by status
    // URL: GET /api/orders/status?status=PLACED
    @GetMapping("/status")
    public ResponseEntity<List<Order>> getOrdersByStatus(@RequestParam OrderStatus status) {
        return ResponseEntity.ok(orderService.getOrdersByStatus(status));
    }

}