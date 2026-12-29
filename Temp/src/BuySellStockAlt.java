public class BuySellStockAlt {
    public static void main(String[] args) {
        int[] arr = {7, 1, 5, 3, 6, 4};
        int maxProfit = findMaxProfit(arr);
        System.out.println(maxProfit);
    }

    private static int findMaxProfit(int[] arr) {

        int maxProfit = 0;
        int bestDay = arr[0];           // Supposed to store the minimum price found so far, initially the first day is selected as the 'bestDay'.

        for(int i=1; i<arr.length; i++){

            if(arr[i] < bestDay){      // If we find a day which price is lower than our current price, then we update our bestDay
                bestDay = arr[i];
            }

            int currentProfit = arr[i] - bestDay;  // Say 5-1 gives us 4.

            if(currentProfit > maxProfit){         // Say 5 is > than 4, then update maxProfit.
                maxProfit = currentProfit;
            }
        }
        return maxProfit;
    }
}
/**

 It makes the greedy logic easier to explain to an interviewer:
 1. Maintain the minimum stock price encountered so far.
 2. Calculate the potential profit if we sell on the current day.
 3. Update the maximum profit.

 */