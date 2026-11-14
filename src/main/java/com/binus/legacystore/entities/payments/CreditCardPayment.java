package com.binus.legacystore.entities.payments;

import com.binus.legacystore.Logger;
import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.IPayment;

public class CreditCardPayment implements IPayment {
    private final Logger logger = new Logger("[PAY]");
    @Override
    public boolean processPayment(Customer customer, double amount) {
        logger.log("Processing CREDIT_CARD payment for " + customer.getName() + " of Rp " + amount);
        if (amount > 100000000) {
            logger.log("Amount exceeds credit card limit");
            return false;
        }
        return true;
    }

    @Override
    public String getPayment() {
        return "CREDIT_CARD";
    }

    @Override
    public boolean refundPayment(Customer customer, double amount) {
        logger.log("Refund requested for " + getPayment() + " of Rp " + amount);
        // TODO: implement actual refund logic
        return true;
    }
}
