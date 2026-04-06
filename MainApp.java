public class MainApp {
    public static void main(String[] args) {

        CreditCardPayment cc = new CreditCardPayment();
        cc.showPaymentMode();
        cc.paymentGateway();
        cc.makePayment(5000);
        cc.refund(2000);

        System.out.println("----------------");

        UPIPayment upi = new UPIPayment();
        upi.showPaymentMode();
        upi.paymentGateway();
        upi.makePayment(1500);
    }
}