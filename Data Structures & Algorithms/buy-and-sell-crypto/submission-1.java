class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;

        int left = 0, right = 1;
        while (right < prices.length) {
            if (prices[right] - prices[left] < 0) {
                left = right;
                right++;
            } else if ( prices[right] - prices[left] > profit) {
                profit = prices[right] - prices[left];
                right++;
            } else {
                right++;
            }
        }
        return profit;
    }
}
