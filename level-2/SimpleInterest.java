import java.util.Scanner;

/**
 * Calculates simple interest using principal, rate and time.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter principal, rate and time: ");
        double principal = input.nextDouble();
        double rate = input.nextDouble();
        double time = input.nextDouble();
        double simpleInterest = principal * rate * time / 100;
        System.out.println("The Simple Interest is " + simpleInterest + " for Principal " + principal + ", Rate of Interest " + rate + " and Time " + time);
        input.close();
    }
}
