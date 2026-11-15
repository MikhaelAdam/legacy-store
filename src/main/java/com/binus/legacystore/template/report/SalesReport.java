package com.binus.legacystore.template.report;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.Order;
import com.binus.legacystore.managers.StoreManager;
import com.binus.legacystore.template.ReportGenerator;

import java.util.List;

public class SalesReport extends ReportGenerator {
    @Override
    protected String createHeader(StoreManager manager) {
        StringBuilder sb = new StringBuilder();
        sb.append("====================================================\n");
        sb.append("              SALES REPORT                          \n");
        sb.append("====================================================\n");
        sb.append("Generated: ").append(new java.util.Date()).append("\n\n");

        double totalSales = 0;
        double totalDiscount = 0;
        double totalTax = 0;
        double totalShipping = 0;
        int orderCount = 0;

        for (Order o : manager.getOrders()) {
            if (!o.getStatus().equals("CANCELLED")) {
                totalSales += o.getTotal();
                totalDiscount += o.getDiscount();
                totalTax += o.getTax();
                totalShipping += o.getShipping();
                orderCount++;
            }
        }

        sb.append("Total Orders: ").append(orderCount).append("\n");
        sb.append("Total Sales: Rp ").append(totalSales).append("\n");
        sb.append("Total Discount: Rp ").append(totalDiscount).append("\n");
        sb.append("Total Tax: Rp ").append(totalTax).append("\n");
        sb.append("Total Shipping: Rp ").append(totalShipping).append("\n");
        sb.append("Average Order Value: Rp ");
        if (orderCount > 0) {
            sb.append(totalSales / orderCount);
        } else {
            sb.append("0");
        }
        sb.append("\n\n");
        return sb.toString();
    }

    @Override
    protected String createBody(StoreManager manager) {
        StringBuilder sb = new StringBuilder();
        sb.append("Order Details:\n");
        sb.append("----------------------------------------------------\n");
        for (Order o : manager.getOrders()) {
            sb.append("Order #").append(o.getOrderId());
            sb.append(" - ").append(o.getStatus());
            sb.append(" - Rp ").append(o.getTotal());
            sb.append("\n");
        }
        sb.append("====================================================\n");
        return sb.toString();
    }
}
