package com.binus.legacystore;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.Order;
import com.binus.legacystore.entities.OrderItem;
import com.binus.legacystore.entities.customers.CorporateCustomer;

public class Invoice {

    public String generateInvoice(Order order, Customer customer) {

    return "";

    }

    public String generateReceipt(Order order, Customer customer) {
        StringBuilder sb = new StringBuilder();
        sb.append("====================================================\n");
        sb.append("                LEGACY STORE                       \n");
        sb.append("         Jl. Kemanggisan Ilir III No. 45            \n");
        sb.append("              Jakarta Barat 11480                   \n");
        sb.append("====================================================\n");
        sb.append("                  RECEIPT                          \n");
        sb.append("====================================================\n");
        sb.append("Receipt #: RCP-").append(order.getOrderId()).append("\n");
        sb.append("Date: ").append(order.getOrderDate()).append("\n");
        sb.append("Customer: ").append(customer.getName()).append("\n");
        sb.append("----------------------------------------------------\n");
        for (OrderItem item : order.getItems()) {
            sb.append(item.productName)
              .append(" x").append(item.quantity)
              .append(" = Rp ").append(item.subtotal).append("\n");
        }
        sb.append("----------------------------------------------------\n");
        sb.append("TOTAL: Rp ").append(order.getTotal()).append("\n");
        sb.append("Payment: ").append(order.getPaymentType()).append("\n");
        sb.append("====================================================\n");
        sb.append("Thank you!\n");
        return sb.toString();
    }
}
