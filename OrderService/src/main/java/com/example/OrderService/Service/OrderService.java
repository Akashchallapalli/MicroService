package com.example.OrderService.Service;


import com.example.OrderService.Controller.UserClient;
import com.example.OrderService.DTO.UserDto;
import com.example.OrderService.Entity.OrderEntity;
import com.example.OrderService.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {



    private final OrderRepository repository;
    private final UserClient userClient;

    public OrderService(OrderRepository repository, UserClient userClient) {
        this.repository = repository;
        this.userClient = userClient;
    }

    public OrderEntity createOrder(OrderEntity order, Long userId) {
        UserDto user = userClient.getUserById(userId);

        order.setOrderId(user.getId());
        order.setStatus("CREATED");

        return repository.save(order);
    }

    public OrderEntity createOrder(OrderEntity order) {
        order.setTotalAmount(order.getPrice() * order.getQuantity());
        order.setStatus("CREATED");
        return repository.save(order);
    }

    public List<OrderEntity> getAllOrders() {
        return repository.findAll();
    }

    public OrderEntity getOrderById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public OrderEntity payOrder(Long id) {
        OrderEntity order = repository.findById(id).orElse(null);
        if (order != null) {
            order.setStatus("PAID");
            return repository.save(order);
        }
        return null;
    }

    public void deleteOrder(Long id) {
        repository.deleteById(id);
    }
}
