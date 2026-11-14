package com.binus.legacystore.entities.payments;

import com.binus.legacystore.Logger;
import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.IPayment;

public class BankTransferPayment implements IPayment {
    private final Logger logger = new Logger("[PAY]");
    @Override
    public boolean processPayment(Customer customer, double amount) {
        logger.log("Processing BANK_TRANSFER for " + customer.getName());
        return true;
    }

    @Override
    public String getPayment() {
        return "BANK_TRANSFER";
    }

    @Override
    public boolean refundPayment(Customer customer, double amount) {
        logger.log("Refund requested for " + getPayment() + " of Rp " + amount);
        // TODO: implement actual refund logic
        return true;
    }
}
