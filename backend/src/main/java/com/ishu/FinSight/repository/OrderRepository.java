package com.ishu.finsight.repository;

import com.ishu.finsight.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.Query;
import java.math.BigDecimal;

public interface OrderRepository extends JpaRepository<Order, Long> {
    @Query("SELECT COALESCE(SUM(o.totalAmount),0) FROM Order o")
    java.math.BigDecimal getTotalRevenue();
}