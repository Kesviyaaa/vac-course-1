package com.vehicle;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        // Your test code
        ParkingLot lot = new ParkingLot(2, 2);

        Vehicle bike = new Bike("TN-01-AB-1234");
        Ticket bikeTicket = lot.parkVehicle(bike);

        Vehicle car = new Car("TN-02-CD-5678");
        Ticket carTicket = lot.parkVehicle(car);

        lot.showStatus();

        Thread.sleep(2000); // simulate delay

        lot.unparkVehicle(bikeTicket.getTicketId());
        lot.unparkVehicle(carTicket.getTicketId());

        lot.showStatus();
    }
}

