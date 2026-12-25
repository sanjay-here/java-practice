import java.util.Scanner;
class MultiplicationTable {
    public static void main(String[] args) {
        // Getting a number from the user
        Scanner input = new Scanner(System.in);
        // Declaring variables
        int number = input.nextInt();
        int startingNumber = 6;
        int endingNumber = 9;
        // Printing the multiplication table from 6 to 9
        for (int counter = startingNumber; counter <= endingNumber; counter++) {
            // Calculating and displaying the multiplication result
            int result = number * counter;
            System.out.println(number + " * " + counter + " = " + result);
        }
        // Closing the input stream
        input.close();
    }
}