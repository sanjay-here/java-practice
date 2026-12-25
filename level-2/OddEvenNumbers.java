import java.util.Scanner;
class OddEvenNumbers {
    public static void main(String[] args) {
        // Getting a number from the user
        Scanner input = new Scanner(System.in);
        // Declaring variables
        int number = input.nextInt();
        int startingNumber = 1;
        int divisor = 2;
        // Checking whether the entered number is natural
        if (number > 0) {
            // Printing odd and even numbers from 1 to the given number
            for (int counter = startingNumber; counter <= number; counter++) {
                // Checking whether the current number is odd or even
                if (counter % divisor == 0) {
                    System.out.println(counter + " is an even number");
                } else {
                    System.out.println(counter + " is an odd number");
                }
            }
        } else {
            // Displaying a message for an invalid number
            System.out.println("The number " + number + " is not a natural number");
        }
        // Closing the input stream
        input.close();
    }
}