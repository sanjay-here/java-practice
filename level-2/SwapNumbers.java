import java.util.Scanner;

/**
 * Swaps two numbers using a temporary variable.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class SwapNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int temporary = number1;
        number1 = number2;
        number2 = temporary;
        System.out.println("The swapped numbers are " + number1 + " and " + number2);
        input.close();
    }
}
