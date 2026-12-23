import java.util.Scanner;

/**
 * Converts height in centimeters to feet and inches.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class HeightConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter height in centimeters: ");
        double height = input.nextDouble();
        final double CM_PER_INCH = 2.54;
        final int INCHES_PER_FOOT = 12;
        double totalInches = height / CM_PER_INCH;
        int feet = (int) (totalInches / INCHES_PER_FOOT);
        double inches = totalInches - feet * INCHES_PER_FOOT;
        System.out.printf("Your Height in cm is %.2f while in feet is %d and inches is %.2f%n", height, feet, inches);
        input.close();
    }
}
