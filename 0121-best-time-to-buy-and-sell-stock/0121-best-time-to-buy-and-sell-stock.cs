public class Solution {
    public int MaxProfit(int[] prices) {
        if(prices.Length < 2) return 0;

        int maxProfit = 0;
        int minPrice = prices[0];
        for(int i = 1; i<prices.Length; i++){
            int profit = prices[i] - minPrice;
            //update conditionally
            maxProfit = Math.Max(profit, maxProfit);
            minPrice = Math.Min(minPrice, prices[i]);
        }
        return maxProfit;
    }
}