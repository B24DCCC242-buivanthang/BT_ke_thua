public class Order {
    private String customer;
    private double amount;
    private PaymentMethod payment;

    public Order(String customer, double amount, PaymentMethod payment) {
        this.customer = customer;
        this.amount = amount;
        this.payment = payment;
    }

    public void checkout() {
        System.out.println("Khách hàng: " + customer);
        payment.pay(amount);
        System.out.println();
    }
}
