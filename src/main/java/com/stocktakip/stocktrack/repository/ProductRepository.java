package com.stocktakip.stocktrack.repository;

import com.stocktakip.stocktrack.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
	
}