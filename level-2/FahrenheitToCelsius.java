import java.util.Scanner;

/**
 * Converts Fahrenheit to Celsius.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class FahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = input.nextDouble();
        double celsiusResult = (fahrenheit - 32) * 5 / 9;
        System.out.println("The " + fahrenheit + " fahrenheit is " + celsiusResult + " celsius");
        input.close();
    }
}
