package com.binus.legacystore.entities.products;

import com.binus.legacystore.entities.Product;

public class ClothingProduct extends Product {
    public ClothingProduct(String name, double price, double weight, int stock) {
        super(name, price, weight, stock);
    }

    public ClothingProduct(String name, double price) {
        super(name, price);
    }

    public ClothingProduct() {
    }

    @Override
    public String getCategoryLabel() {
        return "Clothing";
    }
}
