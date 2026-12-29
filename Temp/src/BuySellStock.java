public class BuySellStock {
    public static void main(String[] args) {
        int[] price = {7, 1, 5, 3, 6, 4};
        int maxProfit = findMaxProfit(price);
        System.out.println(maxProfit);
    }

    private static int findMaxProfit(int[] price) {

        int maxProfit = 0;
        int bestDay = price[0];

        /** Start from day 1 because we must buy the stock before selling it.This ensures that the selling day is always after the buying day. */

        for(int i=1; i< price.length;i++) {
            if (price[i] > bestDay) {
                maxProfit = Math.max(maxProfit, price[i] - bestDay);
            }
            bestDay = Math.min(bestDay, price[i]);
        }
        return maxProfit;
    }
}
