package com.hotel.models;

public class Customer {
    private String name;
    private String email;
    private String phoneNumber;

    public Customer(String name, String email, String phoneNumber) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;

        if (name == null || name.isEmpty()) {
            System.out.println("Invalid name: cannot be empty");
            return;
        }

        if (email == null || !email.contains("@")) {
            System.out.println("Invalid email: must contain @");
            return;
        }

        if (phoneNumber == null || phoneNumber.isEmpty()) {
            System.out.println("Invalid phone number: cannot be empty");
            return;
        }
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String toString() {
        return String.format("%s (%s, %s)", name, email, phoneNumber);
    }
}
