package com.vehicle;

public class ParkingSlot {
    private String slotId;
    private SlotType type;
    private boolean isOccupied;
    private Vehicle vehicle;

    public ParkingSlot(String slotId, SlotType type) {
        this.slotId = slotId;
        this.type = type;
        this.isOccupied = false;
    }

    public boolean canFitVehicle(Vehicle vehicle) {
        return !isOccupied && type.name().equals(vehicle.getType().name());
    }

    public void assignVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.isOccupied = true;
    }

    public void removeVehicle() {
        this.vehicle = null;
        this.isOccupied = false;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public String getSlotId() {
        return slotId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }
}