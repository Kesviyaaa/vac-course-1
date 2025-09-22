package com.vehicle;

import java.util.Date;

public class Ticket {
    private String ticketId;
    private Vehicle vehicle;
    private Date entryTime;
    private ParkingSlot slot;

    public Ticket(String ticketId, Vehicle vehicle, ParkingSlot slot) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.slot = slot;
        this.entryTime = new Date();
    }

    public Date getEntryTime() {
        return entryTime;
    }

    public ParkingSlot getSlot() {
        return slot;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getTicketId() {
        return ticketId;
    }
}
