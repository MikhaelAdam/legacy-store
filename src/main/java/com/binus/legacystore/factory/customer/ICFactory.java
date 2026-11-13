package com.binus.legacystore.factory.customer;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.params.CustomerBuilder;

public interface ICFactory {
    Customer createCustomer(CustomerBuilder builder);
}
