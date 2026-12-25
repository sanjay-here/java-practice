import java.util.Scanner;
class GreatestFactorWhile {
    public static void main(String[] args) {
        // Getting a number from the user
        Scanner input = new Scanner(System.in);
        // Declaring variables
        int number = input.nextInt();
        int greatestFactor = 1;
        int counter = number - 1;
        // Checking whether the entered number is positive
        if (number > 0) {
            // Finding the greatest factor using a while loop
            while (counter >= 1) {
                // Checking whether the number is perfectly divisible by the counter
                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }
                // Moving to the previous number
                counter--;
            }
            // Displaying the greatest factor
            System.out.println("The greatest factor of " + number + " besides itself is " + greatestFactor);
        } else {
            // Displaying a message for an invalid number
            System.out.println("Please enter a positive integer.");
        }
        // Closing the input stream
        input.close();
    }
}