import java.util.Scanner;

/**
 * Calculates the maximum number of handshakes.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class MaximumHandshakes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of students: ");
        long numberOfStudents = input.nextLong();
        long handshakes = numberOfStudents * (numberOfStudents - 1) / 2;
        System.out.println("The maximum number of handshakes is " + handshakes);
        input.close();
    }
}
