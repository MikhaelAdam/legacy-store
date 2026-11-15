package com.binus.legacystore.template.report;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.Order;
import com.binus.legacystore.managers.StoreManager;
import com.binus.legacystore.template.ReportGenerator;

import java.util.List;

public class CustomerReport extends ReportGenerator {
    @Override
    protected String createHeader(StoreManager manager) {
        StringBuilder sb = new StringBuilder();
        sb.append("====================================================\n");
        sb.append("            CUSTOMER REPORT                         \n");
        sb.append("====================================================\n");
        sb.append("Generated: ").append(new java.util.Date()).append("\n\n");

        int totalCustomers = manager.getCustomers().size();
        int activeCustomers = 0;
        int regularCount = 0;
        int memberCount = 0;
        int vipCount = 0;
        int corporateCount = 0;

        for (Customer c : manager.getCustomers()) {
            if (c.isActive()) activeCustomers++;
            if (c.getLabel().equalsIgnoreCase("REGULER") ) regularCount++;
            else if (c.getLabel().equalsIgnoreCase("MEMBER") ) memberCount++;
            else if (c.getLabel().equalsIgnoreCase("VIP") ) vipCount++;
            else if (c.getLabel().equalsIgnoreCase("CORPORATE") ) corporateCount++;
        }

        sb.append("Total Customers: ").append(totalCustomers).append("\n");
        sb.append("Active Customers: ").append(activeCustomers).append("\n");
        sb.append("  Regular: ").append(regularCount).append("\n");
        sb.append("  Member: ").append(memberCount).append("\n");
        sb.append("  VIP: ").append(vipCount).append("\n");
        sb.append("  Corporate: ").append(corporateCount).append("\n\n");
        return sb.toString();
    }

    @Override
    protected String createBody(StoreManager manager) {
        StringBuilder sb = new StringBuilder();
        sb.append("Customer List:\n");
        sb.append("----------------------------------------------------\n");
        for (Customer c : manager.getCustomers()) {
            sb.append(c.getId()).append(" - ").append(c.getName());
            sb.append(" (").append(c.getLabel()).append(")");
            sb.append(" - Spent: Rp ").append(c.getTotalSpent());
            sb.append("\n");
        }
        sb.append("====================================================\n");
        return sb.toString();
    }
}
