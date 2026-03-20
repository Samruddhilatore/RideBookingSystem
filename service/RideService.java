package service;

import java.util.*;
import model.*;
import strategy.PricingStrategy;

public class RideService {
    private List<Driver> drivers = new ArrayList<>();

    public void addDriver(Driver driver) {
        drivers.add(driver);
    }

    public Driver findAvailableDriver() {
        for (Driver d : drivers) {
            if (d.isAvailable()) {
                return d;
            }
        }
        return null;
    }

    public void bookRide(Rider rider, String destination, PricingStrategy strategy) {
        Ride ride = rider.requestRide(destination, strategy);
        Driver driver = findAvailableDriver();

        if (driver != null) {
            ride.assignDriver(driver);
            ride.calculateFare();
            ride.displayRideDetails();
        } else {
            System.out.println("No drivers available");
        }
    }
}