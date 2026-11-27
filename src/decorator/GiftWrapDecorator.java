package decorator;

public class GiftWrapDecorator extends OrderDecorator {

    private double wrapFee;

    public GiftWrapDecorator(
            OrderComponent order, double wrapFee) {
        super(order);
        this.wrapFee = wrapFee;
    }

    @Override
    public String getDescription() {
        return wrappedOrder.getDescription()
                + " + Gift Wrapping";
    }

    @Override
    public double getCost() {
        return wrappedOrder.getCost() + wrapFee;
    }
}
