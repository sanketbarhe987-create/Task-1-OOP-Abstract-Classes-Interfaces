public class CreditCardPayment extends OnlinePayment implements Refundable {

    @Override
    public void makePayment(double amount) {
        System.out.println("Paid ₹" + amount + " using Credit Card");
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refunded ₹" + amount + " to Credit Card");
    }

    @Override
    public void paymentGateway() {
        System.out.println("Credit Card Gateway Connected");
    }
}