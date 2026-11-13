package com.binus.legacystore.factory.product;

import com.binus.legacystore.entities.Product;
import com.binus.legacystore.entities.products.ClothingProduct;
import com.binus.legacystore.factory.IPFactory;
import com.binus.legacystore.managers.InventoryManager;

public class ClothingFactory implements IPFactory {
    private final InventoryManager manager = InventoryManager.getInstance();
    @Override
    public Product create(String name, double price) {
        ClothingProduct product = new ClothingProduct(name, price);
        product.setProductId(manager.getNewClothing());
        return product;
    }

    @Override
    public Product create(String name, double price, double weight, int stock) {
        ClothingProduct product = new ClothingProduct(name, price, weight, stock);
        product.setProductId(manager.getNewClothing());
        return product;
    }
}
