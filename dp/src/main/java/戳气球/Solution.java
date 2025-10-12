package 戳气球;

public class Solution {



//标 k 是最后一个戳破的气球，
// 它把原来的区间 [i..j] 划分成左区间（如果有的话）和右区间（如果有的话）。
// 正是由于 k 最后戳破，左区间和右区间里的气球永远不会相邻。因此 左子区间和右子区间的求解是独立的，
// 可以分别求解子问题在左区间和在右区间，它们的解就组成了更大区间的解。

    public int maxCoins(int[] nums) {
        int len = nums.length;
        // 预处理

        int[] newNums = new int[len + 2];
        newNums[0] = 1;
        newNums[len + 1] = 1;
        System.arraycopy(nums, 0, newNums, 1, len);
        nums = newNums;

        // 第一维是左边界下标，第二维是右边界下标
        //dp[i][j] 表示输入数组两端各扩充了一个虚拟气球以后
        // 下标区间 [i..j] 按照题目中的规则戳破以后能够获得的最大分数
        int[][] dp = new int[len + 2][len + 2];
        // 递推开始
        // 先枚举长度
        for (int L = 1; L <= len; L++) {
            // i 是左边界
            for (int i = 1; i <= len - L + 1; i++) {
                // j 是 i 和 L 确定的情况下，右边界
                int j = i + L - 1;
                // 枚举每一个位置
                for (int k = i; k <= j; k++) {
                    dp[i][j] = Math.max(dp[i][j], dp[i][k - 1] + nums[i - 1] * nums[k] * nums[j + 1] + dp[k + 1][j]);
                }
            }
        }
        return dp[1][len];
    }
}

