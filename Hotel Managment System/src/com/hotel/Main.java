package com.hotel;
import com.hotel.managment.Hotel;
import com.hotel.models.*;
import com.hotel.services.DiningService;
import com.hotel.services.GymService;
import com.hotel.services.SpaService;

public class Main {
    public static void main(String[] args) {
        // Create hotel instance
        Hotel hotel = new Hotel("Grand Plaza Hotel");
        System.out.println("=== " + hotel.getHotelName() + " ===");
        System.out.println();

        // Add rooms to the hotel
        hotel.addRoom(new StandardRoom("101", 200));
        hotel.addRoom(new DeluxeRoom("102", 300));
        hotel.addRoom(new SuiteRoom("103", 500));
        hotel.addRoom(new StandardRoom("104", 200));

        System.out.println("--- Rooms Added ---");
        hotel.displayAllRooms();
        System.out.println();

        // Create customers
        Customer customer1 = new Customer("John Smith",
                "john@email.com",
                "555-0101");
        Customer customer2 = new Customer("Jane Doe",
                "jane@email.com",
                "555-0102");
        Customer customer3 = new Customer("Bob Wilson",
                "bob@email.com",
                "555-0103");

        // Book rooms with services
        System.out.println("--- Making Bookings ---");
        hotel.bookRoom("101", customer1, new SpaService());
        hotel.bookRoom("102", customer2, new DiningService(),
                new GymService());
        hotel.bookRoom("103", customer3, new SpaService(),
                new DiningService(), new GymService());
        System.out.println();

        // Display booking details
        System.out.println("--- Booking Details ---");
        hotel.displayBookingDetails("101");
        System.out.println();
        hotel.displayBookingDetails("102");
        System.out.println();
        hotel.displayBookingDetails("103");
        System.out.println();

        // Display all rooms status
        System.out.println("--- Current Room Status ---");
        hotel.displayAllRooms();
        System.out.println();

        // Test validation: Try to book already booked room
        System.out.println("--- Testing Validation ---");
        Customer customer4 = new Customer("Alice Brown",
                "alice@email.com",
                "555-0104");
        hotel.bookRoom("101", customer4); // Should fail

        // Display available rooms
        System.out.println();
        System.out.println("--- Available Rooms ---");
        for (Room room : hotel.getAvailableRooms()) {
            System.out.println(room.getDescription() +
                    " - Room " + room.getRoomNumber() +
                    " ($" + room.getBaseRate() + ")");
        }
    }
}