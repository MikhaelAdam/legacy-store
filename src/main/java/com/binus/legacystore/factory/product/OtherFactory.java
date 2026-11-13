package com.binus.legacystore.factory.product;

import com.binus.legacystore.entities.Product;
import com.binus.legacystore.entities.products.OtherProduct;
import com.binus.legacystore.factory.IPFactory;
import com.binus.legacystore.managers.InventoryManager;

public class OtherFactory implements IPFactory {
    private final InventoryManager manager = InventoryManager.getInstance();
    @Override
    public Product create(String name, double price) {
        OtherProduct product = new OtherProduct(name, price);
        product.setProductId(manager.getNewOther());
        return product;
    }

    @Override
    public Product create(String name, double price, double weight, int stock) {
        OtherProduct product = new OtherProduct(name, price, weight, stock);
        product.setProductId(manager.getNewOther());
        return product;
    }
}
