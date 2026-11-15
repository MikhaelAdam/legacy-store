package com.binus.legacystore.template.print;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.Order;
import com.binus.legacystore.entities.OrderItem;
import com.binus.legacystore.template.PrintGenerator;

public class ReceiptGenerator extends PrintGenerator {
    @Override
    protected String createHeader(Order order, Customer customer) {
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
        return sb.toString();
    }

    @Override
    protected String createBody(Order order, Customer customer) {
        StringBuilder sb = new StringBuilder();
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
