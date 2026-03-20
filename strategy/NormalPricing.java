package strategy;

public class NormalPricing implements PricingStrategy {

    public double calculateFare(double distance) {
        return distance * 10;
    }
}