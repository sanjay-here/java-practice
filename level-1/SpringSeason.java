class SpringSeason {
    public static void main(String[] args) {
        // Getting the month and day from command line arguments
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);
        // Declaring the spring season limits
        int startMonth = 3;
        int startDay = 20;
        int endMonth = 6;
        int endDay = 20;
        // Checking whether the date falls within spring season
        boolean isSpringSeason = (month == startMonth && day >= startDay) ||
                                 (month > startMonth && month < endMonth) ||
                                 (month == endMonth && day <= endDay);
        // Displaying the result
        if (isSpringSeason) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}