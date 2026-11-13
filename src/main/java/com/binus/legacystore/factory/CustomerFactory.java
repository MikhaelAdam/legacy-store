package com.binus.legacystore.factory;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.customers.CorporateCustomer;
import com.binus.legacystore.entities.customers.MemberCustomer;
import com.binus.legacystore.entities.customers.RegulerCustomer;
import com.binus.legacystore.entities.customers.VIPCustomer;
import com.binus.legacystore.managers.CustomerManager;
import com.binus.legacystore.params.CustomerBuilder;

public class CustomerFactory {
    private final CustomerManager manager = CustomerManager.getInstance();

    public RegulerCustomer createReguler(CustomerBuilder builder){
        int id = builder.getId();
        if (isExist(id)) return null;
        RegulerCustomer customer = new RegulerCustomer(
                id != 0 ? id : manager.getNext(),
                builder.getName(),
                builder.getEmail()
        );
        setupEssential(builder, customer);
        return customer;
    }

    public MemberCustomer createMember(CustomerBuilder builder){
        int id = builder.getId();
        if (isExist(id)) return null;
        MemberCustomer customer = new MemberCustomer(
                id != 0 ? id : manager.getNext(),
                builder.getName(),
                builder.getEmail()
        );
        setupEssential(builder, customer);
        return customer;
    }

    public VIPCustomer createVIP(CustomerBuilder builder){
        int id = builder.getId();
        if (isExist(id)) return null;
        VIPCustomer customer = new VIPCustomer(
                id != 0 ? id : manager.getNext(),
                builder.getName(),
                builder.getEmail()
        );
        setupEssential(builder, customer);
        return customer;
    }

    public CorporateCustomer createCorporate(CustomerBuilder builder){
        int id = builder.getId();
        if (isExist(id)) return null;
        CorporateCustomer customer = new CorporateCustomer(
                id != 0 ? id : manager.getNext(),
                builder.getName(),
                builder.getEmail()
        );
        setupEssential(builder, customer);
        customer.setTaxId(builder.getTaxId());
        customer.setContactPerson(builder.getContactPerson());
        return customer;
    }
    private boolean isExist(int id) {
        if (manager.findCustomer(id) != null) {
            System.err.println("ID exist");
            return true;
        }
        return false;
    }

    private static void setupEssential(CustomerBuilder builder, Customer customer) {
        customer.setPhoneNumber(builder.getPhoneNumber());
        customer.setCountry(builder.getCountry());
        customer.setCity(builder.getCity());
        customer.setStreet(builder.getStreet());
        customer.setPostalCode(builder.getPostalCode());
    }
}
