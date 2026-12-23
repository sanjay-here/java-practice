import java.util.Scanner;

/**
 * Calculates the number of rounds needed to run 5 km.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class AthleteRounds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the three sides of the park in meters: ");
        double side1 = input.nextDouble();
        double side2 = input.nextDouble();
        double side3 = input.nextDouble();
        double perimeter = side1 + side2 + side3;
        final double TARGET_DISTANCE = 5000;
        double rounds = TARGET_DISTANCE / perimeter;
        long completeRounds = (long) Math.ceil(rounds);
        System.out.println("The total number of rounds the athlete will run is " + rounds + " to complete 5 km");
        System.out.println("Whole rounds needed to cover at least 5 km: " + completeRounds);
        input.close();
    }
}
