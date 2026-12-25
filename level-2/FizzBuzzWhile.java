import java.util.Scanner;
class FizzBuzzWhile {
    public static void main(String[] args) {
        // Getting a number from the user
        Scanner input = new Scanner(System.in);
        // Declaring variables
        int number = input.nextInt();
        int counter = 1;
        int divisorThree = 3;
        int divisorFive = 5;
        // Checking whether the entered number is positive
        if (number > 0) {
            // Checking each number using a while loop
            while (counter <= number) {
                // Checking whether the number is divisible by both 3 and 5
                if (counter % divisorThree == 0 && counter % divisorFive == 0) {
                    System.out.println("FizzBuzz");
                } else if (counter % divisorThree == 0) {
                    // Checking whether the number is divisible by 3
                    System.out.println("Fizz");
                } else if (counter % divisorFive == 0) {
                    // Checking whether the number is divisible by 5
                    System.out.println("Buzz");
                } else {
                    // Printing the number when it is not divisible by 3 or 5
                    System.out.println(counter);
                }
                // Moving to the next number
                counter++;
            }
        } else {
            // Displaying a message for an invalid number
            System.out.println("Please enter a positive integer.");
        }
        // Closing the input stream
        input.close();
    }
}