import java.util.Scanner;
class EmployeeBonus {
    public static void main(String[] args) {
        // Getting the salary and years of service from the user
        Scanner input = new Scanner(System.in);
        // Declaring variables
        double salary = input.nextDouble();
        int yearsOfService = input.nextInt();
        double bonusPercentage = 5.0;
        double bonus = 0.0;
        int minimumServiceYears = 5;
        // Checking whether the employee has more than five years of service
        if (yearsOfService > minimumServiceYears) {
            // Calculating the bonus amount
            bonus = salary * bonusPercentage / 100;
        }
        // Displaying the bonus amount
        System.out.println("The bonus amount is " + bonus);
        // Closing the input stream
        input.close();
    }
}