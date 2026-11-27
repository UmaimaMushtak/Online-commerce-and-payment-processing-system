package core;

import java.util.List;
import java.util.ArrayList;
import java.util.UUID;

public class Order {
    private String orderId;
    private List<CartItem> items;
    private Customer customer;
    private double shippingDistanceKm;

    public Order(Customer customer, List<CartItem> items,
                 double shippingDistanceKm) {
        this.orderId = UUID.randomUUID().toString();
        this.customer = customer;
        this.items = new ArrayList<>(items);
        this.shippingDistanceKm = shippingDistanceKm;
    }

    public double getSubtotal() {
        double total = 0;

        for (CartItem item : items) {
            total += item.getSubtotal();
        }

        return total;
    }

    public double getTotalWeight() {
        double weight = 0;

        for (CartItem item : items) {
            weight += item.getTotalWeight();
        }

        return weight;
    }

    public String getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(items);
    }

    public double getShippingDistance() {
        return shippingDistanceKm;
    }
}
