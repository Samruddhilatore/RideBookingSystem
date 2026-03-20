package strategy;

public class SurgePricing implements PricingStrategy {

    public double calculateFare(double distance) {
        return distance * 20;
    }
}