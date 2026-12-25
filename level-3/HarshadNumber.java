import java.util.Scanner;
class HarshadNumber {
    public static void main(String[] args) {
        // Getting a number from the user
        Scanner input = new Scanner(System.in);
        // Declaring variables
        int number = input.nextInt();
        int originalNumber = number;
        int sum = 0;
        int digit = 0;
        // Checking whether the entered number is positive
        if (number > 0) {
            // Finding the sum of all digits
            while (number != 0) {
                // Extracting the last digit
                digit = number % 10;
                // Adding the digit to the sum
                sum = sum + digit;
                // Removing the last digit
                number = number / 10;
            }
            // Checking whether the number is divisible by the sum of its digits
            if (originalNumber % sum == 0) {
                System.out.println(originalNumber + " is a Harshad Number");
            } else {
                System.out.println(originalNumber + " is not a Harshad Number");
            }
        } else {
            // Displaying a message for an invalid number
            System.out.println("Please enter a positive integer.");
        }
        // Closing the input stream
        input.close();
    }
}