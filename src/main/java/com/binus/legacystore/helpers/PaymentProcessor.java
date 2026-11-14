package com.binus.legacystore.helpers;

import com.binus.legacystore.Logger;
import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.IPayment;

// For the new features
public class PaymentProcessor {

    private Logger logger = new Logger("[PAY]");

    public boolean processPayment(IPayment payment, Customer customer, double amount) {
        if (payment == null){
            logger.log("No payment type is specified");
            return false;
        }
        return payment.processPayment(customer, amount);
    }

    public boolean processCash(double amount) {
        logger.log("Processing CASH payment of Rp " + amount);
        return true;
    }

    public boolean processCreditCard(Customer customer, double amount) {
        logger.log("Processing CREDIT_CARD payment for " + customer.getName() + " of Rp " + amount);
        if (amount > 100000000) {
            logger.log("Amount exceeds credit card limit");
            return false;
        }
        return true;
    }

    public boolean processBankTransfer(Customer customer) {
        logger.log("Processing BANK_TRANSFER for " + customer.getName());
        return true;
    }

    public boolean handleEWallet(double amount, Customer customer) {
        logger.log("Handling E_WALLET payment of Rp " + amount + " for " + customer.getName());
        if (amount > 20000000) {
            logger.log("Amount exceeds e-wallet limit");
            return false;
        }
        return true;
    }

    public boolean refundPayment(IPayment paymentType, Customer customer, double amount) {
        logger.log("Refund requested for " + paymentType + " of Rp " + amount);
        // TODO: implement actual refund logic
        return true;
    }

    public String lastTransactionId;

    public String getLastTransactionId() {
        return lastTransactionId;
    }
}
