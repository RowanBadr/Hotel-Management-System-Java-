package com.hotel.managment;

import com.hotel.models.*;
import com.hotel.services.Service;
import java.util.ArrayList;
import java.util.HashMap;
import com.hotel.models.Room;

public class Hotel {
    private String hotelName;
    private HashMap<String, Room> rooms;

    public Hotel(String hotelName) {
        this.hotelName = hotelName;
        this.rooms = new HashMap<>();
    }
    public void addRoom(Room room) {
        if (rooms.containsKey(room.getRoomNumber())) {
            System.out.println("Room " + room.getRoomNumber() + " already exists");
            return;
        }
        rooms.put(room.getRoomNumber(), room);
    }

    public Room getRoom(String roomNumber) {
        return rooms.get(roomNumber);
    }

    public void bookRoom(String roomNumber, Customer customer, Service... services) {

        Room room = rooms.get(roomNumber);

        if (room == null) {
            System.out.println("Room " + roomNumber + " not found");
            return;
        }

        if (room.isBooked()) {
            System.out.println("Room " + roomNumber + " is not available");
            return;
        }

        room.bookRoom(customer);
        room.addMultipleServices(services);
    }

    public void displayBookingDetails(String roomNumber) {

        Room room = rooms.get(roomNumber);

        if (room == null) {
            System.out.println("Room " + roomNumber + " not found");
            return;
        }

        System.out.println(room.getBookingDetails());
    }

    public void displayAllRooms() {
        for (Room r : rooms.values()) {
            String status = r.isBooked() ? "Booked" : "Available";
            System.out.println(r.getDescription() + " - Room " +
                    r.getRoomNumber() + " (" + status + ")");
        }
    }

    public ArrayList<Room> getAvailableRooms() {
        ArrayList<Room> list = new ArrayList<>();
        for (Room r : rooms.values()) {
            if (!r.isBooked()) {
                list.add(r);
            }
        }
        return list;
    }

    public String getHotelName() {
        return hotelName;
    }
}

