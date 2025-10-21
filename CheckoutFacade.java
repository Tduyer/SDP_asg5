public class CheckoutFacade {
    private String customerName;

    public CheckoutFacade(String customerName) {
        this.customerName = customerName;
    }

    public void processOrder(Payment payment, double totalAmount) {
        System.out.println("==================================================");
        System.out.println("Processing order for: " + customerName);
        System.out.println("Total amount: $" + totalAmount);
        payment.pay(totalAmount);
        System.out.println("Sending receipt to " + customerName + "...");
        System.out.println("Order completed successfully!");
        System.out.println();
    }
}
