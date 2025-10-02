public class Main {
    public static void main(String[] args) {
        Order o1 = new Order("An", 200000, new CreditCardPayment());
        Order o2 = new Order("Bình", 150000, new PayPalPayment());
        Order o3 = new Order("Chi", 100000, new CashPayment());
        Order o4 = new Order("Dũng", 300000, new MoMoPayment());

        o1.checkout();
        o2.checkout();
        o3.checkout();
        o4.checkout();
    }
}
