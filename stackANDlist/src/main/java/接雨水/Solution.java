package 接雨水;

class Solution {
    public int trap(int[] height) {
        int len = height.length;
        // 特判
        if (len < 3) {
            return 0;
        }
        int res = 0;
        int left = 0;
        int right = len - 1;
        int leftMax = 0;
        int rightMax = 0;

       while (left < right){
           //更新高度
           leftMax = Math.max(leftMax, height[left]);
           rightMax = Math.max(rightMax, height[right]);
           //总是移动较小一边的指针
           if (leftMax < rightMax) {
               res += leftMax - height[left];
               ++left;
           }else {
               res += rightMax - height[right];
               --right;
           }

       }
       return res;
    }
}