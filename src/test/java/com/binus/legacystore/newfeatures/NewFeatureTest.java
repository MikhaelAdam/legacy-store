package com.binus.legacystore.newfeatures;

import com.binus.legacystore.factory.product.BookFactory;
import com.binus.legacystore.factory.product.ClothingFactory;
import com.binus.legacystore.factory.product.ElectroFactory;
import com.binus.legacystore.factory.product.FoodFactory;
import com.binus.legacystore.managers.Store;
import org.junit.jupiter.api.BeforeAll;

public class NewFeatureTest {
    private static final Store manager = new Store();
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
}
