import java.util.Scanner;

/**
 * Calculates total income including a bonus.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class TotalIncome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter salary and bonus: ");
        double salary = input.nextDouble();
        double bonus = input.nextDouble();
        double income = salary + bonus;
        System.out.println("The salary is INR " + salary + " and bonus is INR " + bonus + ". Hence Total Income is INR " + income);
        input.close();
    }
}
