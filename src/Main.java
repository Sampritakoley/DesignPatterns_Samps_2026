//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Ride ride = new Ride(
                10,
                new NormalFare(),
                new UPIPayment()
        );

        System.out.println("Fare: ₹" + ride.calculateFare());
        ride.processPayment();

        System.out.println("-------------------");

        ride.setFareStrategy(new SurgeFare());

        System.out.println("Surge Fare: ₹" + ride.calculateFare());
        ride.processPayment();

        System.out.println("-------------------");

        ride.setPaymentStrategy(new CreditCardPayment());
        ride.processPayment();

        System.out.println("-------------------");

        Ride premiumRide = new Ride(
                10,
                new PremiumFare(),
                new WalletPayment()
        );

        System.out.println("Premium Fare: ₹" + premiumRide.calculateFare());
        premiumRide.processPayment();
    }
}