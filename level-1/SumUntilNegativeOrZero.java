import java.util.Scanner;
class SumUntilNegativeOrZero {
    public static void main(String[] args) {
        // Creating a Scanner object
        Scanner input = new Scanner(System.in);
        // Declaring the total variable
        double total = 0.0;
        // Reading numbers until zero or a negative number is entered
        while (true) {
            // Getting a number from the user
            double enteredNumber = input.nextDouble();
            // Stopping the loop when zero or a negative number is entered
            if (enteredNumber <= 0) {
                break;
            }
            // Adding the entered number to the total
            total = total + enteredNumber;
        }
        // Displaying the final sum
        System.out.println("The total sum is " + total);
        // Closing the input stream
        input.close();
    }
}