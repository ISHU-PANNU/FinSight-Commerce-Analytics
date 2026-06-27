package com.ishu.finsight.repository;

import com.ishu.finsight.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}