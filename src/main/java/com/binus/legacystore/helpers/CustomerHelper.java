package com.binus.legacystore.helpers;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.managers.CustomerManager;
import com.binus.legacystore.params.CustomerBuilder;

public class CustomerHelper {
    public static boolean isExist(int id, CustomerManager manager) {
        if (manager.findCustomer(id) != null) {
            System.err.println("ID exist");
            return true;
        }
        return false;
    }
    public static boolean isExist(int id) {
        CustomerManager manager = CustomerManager.getInstance();
        if (manager.findCustomer(id) != null) {
            System.err.println("ID exist");
            return true;
        }
        return false;
    }

    public static void setupEssential(CustomerBuilder builder, Customer customer) {
        customer.setPhoneNumber(builder.getPhoneNumber());
        customer.setCountry(builder.getCountry());
        customer.setCity(builder.getCity());
        customer.setStreet(builder.getStreet());
        customer.setPostalCode(builder.getPostalCode());
    }
}
