package com.binus.legacystore.entities.products;

import com.binus.legacystore.entities.Product;

public class BookProduct extends Product {
    public BookProduct() {
    }

    public BookProduct(String name, double price) {
        super(name, price);
    }

    public BookProduct(String name, double price, double weight, int stock) {
        super(name, price, weight, stock);
    }

    @Override
    public String getCategoryLabel() {
        return "Books";
    }
}
