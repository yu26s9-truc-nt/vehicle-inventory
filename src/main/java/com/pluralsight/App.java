package com.pluralsight;

import java.util.Scanner;

import com.pluralsight.Inventory;
import com.pluralsight.Console;

public class App 
{
    public static void main(String[] args) {
        Inventory inventory = new Inventory(
          new Vehicle[]{
            new Vehicle(101121, "Ford Explorer", "Red", 45000, 13500),
            new Vehicle(101122, "Toyota Corolla", "Blue", 60000, 11000),
            new Vehicle(101123, "Chevrolet Malibu", "Black",50000,9700),
            new Vehicle(101124,"Honda Civic","White",70000,7500),
            new Vehicle(101125, "Subaru Outback", "Green", 55000, 14500),
            new Vehicle(101126, "Jeep Wrangler", "Yellow", 30000, 16000)
          }, 
          20
        );
        while (true) {
            System.out.println("What do you want to do?");
            System.out.println(" 1 - List all vehicles");
            System.out.println(" 2 - Search by make/model");
            System.out.println(" 3 - Search by price range");
            System.out.println(" 4 - Search by color");
            System.out.println(" 5 - Add a vehicle");
            System.out.println(" 6 - Quit");
            System.out.print("Enter your command: ");
            int command = Console.scanner.nextInt();
            Console.scanner.nextLine();
            switch(command) {
                case 1:
                    inventory.listAllVehicles();
                    break;
                case 2:
                    inventory.findVehiclesByMakeModel();
                    break;
                case 3:
                    inventory.findVehiclesByPrice();
                    break;
                case 4:
                    inventory.findVehiclesByColor();
                    break;
                case 5:
                    inventory.addAVehicle();
                    break;
                case 6:
                    break;
            }
            System.out.println("-----------------------------");
        }
    }
}
