package com.binus.legacystore.template.report;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.Order;
import com.binus.legacystore.entities.Product;
import com.binus.legacystore.managers.StoreManager;
import com.binus.legacystore.template.ReportGenerator;

import java.util.List;

public class InventoryReport extends ReportGenerator {
    @Override
    protected String createHeader(StoreManager manager) {
        StringBuilder sb = new StringBuilder();
        sb.append("====================================================\n");
        sb.append("            INVENTORY REPORT                        \n");
        sb.append("====================================================\n");
        sb.append("Generated: ").append(new java.util.Date()).append("\n\n");

        int totalProducts = manager.getProducts().size();
        int outOfStockCount = 0;
        int lowStockCount = 0;
        double totalInventoryValue = 0;

        for (Product p : manager.getProducts()) {
            if (p.getStockQuantity() == 0) outOfStockCount++;
            else if (p.getStockQuantity() < 10) lowStockCount++;
            totalInventoryValue += p.getPrice() * p.getStockQuantity();
        }

        sb.append("Total Products: ").append(totalProducts).append("\n");
        sb.append("Out of Stock: ").append(outOfStockCount).append("\n");
        sb.append("Low Stock (<10): ").append(lowStockCount).append("\n");
        sb.append("Total Inventory Value: Rp ").append(totalInventoryValue).append("\n\n");
        return sb.toString();
    }

    @Override
    protected String createBody(StoreManager manager) {
        StringBuilder sb = new StringBuilder();
        sb.append("Product List:\n");
        sb.append("----------------------------------------------------\n");
        for (Product p : manager.getProducts()) {
            sb.append(p.getProductId()).append(" - ").append(p.getName());
            sb.append(" (").append(p.getCategoryLabel()).append(")");
            sb.append(" - Stock: ").append(p.getStockQuantity());
            sb.append(" - Price: Rp ").append(p.getPrice());
            sb.append("\n");
        }
        sb.append("====================================================\n");
        return sb.toString();
    }
}
