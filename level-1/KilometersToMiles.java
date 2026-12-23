import java.util.Scanner;

/**
 * Converts a user-entered distance to miles.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class KilometersToMiles {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter distance in kilometers: ");
        double km = input.nextDouble();
        final double KM_PER_MILE = 1.6;
        double miles = km / KM_PER_MILE;
        System.out.println("The total miles is " + miles + " mile for the given " + km + " km");
        input.close();
    }
}
