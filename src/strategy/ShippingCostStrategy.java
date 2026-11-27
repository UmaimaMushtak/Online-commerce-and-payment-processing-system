package strategy;

public interface ShippingCostStrategy {

    double calculateShippingCost(
            double weightKg, double distanceKm
    );
}
