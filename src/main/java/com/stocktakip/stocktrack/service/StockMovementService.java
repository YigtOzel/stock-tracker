package com.stocktakip.stocktrack.service;

import com.stocktakip.stocktrack.entity.MovementType;
import com.stocktakip.stocktrack.entity.Product;
import com.stocktakip.stocktrack.entity.StockMovement;
import com.stocktakip.stocktrack.exception.ResourceNotFoundException;
import com.stocktakip.stocktrack.repository.ProductRepository;
import com.stocktakip.stocktrack.repository.StockMovementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StockMovementService {

    @Autowired
    private StockMovementRepository stockMovementRepository;

    @Autowired
    private ProductRepository productRepository;

    public List<StockMovement> getAllMovements() {
        return stockMovementRepository.findAll();
    }

    public List<StockMovement> getMovementsByProduct(Long productId) {
        return stockMovementRepository.findByProductId(productId);
    }

    @Transactional
    public StockMovement createMovement(Long productId, StockMovement movement) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Ürün bulunamadı: ID = " + productId));

        if (movement.getMovementType() == MovementType.OUT
                && product.getQuantity() < movement.getQuantity()) {
            throw new IllegalArgumentException(
                    "Yetersiz stok: mevcut miktar = " + product.getQuantity()
                            + ", talep edilen = " + movement.getQuantity());
        }

        if (movement.getMovementType() == MovementType.IN) {
            product.setQuantity(product.getQuantity() + movement.getQuantity());
        } else {
            product.setQuantity(product.getQuantity() - movement.getQuantity());
        }
        productRepository.save(product);

        movement.setProduct(product);
        movement.setMovementDate(LocalDateTime.now());
        return stockMovementRepository.save(movement);
    }
}