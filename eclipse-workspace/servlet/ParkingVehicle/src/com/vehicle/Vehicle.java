package com.vehicle;

public abstract class Vehicle {
    protected String regNumber;
    protected VehicleType type;

    public Vehicle(String regNumber, VehicleType type) {
        this.regNumber = regNumber;
        this.type = type;
    }

    public VehicleType getType() {
        return type;
    }

    public String getRegNumber() {
        return regNumber;
    }
}
