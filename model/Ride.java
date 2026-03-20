package model;

import strategy.PricingStrategy;

public class Ride {
    private Rider rider;
    private Driver driver;
    private String destination;
    private double distance;
    private double fare;
    private PricingStrategy pricingStrategy;

    public Ride(Rider rider, String destination, PricingStrategy strategy) {
        this.rider = rider;
        this.destination = destination;
        this.pricingStrategy = strategy;
        this.distance = Math.round((Math.random() * 1000) * 100.0) / 100.0;
    }

    public void assignDriver(Driver driver) {
        this.driver = driver;
        driver.setAvailability(false);
    }

    public void calculateFare() {
        this.fare = pricingStrategy.calculateFare(distance);
    }

    public void displayRideDetails() {
        System.out.println("Rider: " + rider.getName());
        System.out.println("Driver: " + driver.getName());
        System.out.println("Destination: " + destination);
        System.out.println("Distance: " + distance);
        System.out.println("Fare: " + fare);
    }
}