package adapter;

public class RazorpayAdapter
        implements PaymentProcessor {

    private RazorpayGateway razorpayGateway;

    public RazorpayAdapter(RazorpayGateway gateway) {
        this.razorpayGateway = gateway;
    }

    @Override
    public boolean processPayment(double amount) {
        return razorpayGateway.createOrder(amount);
    }

    @Override
    public boolean refundPayment(String transactionId) {
        return razorpayGateway.createRefund(transactionId);
    }
}
