
public class PaymentProcessor {

    public boolean processPayment(String paymentMethod) {
        if (paymentMethod.equalsIgnoreCase("CARD")) {
            processCardPayment();
            return true;
        } else if (paymentMethod.equalsIgnoreCase("CASH")) {
            processCashPayment();
            return true;
        } else if (paymentMethod.equalsIgnoreCase("ONLINE")) {
            processOnlinePayment();
            return true;
        } else {
            System.out.println("Invalid Payment Method");
            return false;
        }
    }

    private void processCardPayment() {
        System.out.println("Processing Card Payment...");
        System.out.println("Verifying Card...");
        System.out.println("Deducting Amount...");
        System.out.println("Payment Successful");
    }

    private void processCashPayment() {
        System.out.println("Receiving Cash...");
        System.out.println("Generating Receipt...");
        System.out.println("Payment Successful");
    }

    private void processOnlinePayment() {
        System.out.println("Connecting Gateway...");
        System.out.println("Verifying Transaction...");
        System.out.println("Payment Successful");
    }
}
