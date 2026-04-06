public abstract class OnlinePayment implements Payment {

    public void showPaymentMode() {
        System.out.println("Online Payment Mode");
    }

    public abstract void paymentGateway();
}