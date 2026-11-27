package adapter;

public class StripeAdapter
        implements PaymentProcessor {

    private StripeGateway stripeGateway;

    public StripeAdapter(StripeGateway gateway) {
        this.stripeGateway = gateway;
    }

    @Override
    public boolean processPayment(double amount) {
        return stripeGateway.createCharge(amount);
    }

    @Override
    public boolean refundPayment(String transactionId) {
        return stripeGateway.initiateRefund(transactionId);
    }
}
