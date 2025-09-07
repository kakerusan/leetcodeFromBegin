package 双指针.接雨水;

public class Solution {

    public int trap1(int[] height) {
        int len = height.length;
        // 特判
        if (len < 3) {
            return 0;
        }

        int[] leftMax = new int[len];
        //从左边向右边扫描：记录当前位置左边的所有柱形的最高高度；
        for (int i = 1; i < len; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], height[i - 1]);
        }

        //从右边向左边扫描：记录当前位置右边的所有柱形的最高高度。
        int[] rightMax = new int[len];
        for (int i = len - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], height[i + 1]);
        }

        // 计算当前位置能接的雨水量
        int res = 0;
        for (int i = 1; i < len - 1; i++) {
            int minHeight = Math.min(leftMax[i], rightMax[i]);
            // 核心逻辑
            if (height[i] < minHeight) {
                res += minHeight - height[i];
            }
        }
        return res;
    }

    //利用木桶原理，扫描的步骤都可以节省
    public int trap2(int[] height) {
        int len = height.length;
        if (len < 3) {
            return 0;
        }
        //记录左右最高
        int leftMax = height[0];
        int rightMax = height[len - 1];
        // 初始化双指针
        int res = 0;
        int left = 1;
        int right = len - 2;
        while (left < right) {
            leftMax = Math.max(leftMax, height[left]);
            rightMax = Math.max(rightMax, height[right]);
            if (leftMax < rightMax) {
                res += leftMax - height[left];
                ++left;
            } else {
                res += rightMax - height[right];
                --right;
            }
        }
        return res;
    }
}
