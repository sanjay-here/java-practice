import java.util.Scanner;

/**
 * Calculates triangle area in square centimeters and inches.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter base and height in centimeters: ");
        double base = input.nextDouble();
        double height = input.nextDouble();
        final double CM_PER_INCH = 2.54;
        double areaInCm = 0.5 * base * height;
        double areaInInches = areaInCm / (CM_PER_INCH * CM_PER_INCH);
        System.out.printf("The Area of the triangle in sq in is %.2f and sq cm is %.2f%n", areaInInches, areaInCm);
        input.close();
    }
}
