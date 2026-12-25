import java.util.Scanner;
class FactorialWhile {
    public static void main(String[] args) {
        // Getting an integer from the user
        Scanner input = new Scanner(System.in);
        // Declaring variables
        int number = input.nextInt();
        int counter = 1;
        long factorial = 1;
        // Checking whether the entered number is positive
        if (number > 0) {
            // Calculating factorial using a while loop
            while (counter <= number) {
                factorial = factorial * counter;
                counter++;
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