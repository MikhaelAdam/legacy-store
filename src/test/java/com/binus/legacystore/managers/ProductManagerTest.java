package com.binus.legacystore.managers;

import com.binus.legacystore.entities.Product;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductManagerTest {
    ProductManager manager = ProductManager.getInstance();
    @Test
    void addProduct() {
        manager.addProduct(new Product(101, "Laptop Gaming X1", 18500000, 1, 2.5, 10));
        manager.addProduct(new Product(102, "Wireless Mouse",     350000, 1, 0.2, 50));
        Product laptop = manager.findProduct(103);
        assertNotNull(laptop);
    }
}