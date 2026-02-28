public class PremiumFare implements  FareStrategy{
    @Override
    public double calculateFare(double distance) {
        return 25*distance;
    }
}
