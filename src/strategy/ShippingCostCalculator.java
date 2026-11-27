package strategy;

public class ShippingCostCalculator {

    private ShippingCostStrategy shippingStrategy;

    public void setShippingStrategy(
            ShippingCostStrategy strategy) {
        this.shippingStrategy = strategy;
    }

    public double calculateShippingCost(
            double weightKg, double distanceKm) {

        return shippingStrategy.calculateShippingCost(
                weightKg, distanceKm
        );
    }
}
