import java.util.Scanner;

/**
 * Calculates the side of a square from its perimeter.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class SquareSide {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the perimeter of the square: ");
        double perimeter = input.nextDouble();
        final int NUMBER_OF_SIDES = 4;
        double side = perimeter / NUMBER_OF_SIDES;
        System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter);
        input.close();
    }
}
