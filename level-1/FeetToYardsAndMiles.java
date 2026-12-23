import java.util.Scanner;

/**
 * Converts a distance in feet to yards and miles.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class FeetToYardsAndMiles {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();
        final int FEET_PER_YARD = 3;
        final int YARDS_PER_MILE = 1760;
        double distanceInYards = distanceInFeet / FEET_PER_YARD;
        double distanceInMiles = distanceInYards / YARDS_PER_MILE;
        System.out.println("The distance in yards is " + distanceInYards + " while the distance in miles is " + distanceInMiles);
        input.close();
    }
}
