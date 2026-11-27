package decorator;

public abstract class OrderDecorator
        implements OrderComponent {

    protected OrderComponent wrappedOrder;

    public OrderDecorator(OrderComponent wrappedOrder) {
        this.wrappedOrder = wrappedOrder;
    }

    @Override
    public abstract String getDescription();

    @Override
    public abstract double getCost();
}
