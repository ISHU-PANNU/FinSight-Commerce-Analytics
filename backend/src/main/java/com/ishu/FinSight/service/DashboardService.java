package com.ishu.finsight.service;

import com.ishu.finsight.dto.DashboardResponse;
import com.ishu.finsight.repository.CustomerRepository;
import com.ishu.finsight.repository.OrderRepository;
import com.ishu.finsight.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public DashboardService(CustomerRepository customerRepository,
            ProductRepository productRepository,
            OrderRepository orderRepository) {
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    public DashboardResponse getSummary() {

        return new DashboardResponse(
                customerRepository.count(),
                productRepository.count(),
                orderRepository.count(),
                orderRepository.getTotalRevenue());
    }
}