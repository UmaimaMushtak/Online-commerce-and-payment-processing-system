package adapter;

public class StripeGateway {

    public boolean createCharge(double amount) {
        System.out.println(
                "Stripe: Creating charge for ₹" + amount
        );
        return amount > 0;
    }

    public boolean initiateRefund(String transactionId) {
        System.out.println(
                "Stripe: Refund for " + transactionId
        );
        return transactionId != null
                && !transactionId.isBlank();
    }
}