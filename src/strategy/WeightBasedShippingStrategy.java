package strategy;

public class WeightBasedShippingStrategy
        implements ShippingCostStrategy {

    @Override
    public double calculateShippingCost(
            double weightKg, double distanceKm) {

        return 40 + (weightKg * 15);
    }
}