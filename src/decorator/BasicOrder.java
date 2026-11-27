package decorator;

import core.Order;

public class BasicOrder implements OrderComponent {

    private Order order;

    public BasicOrder(Order order) {
        this.order = order;
    }

    @Override
    public String getDescription() {
        return "Basic Order: " + order.getOrderId();
    }

    @Override
    public double getCost() {
        return order.getSubtotal();
    }
}
