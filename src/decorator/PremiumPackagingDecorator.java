package decorator;

public class PremiumPackagingDecorator
        extends OrderDecorator {

    private double packagingFee;

    public PremiumPackagingDecorator(
            OrderComponent order, double packagingFee) {
        super(order);
        this.packagingFee = packagingFee;
    }

    @Override
    public String getDescription() {
        return wrappedOrder.getDescription()
                + " + Premium Packaging";
    }

    @Override
    public double getCost() {
        return wrappedOrder.getCost() + packagingFee;
    }
}
