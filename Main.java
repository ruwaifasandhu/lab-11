public class Main {

    public static void main(String[] args) {

        FareCalculator fare = new FareCalculator();

        double baseFare = fare.calculateBaseFare("BUS", 120);
        double tax = fare.calculateTax(baseFare, 120);
        double total = baseFare + tax;
        fare.applyDiscounts("Sara", total);

        PaymentProcessor pay = new PaymentProcessor();

        boolean payed = pay.processPayment("CASH");

        BookingRepository repository = new BookingRepository();

        repository.sendSmsNotification("Saira");
        repository.saveBookingRecord("Saira","BUS",120,total);
    }
}