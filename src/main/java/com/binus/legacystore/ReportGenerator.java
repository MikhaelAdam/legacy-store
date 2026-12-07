package com.binus.legacystore;

import com.binus.legacystore.managers.Store;
import com.binus.legacystore.template.report.CustomerReport;
import com.binus.legacystore.template.report.InventoryReport;
import com.binus.legacystore.template.report.LoyaltyReport;
import com.binus.legacystore.template.report.SalesReport;

public class ReportGenerator {

    public String generateSalesReport(Store manager) {
        return new SalesReport().generate(manager);
    }

    public String generateCustomerReport(Store manager) {
        return new CustomerReport().generate(manager);
    }

    public String generateInventoryReport(Store manager) {
        return new InventoryReport().generate(manager);
    }
    public String generateLoyaltyReport(Store manager){ return new LoyaltyReport().generate(manager); }

}
