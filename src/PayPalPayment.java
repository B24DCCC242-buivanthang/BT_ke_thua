public class PayPalPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán " + amount + " qua PayPal.");
    }

    @Override
    public String getName() {
        return "PayPal";
    }
}
