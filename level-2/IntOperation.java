import java.util.Scanner;

/**
 * Demonstrates operator precedence with int values.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class IntOperation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a, b and c (b must be nonzero): ");
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();
        int firstResult = a + b * c;
        int secondResult = a * b + c;
        int thirdResult = c + a / b;
        int fourthResult = a % b + c;
        System.out.println("The results of operations are " + firstResult + ", " + secondResult + ", " + thirdResult + ", and " + fourthResult);
        input.close();
    }
}
