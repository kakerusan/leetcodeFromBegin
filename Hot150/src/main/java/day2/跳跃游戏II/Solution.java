package day2.跳跃游戏II;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.jump(new int[]{2, 3, 1, 1, 4}));
        System.out.println(solution.jump(new int[]{2, 3, 0, 1, 4}));
    }

    public int jump(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        for (int i = 1; i < n; i++){
            dp[i] = Integer.MAX_VALUE;
            for (int j = 0; j < i; j++){
                if (i <= j + nums[j]){
                    dp[i] = Math.min(dp[i], dp[j] + 1);
                }
            }
        }
        return dp[n - 1];
    }

    public int jump2(int[] nums) {
        if (nums == null || nums.length < 2) return 0;
        int coverRange = 0;
        int step = 0;
        int maxCoverRange = 0;
       for (int i = 0; i < nums.length - 1; i++){
           // 更新当前覆盖范围
           maxCoverRange = Math.max(maxCoverRange, i + nums[i]);

           //如果覆盖范围超过最后长度 则退出
           if (maxCoverRange >= nums.length - 1){
               return step + 1;
           }
           // 当前位置是否已经超过当前覆盖范围
           if (i == coverRange){
               // 跳转
               coverRange = maxCoverRange;
               step++;
           }

       }
        return step;
    }

}