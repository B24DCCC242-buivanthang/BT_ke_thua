public class CreditCardPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán " + amount + " bằng thẻ tín dụng.");
    }

    @Override
    public String getName() {
        return "Thẻ tín dụng";
    }
}
