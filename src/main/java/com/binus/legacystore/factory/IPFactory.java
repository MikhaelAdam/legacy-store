package com.binus.legacystore.factory;

import com.binus.legacystore.entities.Product;

public interface IPFactory {
    Product create(String name, double price);
    Product create(String name, double price, double weight, int stock);
}
