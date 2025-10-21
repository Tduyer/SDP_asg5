public class FraudDetectionDecorator extends PaymentDecorator {
    public FraudDetectionDecorator(Payment payment) {
        super(payment);
    }

    @Override
    public void pay(double amount) {
        System.out.println("[FraudDetectionDecorator] Running fraud detection...");
        super.pay(amount);
        System.out.println("[FraudDetectionDecorator] Transaction verified and logged.");
    }
}

