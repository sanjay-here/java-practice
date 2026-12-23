/**
 * Calculates profit and profit percentage.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class ProfitCalculation {
    public static void main(String[] args) {
        double costPrice = 129;
        double sellingPrice = 191;
        double profit = sellingPrice - costPrice;
        double profitPercentage = profit / costPrice * 100;
        System.out.printf("The Cost Price is INR %.2f and Selling Price is INR %.2f%nThe Profit is INR %.2f and the Profit Percentage is %.2f%%%n", costPrice, sellingPrice, profit, profitPercentage);
    }
}
