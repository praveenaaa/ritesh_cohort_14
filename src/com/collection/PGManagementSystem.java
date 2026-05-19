package com.collection;

import java.util.ArrayList;
import java.util.Scanner;

class Tenant {
    int id;
    String name;
    String roomType;     // single / sharing
    String food;         // yes / no
    String ac;           // yes / no
    String travel;       // yes / no
    int rent;

    public Tenant(int id, String name, String roomType, String food, String ac, String travel, int rent) {
        this.id = id;
        this.name = name;
        this.roomType = roomType;
        this.food = food;
        this.ac = ac;
        this.travel = travel;
        this.rent = rent;
    }

    @Override
    public String toString() {
        return "Tenant ID: " + id +
                ", Name: " + name +
                ", Room Type: " + roomType +
                ", Food: " + food +
                ", AC: " + ac +
                ", Travel: " + travel +
                ", Rent: ₹" + rent;
    }
}

public class PGManagementSystem {

    static ArrayList<Tenant> tenantList = new ArrayList<>();
    static int tenantID = 1;

    // Rent Calculation
    static int calculateRent(String roomType, String food, String ac, String travel) {
        int rent = 5000; // Base Rent

        if (roomType.equalsIgnoreCase("single"))
            rent += 4000;
        else if (roomType.equalsIgnoreCase("sharing"))
            rent += 2000;

        if (food.equalsIgnoreCase("yes"))
            rent += 2500;

        if (ac.equalsIgnoreCase("yes"))
            rent += 1500;

        if (travel.equalsIgnoreCase("yes"))
            rent += 1000;

        return rent;
    }

    // Add Tenant
    static void addTenant(Scanner sc) {
        System.out.print("Enter Tenant Name: ");
        String name = sc.next();

        System.out.print("Room Type (single/sharing): ");
        String roomType = sc.next();

        System.out.print("With Food? (yes/no): ");
        String food = sc.next();

        System.out.print("AC Room? (yes/no): ");
        String ac = sc.next();

        System.out.print("Travel Facility? (yes/no): ");
        String travel = sc.next();

        int rent = calculateRent(roomType, food, ac, travel);

        Tenant t = new Tenant(tenantID++, name, roomType, food, ac, travel, rent);
        tenantList.add(t);

        System.out.println("Tenant Added Successfully! Monthly Rent = INR   " + rent);
    }

   
    static void viewTenants() {
        if (tenantList.isEmpty()) {
            System.out.println("No tenants available!");
            return;
        }

        for (Tenant t : tenantList) {
            System.out.println("-------------------------------------");
            System.out.println(t);
        }
    }

    
    static void deleteTenant(Scanner sc) {
        System.out.print("Enter Tenant ID to delete: ");
        int id = sc.nextInt();

        boolean found = false;
        for (Tenant t : tenantList) {
            if (t.id == id) {
                tenantList.remove(t);
                System.out.println("Tenant removed successfully!");
                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("Tenant ID not found!");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== PG MANAGEMENT SYSTEM (CHENNAI) =====");
            System.out.println("1. Add Tenant");
            System.out.println("2. View Tenants");
            System.out.println("3. Delete Tenant");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addTenant(sc);
                case 2 -> viewTenants();
                case 3 -> deleteTenant(sc);
                case 4 -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid Option!");
            }
        }
    }
}
