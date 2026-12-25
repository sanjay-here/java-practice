import java.util.Scanner;
class DivisibilityChecker {
    public static void main(String[] args) {
        // Getting input from the user
        Scanner input = new Scanner(System.in);
        // Declaring variables
        int number = input.nextInt();
        int divisor = 5;
        // Checking whether the number is divisible by 5
        boolean isDivisible = number % divisor == 0;
        // Displaying the result
        System.out.println("Is the number " + number + " divisible by 5? " + isDivisible);
        // Closing the input stream
        input.close();
    }
}