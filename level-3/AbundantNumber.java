import java.util.Scanner;
class AbundantNumber {
    public static void main(String[] args) {
        // Getting a number from the user
        Scanner input = new Scanner(System.in);
        // Declaring variables
        int number = input.nextInt();
        int sum = 0;
        int startingNumber = 1;
        // Checking whether the entered number is positive
        if (number > 0) {
            // Finding all proper divisors of the number
            for (int counter = startingNumber; counter < number; counter++) {
                // Checking whether the counter is a divisor
                if (number % counter == 0) {
                    // Adding the divisor to the sum
                    sum = sum + counter;
                }
            }
            // Checking whether the sum of divisors is greater than the number
            if (sum > number) {
                System.out.println(number + " is an Abundant Number");
            } else {
                System.out.println(number + " is not an Abundant Number");
            }
        } else {
            // Displaying a message for an invalid number
            System.out.println("Please enter a positive integer.");
        }
        // Closing the input stream
        input.close();
    }
}