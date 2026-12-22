class Solution {
    public int maxProfit(int[] prices) {
        int left = 0;
        int maxProfit = Integer.MIN_VALUE;

        for(int right=0;right<prices.length;right++){
             // int profit = prices[right]-prices[left];
              if(prices[left]>prices[right]){
                left = right;
              }

              maxProfit = Math.max(maxProfit,prices[right]-prices[left]);
        }

        return maxProfit;
    }
}
