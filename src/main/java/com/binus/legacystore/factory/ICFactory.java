package com.binus.legacystore.factory;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.params.CustomerBuilder;

public interface ICFactory {
    Customer create(CustomerBuilder builder);
}
