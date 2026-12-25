import java.util.Scanner;
class NaturalNumberSum {
    public static void main(String[] args) {
        // Getting a number from the user
        Scanner input = new Scanner(System.in);
        // Declaring variables
        int number = input.nextInt();
        int nextNumber = 1;
        int divisor = 2;
        // Checking whether the entered number is natural
        if (number > 0) {
            // Finding the sum using the formula
            int sum = number * (number + nextNumber) / divisor;
            // Displaying the sum
            System.out.println("The sum of " + number + " natural numbers is " + sum);
        } else {
            // Displaying a message for an invalid number
            System.out.println("The number " + number + " is not a natural number");
        }
        // Closing the input stream
        input.close();
    }
}