/**
 * 121. Best Time to Buy and Sell Stock (Easy)
 * Pattern: Array, track minimum so far
 * Link: https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 * Recognized by: "max profit, buy before sell" means keep the lowest price seen
 
 * Brute force: check every buy/sell pair. Time O(n^2), Space O(1)
 * Optimized:   one pass, track the minimum. Time O(n), Space O(1)
 */
class Solution {
    public int maxProfit(int[] prices) {
        int buy = prices[0];
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < buy) {
                buy = prices[i];
            } else if (prices[i] - buy > profit) {
                profit = prices[i] - buy;
            }
        }
        return profit;
    }
}




public class BestTimeToBuyAndSellStock {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.maxProfit(new int[]{7, 1, 5, 3, 6, 4})); // 5
        System.out.println(s.maxProfit(new int[]{7, 6, 4, 3, 1}));    // 0
    }
}
