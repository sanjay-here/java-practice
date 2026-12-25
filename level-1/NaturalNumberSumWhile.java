import java.util.Scanner;
class NaturalNumberSumWhile {
    public static void main(String[] args) {
        // Getting a number from the user
        Scanner input = new Scanner(System.in);
        // Declaring variables
        int number = input.nextInt();
        int counter = 1;
        int nextNumber = 1;
        int divisor = 2;
        long sumUsingWhile = 0;
        // Checking whether the entered number is natural
        if (number > 0) {
            // Finding the sum using a while loop
            while (counter <= number) {
                sumUsingWhile = sumUsingWhile + counter;
                counter++;
            }
            // Finding the sum using the formula
            long sumUsingFormula = (long) number * (number + (long) nextNumber) / divisor;
            // Displaying both results
            System.out.println("Sum using while loop: " + sumUsingWhile);
            System.out.println("Sum using formula: " + sumUsingFormula);
            // Comparing both results
            boolean isResultCorrect = sumUsingWhile == sumUsingFormula;
            System.out.println("Are both results equal? " + isResultCorrect);
        } else {
            // Displaying a message for an invalid number
            System.out.println("The number " + number + " is not a natural number");
        }
        // Closing the input stream
        input.close();
    }
}