package day2.买卖股票的最佳时机;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.maxProfit(new int[]{7, 1, 5, 3, 6, 4}));
    }
    public int maxProfit(int[] prices) {
        int n = prices.length;
        if (n < 2) {
            return 0;
        }

        int hold = -prices[0];  // 持有股票的最大利润
        int sold = 0;           // 不持有股票的最大利润

        for (int i = 1; i < n; i++) {
            sold = Math.max(sold, hold + prices[i]);
            hold = Math.max(hold, -prices[i]);
        }

        return sold;
    }
}