import java.util.Scanner;
class SumUntilZero {
    public static void main(String[] args) {
        // Getting the first number from the user
        Scanner input = new Scanner(System.in);
        // Declaring variables
        double total = 0.0;
        double enteredNumber = input.nextDouble();
        // Adding numbers until the user enters zero
        while (enteredNumber != 0) {
            // Adding the entered number to the total
            total = total + enteredNumber;
            // Getting the next number
            enteredNumber = input.nextDouble();
        }
        // Displaying the final sum
        System.out.println("The total sum is " + total);
        // Closing the input stream
        input.close();
    }
}