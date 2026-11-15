package com.binus.legacystore;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.Order;
import com.binus.legacystore.entities.Product;
import com.binus.legacystore.managers.StoreManager;
import com.binus.legacystore.template.report.CustomerReport;
import com.binus.legacystore.template.report.SalesReport;

import java.util.List;

public class ReportGenerator {

    public String generateSalesReport(StoreManager manager) {
        return new SalesReport().generate(manager);
    }

    public String generateCustomerReport(StoreManager manager) {
        return new CustomerReport().generate(manager);
    }

    public String generateInventoryReport(StoreManager manager) {
        return new CustomerReport().generate(manager);
    }
}
