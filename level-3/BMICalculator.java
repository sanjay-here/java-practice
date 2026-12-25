import java.util.Scanner;
class BMICalculator {
    public static void main(String[] args) {
        // Getting weight and height from the user
        Scanner input = new Scanner(System.in);
        // Declaring variables
        double weight = input.nextDouble();
        double heightInCm = input.nextDouble();
        double conversionValue = 100.0;
        double heightInMeters = heightInCm / conversionValue;
        double bmi = 0.0;
        // Checking whether the entered measurements are valid
        if (weight > 0 && heightInMeters > 0) {
            // Calculating BMI using weight and height
            bmi = weight / (heightInMeters * heightInMeters);
            // Displaying the calculated BMI
            System.out.println("Your BMI is " + bmi);
            // Determining the weight status using standard adult BMI ranges
            if (bmi < 18.5) {
                System.out.println("Weight Status: Underweight");
            } else if (bmi < 25.0) {
                System.out.println("Weight Status: Normal weight");
            } else if (bmi < 30.0) {
                System.out.println("Weight Status: Overweight");
            } else {
                System.out.println("Weight Status: Obese");
            }
        } else {
            // Displaying a message for invalid measurements
            System.out.println("Please enter valid positive weight and height values.");
        }
        // Closing the input stream
        input.close();
    }
}