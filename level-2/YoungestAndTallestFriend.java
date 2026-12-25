import java.util.Scanner;
class YoungestAndTallestFriend {
    public static void main(String[] args) {
        // Getting the ages and heights of the three friends
        Scanner input = new Scanner(System.in);
        // Declaring variables for Amar
        int amarAge = input.nextInt();
        double amarHeight = input.nextDouble();
        // Declaring variables for Akbar
        int akbarAge = input.nextInt();
        double akbarHeight = input.nextDouble();
        // Declaring variables for Anthony
        int anthonyAge = input.nextInt();
        double anthonyHeight = input.nextDouble();
        // Finding the youngest age among the friends
        int youngestAge = Math.min(amarAge, Math.min(akbarAge, anthonyAge));
        // Finding the tallest height among the friends
        double tallestHeight = Math.max(amarHeight, Math.max(akbarHeight, anthonyHeight));
        // Displaying the youngest friend
        System.out.println("Youngest friend(s):");
        if (amarAge == youngestAge) {
            System.out.println("Amar");
        }
        if (akbarAge == youngestAge) {
            System.out.println("Akbar");
        }
        if (anthonyAge == youngestAge) {
            System.out.println("Anthony");
        }
        // Displaying the tallest friend
        System.out.println("Tallest friend(s):");
        if (amarHeight == tallestHeight) {
            System.out.println("Amar");
        }
        if (akbarHeight == tallestHeight) {
            System.out.println("Akbar");
        }
        if (anthonyHeight == tallestHeight) {
            System.out.println("Anthony");
        }
        // Closing the input stream
        input.close();
    }
}