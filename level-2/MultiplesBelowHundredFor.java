import java.util.Scanner;
class MultiplesBelowHundredFor {
    public static void main(String[] args) {
        // Getting a number from the user
        Scanner input = new Scanner(System.in);
        // Declaring variables
        int number = input.nextInt();
        int startingNumber = 99;
        int endingNumber = 1;
        int limit = 100;
        // Checking whether the number is positive and less than 100
        if (number > 0 && number < limit) {
            // Finding all multiples of the number below 100
            System.out.println("Multiples of " + number + " below 100 are:");
            for (int counter = startingNumber; counter >= endingNumber; counter--) {
                // Checking whether the current number is a multiple
                if (counter % number == 0) {
                    System.out.println(counter);
                }
            }
        } else {
            // Displaying a message for an invalid number
            System.out.println("Please enter a positive integer less than 100.");
        }
        // Closing the input stream
        input.close();
    }
}