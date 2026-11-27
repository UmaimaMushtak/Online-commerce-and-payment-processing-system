package decorator;

public class ShippingInsuranceDecorator
        extends OrderDecorator {

    private double insuranceFee;

    public ShippingInsuranceDecorator(
            OrderComponent order, double insuranceFee) {
        super(order);
        this.insuranceFee = insuranceFee;
    }

    @Override
    public String getDescription() {
        return wrappedOrder.getDescription()
                + " + Shipping Insurance";
    }

    @Override
    public double getCost() {
        return wrappedOrder.getCost() + insuranceFee;
    }
}
