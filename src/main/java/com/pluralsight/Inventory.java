package com.pluralsight;

import java.lang.reflect.Array;
import java.util.Scanner;

import com.pluralsight.Vehicle;

public class Inventory 
{
    Vehicle[] inventory;
    int vehicleCount = 0;

    public Inventory(Vehicle[] inventory, int capacity) {
        this.inventory = new Vehicle[capacity];
        for (int i = 0; i < inventory.length; i++) {
            this.inventory[i] = inventory[i];
        }
        this.vehicleCount = inventory.length;
    }

    public void listAllVehicles() {
        for (int i = 0; i < vehicleCount; i++) {
            System.out.println(inventory[i].toString());
        }
    }

    public void findVehiclesByMakeModel() {
        System.out.print("Enter the make model of the vehicle you want to find: ");
        String makeModel = Console.scanner.nextLine();
        for (int i = 0; i < vehicleCount; i++) {
            Vehicle vehicle = inventory[i];
            if (vehicle.getMakeModel().toLowerCase().contains(makeModel.toLowerCase())) {
                System.out.println(vehicle.toString());
            }
        }
    }

    public void findVehiclesByPrice() {
        System.out.println("Enter the price range of the vehicle you want to find: ");
        System.out.print("Min Price: ");
        float minPrice = Console.scanner.nextFloat();
        System.out.print("Max Price: ");
        float maxPrice = Console.scanner.nextFloat();
        for (int i = 0; i < vehicleCount; i++) {
            Vehicle vehicle = inventory[i];
            if (vehicle.getPrice() >= minPrice && vehicle.getPrice() <= maxPrice) {
                System.out.println(vehicle.toString());
            }
        }
    }

    public void findVehiclesByColor() {
        System.out.print("Enter the color of the vehicle you want to find: ");
        String color = Console.scanner.nextLine();
        for (int i = 0; i < vehicleCount; i++) {
            Vehicle vehicle = inventory[i];
            if (vehicle.getColor().equalsIgnoreCase(color)) {
                System.out.println(vehicle.toString());
            }
        }
    }

    public void addAVehicle() {
        if (vehicleCount >= inventory.length) {
            System.out.println("Sorry, the inventory is full. Cannot add more vehicles.");
            return;
        }
        System.out.print("Enter the vehicle ID: ");
        long vehicleId = Console.scanner.nextLong();
        Console.scanner.nextLine();
        System.out.print("Enter the make model: ");
        String makeModel = Console.scanner.nextLine();
        System.out.print("Enter the color: ");
        String color = Console.scanner.nextLine();
        System.out.print("Enter the odometer reading: ");
        int odometerReading = Console.scanner.nextInt();
        System.out.print("Enter the price: ");
        float price = Console.scanner.nextFloat();
        Vehicle newVehicle = new Vehicle(vehicleId, makeModel, color, odometerReading, price);
        inventory[vehicleCount] = newVehicle;
        vehicleCount++;
    }
}
