package core;

public class Product {
    private String productId;
    private String name;
    private String description;
    private double price;
    private double weightKg;

    public Product(String productId, String name,
                   String description, double price,
                   double weightKg) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.weightKg = weightKg;
    }

    public String getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public double getWeight() {
        return weightKg;
    }
}