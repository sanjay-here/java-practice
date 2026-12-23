/**
 * Converts a fixed distance from kilometers to miles.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class DistanceConversion {
    public static void main(String[] args) {
        double kilometers = 10.8;
        final double KM_PER_MILE = 1.6;
        double miles = kilometers / KM_PER_MILE;
        System.out.println("The distance " + kilometers + " km in miles is " + miles);
    }
}
