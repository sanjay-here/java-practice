import java.util.Scanner;

/**
 * Calculates integer quotient and remainder.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class QuotientAndRemainder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter two integers (second must be nonzero): ");
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int quotient = number1 / number2;
        int remainder = number1 % number2;
        System.out.println("The Quotient is " + quotient + " and Remainder is " + remainder + " of two numbers " + number1 + " and " + number2);
        input.close();
    }
}
