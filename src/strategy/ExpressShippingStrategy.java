package strategy;

public class ExpressShippingStrategy
        implements ShippingCostStrategy {

    @Override
    public double calculateShippingCost(
            double weightKg, double distanceKm) {

        return 100 + (weightKg * 20)
                + (distanceKm * 3);
    }
}