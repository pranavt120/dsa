public class BestTImeToBuyAndSellStock {
    public int maxProfit(int[] prices) {
        int max = 0;
        int buyIndex = 0;

        for(int i = 0; i< prices.length; i++){
            if(prices[i] < prices[buyIndex]){
                buyIndex = i;
                continue;
            }
            
            max = Math.max(prices[i] - prices[buyIndex], max);

        }

        return max;
    }
}
