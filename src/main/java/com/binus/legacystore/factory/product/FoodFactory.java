package com.binus.legacystore.factory.product;

import com.binus.legacystore.entities.Product;
import com.binus.legacystore.entities.products.FoodProduct;
import com.binus.legacystore.factory.IPFactory;
import com.binus.legacystore.managers.InventoryManager;

public class FoodFactory implements IPFactory {
    private final InventoryManager manager = InventoryManager.getInstance();
    @Override
    public Product create(String name, double price) {
        FoodProduct product = new FoodProduct(name, price);
        product.setProductId(manager.getNewFood());
        return product;
    }

    @Override
    public Product create(String name, double price, double weight, int stock) {
        FoodProduct product = new FoodProduct(name, price, weight, stock);
        product.setProductId(manager.getNewFood());
        return product;
    }
}
