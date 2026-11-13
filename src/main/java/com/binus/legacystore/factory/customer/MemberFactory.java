package com.binus.legacystore.factory.customer;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.customers.MemberCustomer;
import com.binus.legacystore.factory.ICFactory;
import com.binus.legacystore.helpers.CustomerHelper;
import com.binus.legacystore.managers.CustomerManager;
import com.binus.legacystore.params.CustomerBuilder;

public class MemberFactory implements ICFactory {
    private final CustomerManager manager = CustomerManager.getInstance();

    @Override
    public Customer create(CustomerBuilder builder) {
        int id = builder.getId();
        if (CustomerHelper.isExist(id)) return null;
        MemberCustomer customer = new MemberCustomer(
                id != 0 ? id : manager.getNext(),
                builder.getName(),
                builder.getEmail()
        );
        CustomerHelper.setupEssential(builder, customer);
        return customer;
    }
}
