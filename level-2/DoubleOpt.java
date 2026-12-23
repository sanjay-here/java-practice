import java.util.Scanner;

/**
 * Demonstrates operator precedence with double values.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class DoubleOpt {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a, b and c (b must be nonzero): ");
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();
        double firstResult = a + b * c;
        double secondResult = a * b + c;
        double thirdResult = c + a / b;
        double fourthResult = a % b + c;
        System.out.println("The results of operations are " + firstResult + ", " + secondResult + ", " + thirdResult + ", and " + fourthResult);
        input.close();
    }
}
