import java.util.Scanner;

/**
 * Converts Celsius to Fahrenheit.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();
        double fahrenheitResult = celsius * 9 / 5 + 32;
        System.out.println("The " + celsius + " celsius is " + fahrenheitResult + " fahrenheit");
        input.close();
    }
}
