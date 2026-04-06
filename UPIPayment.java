public class UPIPayment extends OnlinePayment {

    @Override
    public void makePayment(double amount) {
        System.out.println("Paid ₹" + amount + " using UPI");
    }

    @Override
    public void paymentGateway() {
        System.out.println("UPI Gateway Connected");
    }
}