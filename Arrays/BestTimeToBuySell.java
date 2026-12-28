public class BestTimeToBuySell {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int buy = 0;

        for (int i = 1; i < prices.length; i++) {
            maxProfit = Math.max(maxProfit, prices[i] - prices[buy]);
            if (prices[i] < prices[buy]) {
                buy = i;
            }
        }

        return maxProfit;
    }
}
