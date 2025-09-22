package com.vehicle;

import java.util.*;

public class ParkingLot {
    private List<ParkingSlot> slots = new ArrayList<>();
    private Map<String, Ticket> activeTickets = new HashMap<>();

    public ParkingLot(int twoWheelerCount, int fourWheelerCount) {
        for (int i = 0; i < twoWheelerCount; i++) {
            slots.add(new ParkingSlot("T" + i, SlotType.TWO_WHEELER));
        }
        for (int i = 0; i < fourWheelerCount; i++) {
            slots.add(new ParkingSlot("F" + i, SlotType.FOUR_WHEELER));
        }
    }

    public Ticket parkVehicle(Vehicle v) {
        for (ParkingSlot slot : slots) {
            if (slot.canFitVehicle(v)) {
                slot.assignVehicle(v);
                String ticketId = UUID.randomUUID().toString();
                Ticket ticket = new Ticket(ticketId, v, slot);
                activeTickets.put(ticketId, ticket);
                System.out.println("✅ Vehicle parked at slot: " + slot.getSlotId());
                return ticket;
            }
        }
        System.out.println("❌ No available slot for " + v.getType());
        return null;
    }

    public double unparkVehicle(String ticketId) {
        Ticket ticket = activeTickets.get(ticketId);
        if (ticket == null) {
            System.out.println("❌ Invalid ticket!");
            return -1;
        }

        Date exitTime = new Date();
        long duration = (exitTime.getTime() - ticket.getEntryTime().getTime()) / (1000 * 60 * 60);
        duration = Math.max(1, duration); // minimum 1 hour

        double fee = FeeCalculator.calculateFee(duration, ticket.getVehicle().getType());
        ticket.getSlot().removeVehicle();
        activeTickets.remove(ticketId);

        System.out.println("🚗 Vehicle unparked from slot: " + ticket.getSlot().getSlotId());
        System.out.println("💰 Parking Fee: ₹" + fee);
        return fee;
    }

    public void showStatus() {
        System.out.println("\n📊 Parking Lot Status:");
        for (ParkingSlot slot : slots) {
            System.out.println(slot.getSlotId() + " - " + (slot.isOccupied() ? "Occupied" : "Free"));
        }
    }
}
