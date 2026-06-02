package com.session10_bai3.service;

import com.session10_bai3.entity.Product;
import com.session10_bai3.entity.WarehouseKeeper;
import com.session10_bai3.repository.ProductRepository;
import com.session10_bai3.repository.WarehouseKeeperRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InventoryService {

    private static final Logger logger = LoggerFactory.getLogger(InventoryService.class);

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private WarehouseKeeperRepository warehouseKeeperRepository;

    @Transactional
    public Product importProduct(String sku, Long quantity, Long keeperId) {
        WarehouseKeeper keeper = warehouseKeeperRepository.findById(keeperId)
                .orElseThrow(() -> new IllegalArgumentException("Khong tim thay nhan vien kho voi ID: " + keeperId));

        Product product = productRepository.findBySku(sku)
                .orElseThrow(() -> new IllegalArgumentException("Khong tim thay san pham voi ma SKU: " + sku));

        productRepository.importBySku(sku, quantity);

        logger.info("Nhan vien {} da nhap {} san pham {}", keeper.getFullName(), quantity, sku);

        product.setQuantity(product.getQuantity() + quantity);
        return product;
    }

    @Transactional
    public Product exportProduct(String sku, Long quantity, Long keeperId) {
        WarehouseKeeper keeper = warehouseKeeperRepository.findById(keeperId)
                .orElseThrow(() -> new IllegalArgumentException("Khong tim thay nhan vien kho voi ID: " + keeperId));

        Product product = productRepository.findBySku(sku)
                .orElseThrow(() -> new IllegalArgumentException("Khong tim thay san pham voi ma SKU: " + sku));

        if (quantity > product.getQuantity()) {
            throw new IllegalArgumentException("So luong xuat hang vuot qua ton kho hien tai!");
        }

        productRepository.exportBySku(sku, quantity);

        logger.info("Nhan vien {} da xuat {} san pham {}", keeper.getFullName(), quantity, sku);

        product.setQuantity(product.getQuantity() - quantity);
        return product;
    }

    public List<Product> getLowStockProducts() {
        logger.info("Kiem ke kho: Tim san pham co so luong < 5");
        return productRepository.findByQuantityLessThan(5L);
    }
}
