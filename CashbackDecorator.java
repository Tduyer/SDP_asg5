public class CashbackDecorator extends PaymentDecorator {
    private double cashbackPercent;

    public CashbackDecorator(Payment payment, double cashbackPercent) {
        super(payment);
        this.cashbackPercent = cashbackPercent;
    }

    @Override
    public void pay(double amount) {
        double cashback = amount * cashbackPercent / 100;
        System.out.println("[CashbackDecorator] Cashback of $" + cashback + " will be credited to your account.");
        super.pay(amount);
    }
}