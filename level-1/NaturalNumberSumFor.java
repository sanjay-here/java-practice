import java.util.Scanner;
class NaturalNumberSumFor {
    public static void main(String[] args) {
        // Getting a number from the user
        Scanner input = new Scanner(System.in);
        // Declaring variables
        int number = input.nextInt();
        int nextNumber = 1;
        int divisor = 2;
        long sumUsingFor = 0;
        // Checking whether the entered number is natural
        if (number > 0) {
            // Finding the sum using a for loop
            for (int counter = 1; counter <= number; counter++) {
                sumUsingFor = sumUsingFor + counter;
            }
            // Finding the sum using the formula
            long sumUsingFormula = (long) number * (number + (long) nextNumber) / divisor;
            // Displaying both results
            System.out.println("Sum using for loop: " + sumUsingFor);
            System.out.println("Sum using formula: " + sumUsingFormula);
            // Comparing both results
            boolean isResultCorrect = sumUsingFor == sumUsingFormula;
            System.out.println("Are both results equal? " + isResultCorrect);
        } else {
            // Displaying a message for an invalid number
            System.out.println("The number " + number + " is not a natural number");
        }
        // Closing the input stream
        input.close();
    }
}