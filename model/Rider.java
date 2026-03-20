package model;

import strategy.PricingStrategy;

public class Rider extends User {

    public Rider(String id, String name, String location) {
        super(id, name, location);
    }

    public Ride requestRide(String destination, PricingStrategy strategy) {
        return new Ride(this, destination, strategy);
    }
}