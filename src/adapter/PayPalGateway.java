package adapter;

public class PayPalGateway {

    public boolean createPayment(double amount) {
        System.out.println(
                "PayPal: Creating payment for ₹" + amount
        );
        return amount > 0;
    }

    public boolean issueRefund(String transactionId) {
        System.out.println(
                "PayPal: Refund for " + transactionId
        );
        return transactionId != null
                && !transactionId.isBlank();
    }
}
