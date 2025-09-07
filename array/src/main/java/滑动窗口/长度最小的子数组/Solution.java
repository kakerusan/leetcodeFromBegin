package 滑动窗口.长度最小的子数组;

class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        int right = 0;
        int sum = 0;
        int res = Integer.MAX_VALUE;
        while (right < nums.length){
            //如果数组中存在一个数大于等于target，则直接返回1
            if (nums[right] >= target){
                return 1;
            }
            sum += nums[right];
            //尝试移动left指针，缩小窗口
            while (sum >= target && left <= right){
                res = Math.min(res,right-left+1);
                sum -= nums[left];
                left++;
            }
            right++;

        }
        return res == Integer.MAX_VALUE ? 0 : res;

    }
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.minSubArrayLen(7, new int[]{2,3,1,2,4,3}));
        System.out.println(solution.minSubArrayLen(4, new int[]{1,4,4}));
    }
}