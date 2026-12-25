import java.util.Scanner;
class VotingEligibility {
    public static void main(String[] args) {
        // Getting the person's age
        Scanner input = new Scanner(System.in);
        // Declaring variables
        int age = input.nextInt();
        int minimumVotingAge = 18;
        // Checking whether the person is eligible to vote
        if (age >= minimumVotingAge) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }
        // Closing the input stream
        input.close();
    }
}