package com.stocktakip.stocktrack.controller;

import com.stocktakip.stocktrack.entity.StockMovement;
import com.stocktakip.stocktrack.service.StockMovementService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock-movements")
public class StockMovementController {

    @Autowired
    private StockMovementService stockMovementService;

    @GetMapping
    public List<StockMovement> getAllMovements() {
        return stockMovementService.getAllMovements();
    }

    @GetMapping("/product/{productId}")
    public List<StockMovement> getMovementsByProduct(@PathVariable Long productId) {
        return stockMovementService.getMovementsByProduct(productId);
    }

    @PostMapping("/product/{productId}")
    public ResponseEntity<StockMovement> createMovement(
            @PathVariable Long productId,
            @Valid @RequestBody StockMovement movement) {
        StockMovement saved = stockMovementService.createMovement(productId, movement);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}