import java.util.Scanner;
class StudentGrade {
    public static void main(String[] args) {
        // Create a Scanner object to get student marks
        Scanner input = new Scanner(System.in);
        // Get marks for Physics, Chemistry and Maths
        double physicsMarks = input.nextDouble();
        double chemistryMarks = input.nextDouble();
        double mathsMarks = input.nextDouble();
        // Calculate total marks and average percentage
        double totalMarks = physicsMarks + chemistryMarks + mathsMarks;
        double averageMark = totalMarks / 3;
        // Declare variables to store grade and remarks
        String grade;
        String remarks;
        // Assign grade and remarks based on the average mark
        if (averageMark >= 80) {
            grade = "A";
            remarks = "Level 4, above agency-normalized standards";
        } else if (averageMark >= 70) {
            grade = "B";
            remarks = "Level 3, at agency-normalized standards";
        } else if (averageMark >= 60) {
            grade = "C";
            remarks = "Level 2, below, but approaching agency-normalized standards";
        } else if (averageMark >= 50) {
            grade = "D";
            remarks = "Level 1, well below agency-normalized standards";
        } else if (averageMark >= 40) {
            grade = "E";
            remarks = "Level 1-, too below agency-normalized standards";
        } else {
            grade = "R";
            remarks = "Remedial standards";
        }
        // Display the average mark, grade and remarks
        System.out.println("Average Mark: " + averageMark);
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);
        // Close the Scanner object
        input.close();
    }
}