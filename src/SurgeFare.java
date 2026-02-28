public class SurgeFare implements  FareStrategy{
    @Override
    public double calculateFare(double distance) {
        return 1.5*distance*10; //1.5 time that normal
    }
}
