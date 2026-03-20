package main;

import java.util.Scanner;
import service.RideService;
import model.*;
import strategy.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        RideService service = new RideService();

        // Add Drivers
        Driver d1 = new Driver("D1", "Rahul", "Pune");
        Driver d2 = new Driver("D2", "Amit", "Mumbai");

        service.addDriver(d1);
        service.addDriver(d2);

        // Take Rider Input
        System.out.print("Enter Rider Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Location: ");
        String location = sc.nextLine();

        Rider rider = new Rider("R1", name, location);

        // Destination
        System.out.print("Enter Destination: ");
        String destination = sc.nextLine();

        // Pricing Choice
        System.out.println("Select Ride Type:");
        System.out.println("1. Normal");
        System.out.println("2. Surge");
        int choice = sc.nextInt();

        PricingStrategy strategy;

        if (choice == 1) {
            strategy = new NormalPricing();
        } else {
            strategy = new SurgePricing();
        }

        // Book Ride
        service.bookRide(rider, destination, strategy);

        sc.close();
    }
}