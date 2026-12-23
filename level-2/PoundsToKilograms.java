import java.util.Scanner;

/**
 * Converts weight in pounds to kilograms.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class PoundsToKilograms {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter weight in pounds: ");
        double weight = input.nextDouble();
        final double POUNDS_PER_KG = 2.2;
        double weightInKg = weight / POUNDS_PER_KG;
        System.out.printf("The weight of the person in pound is %.2f and in kg is %.2f%n", weight, weightInKg);
        input.close();
    }
}
