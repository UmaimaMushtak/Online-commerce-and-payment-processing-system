import core.*;
import decorator.*;
import strategy.*;
import adapter.*;

public class Main {

    public static void main(String[] args) {

        // STEP 1: Create Customer
        Customer customer = new Customer(
                "U101",
                "Ayesha",
                "ayesha@gmail.com",
                "9876543210"
        );

        // STEP 2: Create Products
        Product laptop = new Product(
                "P101", "Laptop",
                "Student Laptop", 55000, 2.0
        );

        Product mouse = new Product(
                "P102", "Mouse",
                "Wireless Mouse", 1200, 0.2
        );

        // STEP 3: Add products to Cart
        customer.addToCart(laptop, 1);
        customer.addToCart(mouse, 2);

        System.out.println("Cart Total: ₹"
                + customer.viewCart().getTotal());

        // STEP 4: Place Order
        Order order = customer.placeOrder(25);

        System.out.println("\nOrder ID: "
                + order.getOrderId());

        System.out.println("Subtotal: ₹"
                + order.getSubtotal());

        // STEP 5: Decorator Pattern
        OrderComponent decoratedOrder =
                new BasicOrder(order);

        decoratedOrder =
                new GiftWrapDecorator(decoratedOrder, 100);

        decoratedOrder =
                new PremiumPackagingDecorator(
                        decoratedOrder, 150
                );

        decoratedOrder =
                new ShippingInsuranceDecorator(
                        decoratedOrder, 200
                );

        System.out.println("\nOptional Services:");

        System.out.println(
                decoratedOrder.getDescription()
        );

        System.out.println("Order Cost: ₹"
                + decoratedOrder.getCost());

        // STEP 6: Strategy Pattern
        ShippingCostCalculator calculator =
                new ShippingCostCalculator();

        // Select shipping strategy
        calculator.setShippingStrategy(
                new WeightBasedShippingStrategy()
        );

        // Other available strategies:
        // new DistanceBasedShippingStrategy()
        // new ExpressShippingStrategy()

        double shippingCost =
                calculator.calculateShippingCost(
                        order.getTotalWeight(),
                        order.getShippingDistance()
                );

        System.out.println("\nShipping Cost: ₹"
                + shippingCost);

        // STEP 7: Calculate Final Amount
        double finalAmount =
                decoratedOrder.getCost() + shippingCost;

        System.out.println("Final Amount: ₹"
                + finalAmount);

        // STEP 8: Adapter Pattern
        PaymentService paymentService =
                new PaymentService(
                        new RazorpayAdapter(
                                new RazorpayGateway()
                        )
                );

        // To switch to PayPal:
        // paymentService.setPaymentProcessor(
        //     new PayPalAdapter(new PayPalGateway())
        // );

        // To switch to Stripe:
        // paymentService.setPaymentProcessor(
        //     new StripeAdapter(new StripeGateway())
        // );

        // STEP 9: Process Payment
        boolean paymentStatus =
                paymentService.checkout(finalAmount);

        if (paymentStatus) {
            System.out.println(
                    "\nPayment Successful!"
            );

            System.out.println(
                    "Order Confirmed!"
            );
        } else {
            System.out.println(
                    "\nPayment Failed!"
            );
        }
    }
}