package com.ishu.finsight.repository;

import com.ishu.finsight.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}