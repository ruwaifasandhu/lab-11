public class BookingRepository {

    public void sendSmsNotification(String passengerName) {
        System.out.println("Sending SMS Notification...");
        System.out.println("Passenger " + passengerName + ", your booking has been confirmed.");
    }

    public void saveBookingRecord(String passengerName, String vehicleType, int distance, double finalFare) {
        System.out.println("Saving Booking Record...");
        System.out.println("Passenger: " + passengerName);
        System.out.println("Vehicle: " + vehicleType);
        System.out.println("Distance: " + distance);
        System.out.println("Amount Paid: " + finalFare);
    }
}
