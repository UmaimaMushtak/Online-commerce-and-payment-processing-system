package adapter;

public class PaymentService {

    private PaymentProcessor paymentProcessor;

    public PaymentService(PaymentProcessor processor) {
        this.paymentProcessor = processor;
    }

    public boolean checkout(double amount) {
        return paymentProcessor.processPayment(amount);
    }

    public boolean refund(String transactionId) {
        return paymentProcessor.refundPayment(transactionId);
    }

    public void setPaymentProcessor(
            PaymentProcessor processor) {
        this.paymentProcessor = processor;
    }
}
