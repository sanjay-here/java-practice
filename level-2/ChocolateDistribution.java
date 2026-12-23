import java.util.Scanner;

/**
 * Distributes chocolates equally among children.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class ChocolateDistribution {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of chocolates and children (children must be positive): ");
        int numberOfChocolates = input.nextInt();
        int numberOfChildren = input.nextInt();
        int chocolatesPerChild = numberOfChocolates / numberOfChildren;
        int remainingChocolates = numberOfChocolates % numberOfChildren;
        System.out.println("The number of chocolates each child gets is " + chocolatesPerChild + " and the number of remaining chocolates are " + remainingChocolates);
        input.close();
    }
}
