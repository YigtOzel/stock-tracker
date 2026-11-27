package com.stocktakip.stocktrack.repository;

import com.stocktakip.stocktrack.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}