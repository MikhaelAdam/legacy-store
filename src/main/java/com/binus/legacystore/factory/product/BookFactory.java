package com.binus.legacystore.factory.product;

import com.binus.legacystore.entities.Product;
import com.binus.legacystore.entities.products.BookProduct;
import com.binus.legacystore.factory.IPFactory;
import com.binus.legacystore.managers.InventoryManager;

public class BookFactory implements IPFactory {
    private final InventoryManager manager = InventoryManager.getInstance();
    @Override
    public Product create(String name, double price) {
        BookProduct product = new BookProduct(name, price);
        product.setProductId(manager.getNewBook());
        return product;
    }

    @Override
    public Product create(String name, double price, double weight, int stock) {
        BookProduct product = new BookProduct(name, price, weight, stock);
        product.setProductId(manager.getNewBook());
        return product;
    }
}
