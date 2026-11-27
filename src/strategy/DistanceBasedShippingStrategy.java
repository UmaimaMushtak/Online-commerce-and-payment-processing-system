package strategy;

public class DistanceBasedShippingStrategy
        implements ShippingCostStrategy {

    @Override
    public double calculateShippingCost(
            double weightKg, double distanceKm) {

        return 30 + (distanceKm * 2);
    }
}