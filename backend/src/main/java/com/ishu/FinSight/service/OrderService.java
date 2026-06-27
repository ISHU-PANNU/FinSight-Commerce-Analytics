package com.ishu.finsight.service;

import com.ishu.finsight.dto.OrderRequest;
import com.ishu.finsight.entity.Order;
import com.ishu.finsight.entity.OrderStatus;
import com.ishu.finsight.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order addOrder(OrderRequest request) {

        Order order = new Order();

        order.setCustomerId(request.getCustomerId());
        order.setTotalAmount(request.getTotalAmount());
        order.setOrderStatus(OrderStatus.valueOf(request.getOrderStatus().toUpperCase()));

        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}