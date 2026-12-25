import java.util.Scanner;
class FactorialFor {
    public static void main(String[] args) {
        // Getting an integer from the user
        Scanner input = new Scanner(System.in);
        // Declaring variables
        int number = input.nextInt();
        long factorial = 1;
        // Checking whether the entered number is natural
        if (number > 0) {
            // Calculating factorial using a for loop
            for (int counter = 1; counter <= number; counter++) {
                factorial = factorial * counter;
            }
            // Displaying the factorial
            System.out.println("The factorial of " + number + " is " + factorial);
        } else {
            // Displaying a message for an invalid number
            System.out.println("Please enter a positive integer.");
        }
        // Closing the input stream
        input.close();
    }
}