import java.util.Scanner;
class LargestOfThree {
    public static void main(String[] args) {
        // Getting three numbers from the user
        Scanner input = new Scanner(System.in);
        // Declaring variables
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();
        // Checking which numbers are the largest
        boolean isFirstLargest = number1 >= number2 && number1 >= number3;
        boolean isSecondLargest = number2 >= number1 && number2 >= number3;
        boolean isThirdLargest = number3 >= number1 && number3 >= number2;
        // Displaying the results
        System.out.println("Is the first number the largest? " + isFirstLargest);
        System.out.println("Is the second number the largest? " + isSecondLargest);
        System.out.println("Is the third number the largest? " + isThirdLargest);
        // Closing the input stream
        input.close();
    }
}