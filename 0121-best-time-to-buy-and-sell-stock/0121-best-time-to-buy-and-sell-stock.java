class Solution {
    public int maxProfit(int[] prices) {
        
        int minprice = prices[0];
        int maxprofit=0;
        for(int i=1; i<prices.length; i++)
        {
            int profit = prices[i]-minprice;
            maxprofit = Math.max(profit, maxprofit);
            minprice = Math.min(minprice, prices[i]);
        }
        return maxprofit;
    }
}