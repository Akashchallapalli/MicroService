package com.example.OrderService.Controller;


import com.example.OrderService.Entity.OrderEntity;
import com.example.OrderService.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService service;


    @PostMapping
    public OrderEntity createOrder(
            @RequestBody OrderEntity order,
            @RequestParam Long userId) {
        return service.createOrder(order, userId);
    }



    @GetMapping
    public List<OrderEntity> getAllOrders() {
        return service.getAllOrders();
    }

    // Get Order by ID
    @GetMapping("/{id}")
    public OrderEntity getOrder(@PathVariable Long id) {
        return service.getOrderById(id);
    }

    // Pay Order
    @PutMapping("/{id}/pay")
    public OrderEntity payOrder(@PathVariable Long id) {
        return service.payOrder(id);
    }

    // Delete Order
    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable Long id) {
        service.deleteOrder(id);
        return "Order deleted successfully";
    }
}
