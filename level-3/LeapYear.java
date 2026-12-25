import java.util.Scanner;
class LeapYear {
    public static void main(String[] args) {
        // Getting the year from the user
        Scanner input = new Scanner(System.in);
        // Declaring variables
        int year = input.nextInt();
        int minimumYear = 1582;
        int divisorFour = 4;
        int divisorHundred = 100;
        int divisorFourHundred = 400;
        // Checking whether the year belongs to the Gregorian calendar
        if (year >= minimumYear) {
            // Checking the leap year conditions
            if (year % divisorFour == 0) {
                if (year % divisorHundred == 0) {
                    if (year % divisorFourHundred == 0) {
                        System.out.println(year + " is a Leap Year");
                    } else {
                        System.out.println(year + " is not a Leap Year");
                    }
                } else {
                    System.out.println(year + " is a Leap Year");
                }
            } else {
                System.out.println(year + " is not a Leap Year");
            }
        } else {
            // Displaying a message for an invalid year
            System.out.println("Please enter a year greater than or equal to 1582.");
        }
        // Closing the input stream
        input.close();
    }
}