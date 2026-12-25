class Solution {
    public int maxProfit(int[] prices) {
        int mP = 0;

        int l = 0, r = 1;
        while (r < prices.length) {
            if (prices[r] > prices[l]) {
                int profit = prices[r] - prices[l];
                mP = Math.max(mP, profit);
            } else {
                l = r;
            }
            r++;
        }
        return mP;
    }
}
