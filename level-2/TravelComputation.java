import java.util.Scanner;

/**
 * Calculates total travel distance and time using user input.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class TravelComputation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter traveler name: ");
        String name = input.nextLine();
        System.out.print("Enter starting city: ");
        String fromCity = input.nextLine();
        System.out.print("Enter intermediate city: ");
        String viaCity = input.nextLine();
        System.out.print("Enter destination city: ");
        String toCity = input.nextLine();
        System.out.print("Enter distance for first journey in miles: ");
        double distanceFromToVia = input.nextDouble();
        System.out.print("Enter first journey time in hours and minutes: ");
        int firstHours = input.nextInt();
        int firstMinutes = input.nextInt();
        System.out.print("Enter distance for second journey in miles: ");
        double distanceViaToFinalCity = input.nextDouble();
        System.out.print("Enter second journey time in hours and minutes: ");
        int secondHours = input.nextInt();
        int secondMinutes = input.nextInt();
        final int MINUTES_PER_HOUR = 60;
        double totalDistance = distanceFromToVia + distanceViaToFinalCity;
        int totalTime = (firstHours + secondHours) * MINUTES_PER_HOUR + firstMinutes + secondMinutes;
        System.out.println("The Total Distance travelled by " + name + " from " + fromCity + " to " + toCity + " via " + viaCity + " is " + totalDistance + " miles and the Total Time taken is " + totalTime + " minutes");
        input.close();
    }
}
