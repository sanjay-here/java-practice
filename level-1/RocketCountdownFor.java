import java.util.Scanner;
class RocketCountdownFor {
    public static void main(String[] args) {
        // Getting the starting countdown value
        Scanner input = new Scanner(System.in);
        // Declaring the countdown variable
        int counter = input.nextInt();
        // Counting down using a for loop
        for (int currentNumber = counter; currentNumber >= 1; currentNumber--) {
            // Printing the current countdown value
            System.out.println(currentNumber);
        }
        // Closing the input stream
        input.close();
    }
}