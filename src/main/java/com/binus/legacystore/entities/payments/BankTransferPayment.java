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
}
