package com.binus.legacystore.factory.customer;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.customers.CorporateCustomer;
import com.binus.legacystore.factory.ICFactory;
import com.binus.legacystore.helpers.CustomerHelper;
import com.binus.legacystore.managers.CustomerManager;
import com.binus.legacystore.params.CustomerBuilder;

public class CorpoFactory implements ICFactory {
    private final CustomerManager manager = CustomerManager.getInstance();

    @Override
    public Customer create(CustomerBuilder builder) {
        int id = builder.getId();
        if (CustomerHelper.isExist(id)) return null;
        CorporateCustomer customer = new CorporateCustomer(
                id != 0 ? id : manager.getNext(),
                builder.getName(),
                builder.getEmail()
        );
        CustomerHelper.setupEssential(builder, customer);
        if (builder.getTaxId().isBlank() || builder.getContactPerson().isBlank()){
            return null;
        }
        customer.setTaxId(builder.getTaxId());
        customer.setContactPerson(builder.getContactPerson());
        return customer;
    }
}
