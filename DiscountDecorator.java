public class DiscountDecorator extends PaymentDecorator {
    private double discountPercent;

    public DiscountDecorator(Payment payment, double discountPercent) {
        super(payment);
        this.discountPercent = discountPercent;
    }

    @Override
    public void pay(double amount) {
        double discounted = amount * (1 - discountPercent / 100);
        System.out.println("[DiscountDecorator] Applying " + discountPercent + "% discount. New amount: $" + discounted);
        super.pay(discounted);
    }
}