package com.binus.legacystore.template.print;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.Order;
import com.binus.legacystore.entities.OrderItem;
import com.binus.legacystore.entities.customers.CorporateCustomer;
import com.binus.legacystore.template.PrintGenerator;

public class InvoiceGenerator extends PrintGenerator {

    @Override
    protected String createHeader(Order order, Customer customer) {
        StringBuilder sb = new StringBuilder();
        sb.append("====================================================\n");
        sb.append("                LEGACY STORE                       \n");
        sb.append("         Jl. Kemanggisan Ilir III No. 45            \n");
        sb.append("              Jakarta Barat 11480                   \n");
        sb.append("           Phone: (021) 1234-5678                   \n");
        sb.append("           NPWP: 01.234.567.8-901.000               \n");
        sb.append("====================================================\n");
        sb.append("                   INVOICE                          \n");
        sb.append("====================================================\n");

        sb.append("Invoice #: INV-").append(order.getOrderId()).append("\n");
        sb.append("Date: ").append(order.getOrderDate()).append("\n");
        sb.append("\n");
        sb.append("Bill To:\n");
        sb.append("  ").append(customer.getName()).append("\n");
        sb.append("  ").append(customer.getEmail()).append("\n");
        sb.append("  ").append(customer.getPhoneNumber()).append("\n");
        sb.append("\n");
        sb.append("Shipping Address:\n");
        sb.append("  ").append(customer.getStreet()).append("\n");
        sb.append("  ").append(customer.getCity()).append(", ").append(customer.getPostalCode()).append("\n");
        sb.append("  ").append(customer.getCountry()).append("\n");
        sb.append("----------------------------------------------------\n");
        return sb.toString();
    }

    @Override
    protected String createBody(Order order, Customer customer) {
        StringBuilder sb = new StringBuilder();
        if (customer.getLabel().equalsIgnoreCase("VIP")) {
            sb.append(">>> VIP CUSTOMER <<<\n");
        } else if (customer.getLabel().equalsIgnoreCase("MEMBER")) {
            sb.append(">>> MEMBER <<<\n");
        } else if (customer.getLabel().equalsIgnoreCase("CORPORATE")) {
            sb.append(">>> CORPORATE CUSTOMER <<<\n");
            String taxID = ((CorporateCustomer) customer).getTaxId();
            if (taxID != null) {
                sb.append("Tax ID: ").append(taxID).append("\n");
            }
        }

        sb.append("\n");
        sb.append(String.format("%-30s %5s %12s %12s\n", "Item", "Qty", "Unit Price", "Subtotal"));
        sb.append("----------------------------------------------------\n");
        for (OrderItem item : order.getItems()) {
            String name = item.productName;
            if (name.length() > 28) {
                name = name.substring(0, 28);
            }
            sb.append(String.format("%-30s %5d %12.2f %12.2f\n",
                    name, item.quantity, item.unitPrice, item.subtotal));
        }
        sb.append("----------------------------------------------------\n");

        sb.append(String.format("%-49s %12.2f\n", "Subtotal:", order.getSubtotal()));
        if (order.getDiscount() > 0) {
            sb.append(String.format("%-49s %12.2f\n", "Discount:", -order.getDiscount()));
        }
        sb.append(String.format("%-49s %12.2f\n", "Shipping:", order.getShipping()));
        sb.append(String.format("%-49s %12.2f\n", "Tax (11%):", order.getTax()));
        sb.append("====================================================\n");
        sb.append(String.format("%-49s %12.2f\n", "TOTAL (IDR):", order.getTotal()));
        sb.append("====================================================\n");

        sb.append("Payment Method: ").append(order.getPaymentType().asString()).append("\n");
        sb.append("Shipping Method: ").append(order.getShippingMethod().asString()).append("\n");
        sb.append("Status: ").append(order.getStatus().asString()).append("\n");
        sb.append("Points Redeemed: ").append(order.getPointsToRedeem()).append("\n");

        if (order.isGift()) {
            sb.append("\n*** GIFT ORDER ***\n");
            sb.append("Gift Message: ").append(order.getGiftMessage()).append("\n");
        }

        sb.append("\n");
        sb.append("Thank you for your business!\n");
        sb.append("====================================================\n");

        return sb.toString();
    }
}
