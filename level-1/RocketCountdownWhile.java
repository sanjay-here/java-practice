import java.util.Scanner;
class RocketCountdownWhile {
    public static void main(String[] args) {
        // Getting the starting countdown value
        Scanner input = new Scanner(System.in);
        // Declaring the countdown variable
        int counter = input.nextInt();
        // Counting down until the value reaches 1
        while (counter >= 1) {
            // Printing the current countdown value
            System.out.println(counter);
            // Decreasing the counter by one
            counter--;
        }
        // Closing the input stream
        input.close();
    }
}