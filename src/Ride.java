public class Ride {
    FareStrategy fareStrategy;
    PaymentStrategy paymentStrategy;
    int distance;
    public Ride(int distance,FareStrategy fareStrategy,PaymentStrategy paymentStrategy){
        this.fareStrategy=fareStrategy;
        this.paymentStrategy=paymentStrategy;
        this.distance=distance;
    }
    public double calculateFare() {
        return fareStrategy.calculateFare(distance);
    }

    public void processPayment() {
        double fare = calculateFare();
        paymentStrategy.pay(fare);
    }

    public void setFareStrategy(FareStrategy fareStrategy){
        this.fareStrategy=fareStrategy;
    }
    public void setPaymentStrategy(PaymentStrategy paymentStrategy){
        this.paymentStrategy=paymentStrategy;
    }

}
