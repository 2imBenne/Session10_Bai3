package com.session10_bai3.controller;

import com.session10_bai3.dto.InventoryRequest;
import com.session10_bai3.entity.Product;
import com.session10_bai3.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @PostMapping("/import")
    public ResponseEntity<Product> importProduct(@RequestBody InventoryRequest request) {
        Product product = inventoryService.importProduct(request.getSku(), request.getQuantity(), request.getKeeperId());
        return ResponseEntity.ok(product);
    }

    @PostMapping("/export")
    public ResponseEntity<Product> exportProduct(@RequestBody InventoryRequest request) {
        Product product = inventoryService.exportProduct(request.getSku(), request.getQuantity(), request.getKeeperId());
        return ResponseEntity.ok(product);
    }

    @GetMapping("/low-stock")
    public ResponseEntity<List<Product>> getLowStock() {
        return ResponseEntity.ok(inventoryService.getLowStockProducts());
    }
}
