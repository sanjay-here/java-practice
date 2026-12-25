import java.util.Scanner;
class PositiveNegativeZero {
    public static void main(String[] args) {
        // Getting a number from the user
        Scanner input = new Scanner(System.in);
        // Declaring the input variable
        int number = input.nextInt();
        // Checking whether the number is positive, negative or zero
        if (number > 0) {
            System.out.println("The number is positive.");
        } else if (number < 0) {
            System.out.println("The number is negative.");
        } else {
            System.out.println("The number is zero.");
        }
        // Closing the input stream
        input.close();
    }
}