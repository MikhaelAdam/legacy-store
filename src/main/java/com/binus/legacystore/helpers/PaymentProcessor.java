package com.binus.legacystore.helpers;

import com.binus.legacystore.Logger;
import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.IPayment;

// For the new features
public class PaymentProcessor {

    public static boolean processPayment(IPayment payment, Customer customer, double amount) {
        if (payment == null){
            new Logger("[PAY]").log("No payment type is specified");
            return false;
        }
        return payment.processPayment(customer, amount);
    }

    public static boolean refundPayment(IPayment paymentType, int customerID, double amount) {
        new Logger("[PAY]").log("Refund requested for " + paymentType + " of Rp " + amount);
        paymentType.refundPayment(customerID, amount);
        return true;
    }

//    public String lastTransactionId;
//
//    public String getLastTransactionId() {
//        return lastTransactionId;
//    }
}
