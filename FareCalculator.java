public class FareCalculator {
    private static final double BUS_RATE = 2.0;
    private static final double TAXI_RATE = 8.0;
    private static final double TRAIN_RATE = 4.0;

    private static final int LONG_DISTANCE_THRESHOLD = 100;
    private static final double HIGH_TAX_RATE = 0.10;
    private static final double LOW_TAX_RATE = 0.05;

    private static final String SPECIAL_PASSENGER = "Ali";
    private static final double SPECIAL_DISCOUNT_RATE = 0.15;

    public double calculateBaseFare(String vehicleType, int distance) {
        if (vehicleType.equalsIgnoreCase("BUS")) {
            return distance * BUS_RATE;
        } else if (vehicleType.equalsIgnoreCase("TAXI")) {
            return distance * TAXI_RATE;
        } else if (vehicleType.equalsIgnoreCase("TRAIN")) {
            return distance * TRAIN_RATE;
        } else {
            System.out.println("Invalid Vehicle Type");
            return -1;
        }
    }

    public double calculateTax(double baseFare, int distance) {
        if (distance > LONG_DISTANCE_THRESHOLD) {
            return baseFare * HIGH_TAX_RATE;
        } else {
            return baseFare * LOW_TAX_RATE;
        }
    }

    public double applyDiscounts(String passengerName, double totalAmount) {
        if (passengerName.equalsIgnoreCase(SPECIAL_PASSENGER)) {
            System.out.println("Special Discount Applied");
            return totalAmount - (totalAmount * SPECIAL_DISCOUNT_RATE);
        }
        return totalAmount;
    }
}
