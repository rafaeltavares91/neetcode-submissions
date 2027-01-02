class Solution {
    public int maxProfit(int[] prices) {
        var bestProfit = 0;
        var minorBuyPrice = Integer.MAX_VALUE;
        for (int i = 0; i < prices.length; i++) {
            bestProfit = Math.max(bestProfit, prices[i] - minorBuyPrice);
            minorBuyPrice = Math.min(prices[i], minorBuyPrice);
        }
        return bestProfit;
    }
}
