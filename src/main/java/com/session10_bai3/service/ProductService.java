package com.session10_bai3.service;

import com.session10_bai3.entity.Product;
import com.session10_bai3.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private static final Logger logger = LoggerFactory.getLogger(ProductService.class);

    @Autowired
    private ProductRepository productRepository;

    public Product createProduct(Product product) {
        logger.info("Tao san pham moi: {}", product.getName());
        return productRepository.save(product);
    }
}
