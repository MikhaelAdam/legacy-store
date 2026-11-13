package com.binus.legacystore.managers;

import com.binus.legacystore.entities.Product;
import com.binus.legacystore.factory.product.BookFactory;
import com.binus.legacystore.factory.product.ClothingFactory;
import com.binus.legacystore.factory.product.ElectroFactory;
import com.binus.legacystore.factory.product.FoodFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InventoryManagerTest {
    private static final InventoryManager manager = InventoryManager.getInstance();

    @BeforeAll
    static void setup(){
        manager.addProduct(new ElectroFactory().create("Laptop Gaming X1", 18500000, 2.5, 10));
        manager.addProduct(new ElectroFactory().create("Wireless Mouse",350000,  0.2, 50));
        manager.addProduct(new ElectroFactory().create("Mechanical Keyboard", 1200000, 1.1, 20));
        manager.addProduct(new BookFactory().create("Clean Code (Book)",  450000, 0.6, 30));
        manager.addProduct(new BookFactory().create("Refactoring (Book)", 550000, 0.7, 25));
        manager.addProduct(new ClothingFactory().create("T-Shirt Polos",150000, 0.3, 100));
        manager.addProduct(new FoodFactory().create("Kopi Arabika 200g",95000, 0.2, 80));
    }

    @Test
    void findById() {
        Product p = manager.findById(101);
        assertNotNull(p);
        assertEquals("Laptop Gaming X1", p.getName());
    }

    @Test
    void findByName() {
        Product p = manager.findByName("Laptop Gaming X1");
        assertNotNull(p);
        assertEquals("Laptop Gaming X1", p.getName());
    }
}