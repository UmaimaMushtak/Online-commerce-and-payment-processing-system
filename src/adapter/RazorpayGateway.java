package adapter;

public class RazorpayGateway {

    public boolean createOrder(double amount) {
        System.out.println(
                "Razorpay: Creating order for ₹" + amount
        );
        return amount > 0;
    }

    public boolean createRefund(String transactionId) {
        System.out.println(
                "Razorpay: Refund for " + transactionId
        );
        return transactionId != null
                && !transactionId.isBlank();
    }
}
