package com.binus.legacystore.helpers;

public class LoyaltyCalculator {
    public static double redeemablePoints(double loyaltyPoint, double finalTotal){
        double maxRedeemable =  Math.floor((finalTotal * 0.5) / 10000) * 100;
        return Math.min(loyaltyPoint, maxRedeemable);
    }
    public static double calculatePointsDisc(double loyaltyPoint, double finalTotal){
        return redeemablePoints(loyaltyPoint, finalTotal) * 100;
    }
}
