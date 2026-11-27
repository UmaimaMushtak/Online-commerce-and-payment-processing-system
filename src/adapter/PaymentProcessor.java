package adapter;

public interface PaymentProcessor {

    boolean processPayment(double amount);

    boolean refundPayment(String transactionId);
}