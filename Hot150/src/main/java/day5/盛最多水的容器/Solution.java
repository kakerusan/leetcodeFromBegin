package day5.盛最多水的容器;

class Solution {
    public static void main(String[] args) {
        System.out.println(new Solution().maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}));
        System.out.println(new Solution().maxArea(new int[]{1, 1}));
    }
    public int maxArea(int[] height) {
        if (height.length < 2) {
            return 0;
        }
        int left = 0;
        int right = height.length - 1;
        int lMax = height[0];
        int rMax = height[height.length - 1];
        int max =0;
        while (left < right) {
            lMax = Math.max(lMax, height[left]);
            rMax = Math.max(rMax, height[right]);

            int h = Math.min(height[left], height[right]);
            max  = Math.max(max, h * (right - left));

            while (left < right && height[left] <= h){
                left++;
            }
            while (left < right && height[right] <= h){
                right--;
            }
        }
        return max;
    }
}