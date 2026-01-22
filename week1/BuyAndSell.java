package week1;
class BuyAndsell {
    public int maxProfit(int[] prices) {
        int buy = prices[0];
        int profit = 0;

        for(int i=1;i<prices.length;i++)
        {
            int sell = prices[i];
            if(sell<buy)
            {
                profit = Math.max(sell-buy , profit);
                buy = sell;
            }
            else
            {
                profit = Math.max(sell-buy,profit);
            }
        }
        return profit;
    }
}