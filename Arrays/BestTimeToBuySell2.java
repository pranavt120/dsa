public class BestTimeToBuySell2 {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int buy = 0;

        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[buy]) {
                maxProfit += Math.max(maxProfit, prices[i] - prices[buy]);
                buy = i;
            }

            if (prices[i] < prices[buy]) {
                buy = i;
            }
        }

        return maxProfit;
    }
}
