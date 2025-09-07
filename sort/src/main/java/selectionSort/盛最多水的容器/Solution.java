package selectionSort.盛最多水的容器;

class Solution {
    public int maxArea(int[] height) {
        if (height.length < 2){
            return 0;
        }
        int left = 0;
        int right = height.length - 1;
        int max = 0;
        while (left < right){
            int minHeight = Math.min(height[left], height[right]);
            max = Math.max(max, minHeight * (right - left));
            while (left < right && height[left] <= minHeight){
                left++;
            }
            while (left < right && height[right] <= minHeight){
                right--;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.maxArea(new int[]{1,8,6,2,5,4,8,3,7}));
    }
}