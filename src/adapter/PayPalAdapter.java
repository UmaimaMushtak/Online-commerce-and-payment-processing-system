package adapter;

public class PayPalAdapter
        implements PaymentProcessor {

    private PayPalGateway paypalGateway;

    public PayPalAdapter(PayPalGateway gateway) {
        this.paypalGateway = gateway;
    }

    @Override
    public boolean processPayment(double amount) {
        return paypalGateway.createPayment(amount);
    }

    @Override
    public boolean refundPayment(String transactionId) {
        return paypalGateway.issueRefund(transactionId);
    }
}
