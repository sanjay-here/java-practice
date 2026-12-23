/**
 * Calculates Sam’s average PCM marks.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class AverageMarks {
    public static void main(String[] args) {
        int mathsMarks = 94;
        int physicsMarks = 95;
        int chemistryMarks = 96;
        int numberOfSubjects = 3;
        double average = (mathsMarks + physicsMarks + chemistryMarks) / (double) numberOfSubjects;
        System.out.println("Sam's average mark in PCM is " + average);
    }
}
