package com.binus.legacystore.factory.product;

import com.binus.legacystore.entities.Product;
import com.binus.legacystore.entities.products.ElectronicProduct;
import com.binus.legacystore.factory.IPFactory;
import com.binus.legacystore.managers.InventoryManager;

public class ElectroFactory implements IPFactory {
    private final InventoryManager manager = InventoryManager.getInstance();
    @Override
    public Product create(String name, double price) {
        ElectronicProduct product = new ElectronicProduct(name, price);
        product.setProductId(manager.getNewElectronic());
        return product;
    }

    @Override
    public Product create(String name, double price, double weight, int stock) {
        ElectronicProduct product = new ElectronicProduct(name, price, weight, stock);
        product.setProductId(manager.getNewElectronic());
        return product;
    }
}
