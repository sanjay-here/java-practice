import java.util.Scanner;
class CountDigits {
    public static void main(String[] args) {
        // Getting an integer from the user
        Scanner input = new Scanner(System.in);
        // Declaring variables
        int number = input.nextInt();
        int originalNumber = number;
        int count = 0;
        // Counting the digits in the number
        while (number != 0) {
            // Removing the last digit
            number = number / 10;
            // Increasing the digit count
            count++;
        }
        // Handling zero as a single-digit number
        if (originalNumber == 0) {
            count = 1;
        }
        // Displaying the number of digits
        System.out.println("The number of digits in " + originalNumber + " is " + count);
        // Closing the input stream
        input.close();
    }
}