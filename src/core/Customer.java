package core;

public class Customer {
    private String customerId;
    private String name;
    private String email;
    private String phone;
    private Cart cart;

    public Customer(String customerId, String name,
                    String email, String phone) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.cart = new Cart("CART-" + customerId);
    }

    public void addToCart(Product product, int quantity) {
        cart.addItem(product, quantity);
    }

    public Cart viewCart() {
        return cart;
    }

    public Order placeOrder(double distanceKm) {
        Order order = new Order(
                this, cart.getItems(), distanceKm
        );

        cart.clearCart();

        return order;
    }
}
