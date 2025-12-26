package com.hotel.models;


import com.hotel.services.Service;

import java.util.ArrayList;

public abstract class Room {
    private String roomNumber;
    private double baseRate;
    private ArrayList<Service> services;
    private boolean isBooked;
    private Customer customer;

    public Room(String roomNumber, double baseRate) {
        this.roomNumber = roomNumber;
        this.baseRate = baseRate;
        this.services = new ArrayList<>();
        this.isBooked = false;
        this.customer = null;

        if (roomNumber == null || roomNumber.isEmpty()) {
            System.out.println("Invalid room number: cannot be empty!");
            return;
        }

        if (baseRate <= 0) {
            System.out.println("Invalid base rate: must be positive!");
            return;
        }
    }

    public void addService(Service service) {
        if (!isBooked) {
            System.out.println(" Can't add service,room is not booked!");
            return;
        }
        services.add(service);
    }

    public void addMultipleServices(Service... services) {
        for (Service s : services) {
            addService(s);
        }
    }

    public double getTotalCost() {
        double total = baseRate;
        for (Service s : services) {
            total += s.getCost();
        }
        return total;
    }

    public abstract String getDescription();

    public String getRoomNumber() {
        return roomNumber;
    }

    public double getBaseRate() {
        return baseRate;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public Customer getCustomer() {
        return customer;
    }

    public ArrayList<Service> getServices() {
        return new ArrayList<>(services);
    }

    public void bookRoom(Customer customer) {

        if (isBooked) {
            System.out.println("Room is already booked");
            return;
        }

        this.customer = customer;
        this.isBooked = true;
    }

    public String getBookingDetails() {

        if (!isBooked) {
            return "Room " + roomNumber + " is not booked.";
        }

        String servicesText = "";

        if (services.isEmpty()) {
            servicesText = "No services added";
        } else {
            for (Service s : services) {
                servicesText += String.format("- %s ($%.2f)\n", s.getName(), s.getCost());
            }
        }

        String result = String.format(
                "=== Booking Details ===\n" +
                        "Room Number: %s\n" +
                        "Room Type: %s\n" +
                        "Customer Name: %s\n" +
                        "Customer Email: %s\n" +
                        "Customer Phone: %s\n" +
                        "Base Rate: $%.2f\n" +
                        "Services:\n%s" +
                        "Total Cost: $%.2f",
                roomNumber,
                getDescription(),
                customer.getName(),
                customer.getEmail(),
                customer.getPhoneNumber(),
                baseRate,
                servicesText,
                getTotalCost()
        );

        return result;
    }

}



