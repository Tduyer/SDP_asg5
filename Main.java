public class Main {
    public static void main(String[] args) {

        Payment ccPayment = new CreditCardPayment();
        ccPayment = new DiscountDecorator(ccPayment, 10);  // 10% discount
        ccPayment = new FraudDetectionDecorator(ccPayment);


        Payment paypalPayment = new PayPalPayment();
        paypalPayment = new CashbackDecorator(paypalPayment, 5); // 5% cashback

        CheckoutFacade checkout = new CheckoutFacade("Alice Johnson");

        checkout.processOrder(ccPayment, 200.0);   // Credit Card path
        checkout.processOrder(paypalPayment, 150.0); // PayPal path
    }
}
