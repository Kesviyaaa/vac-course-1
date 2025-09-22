package com.vehicle;

public class FeeCalculator {
    public static double calculateFee(long hours, VehicleType type) {
        if (type == VehicleType.TWO_WHEELER) {
            return hours * 10; // ₹10/hour
        } else {
            return hours * 20; // ₹20/hour
        }
    }
}
