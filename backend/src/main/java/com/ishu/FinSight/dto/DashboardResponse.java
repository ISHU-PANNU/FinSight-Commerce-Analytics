package com.ishu.finsight.dto;

import java.math.BigDecimal;

public class DashboardResponse {

    private long totalCustomers;
    private long totalProducts;
    private long totalOrders;
    private BigDecimal totalRevenue;

    public DashboardResponse() {
    }

    public DashboardResponse(long totalCustomers,
            long totalProducts,
            long totalOrders,
            BigDecimal totalRevenue) {
        this.totalCustomers = totalCustomers;
        this.totalProducts = totalProducts;
        this.totalOrders = totalOrders;
        this.totalRevenue = totalRevenue;
    }

    public long getTotalCustomers() {
        return totalCustomers;
    }

    public long getTotalProducts() {
        return totalProducts;
    }

    public long getTotalOrders() {
        return totalOrders;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }
}