package starStudio.分割数组的最大值;



//各个组内元素的和的最大值 a 与分割的组数 M （为了与题目中的 m 区分，这里用 M） 是单调递减的关系；
// 利用这个单调递减的关系，使用二分查找算法，调整 a 的值，把 M 逼近到 m


/**
 * 例题：分割数组的最大值
 * 给定一个非负整数数组 nums 和一个整数 k ，你需要将这个数组分成 k 个非空的连续子数组，使得这 k 个子数组各自和的最大值 最小。
 *
 * 返回分割后最小的和的最大值。
 *
 * 子数组 是数组中连续的部份。
 *
 */
class Solution {
    public int splitArray(int[] nums, int k) {
        int max = 0;
        int sum = 0;
        for (int num : nums) {
            max= Math.max(max, num);
            sum += num;
        }
        int left = max;
        int right = sum;
        while (left < right) {
            //这样写避免整形溢出
            int mid = left + (right - left) / 2;
            int splits = split(nums,mid);
            if (splits > k){
                left = mid + 1;
            }else {
                right = mid;
            }
        }
            return left;
    }

    /**
     *
     * @param nums 原始数组
     * @param maxIntervalSum  子数组各自的和的最大值
     * @return
     */
    private int split(int[] nums, int maxIntervalSum ) {
        //至少一个子数组

        int splits = 1;
        int curIntervalSum = 0;
        for (int num : nums) {
            //尝试加上当前便利的这个数，如果加上去超过了阈值，则将当前子数组的结束位置移动到当前位置，并开始新的子数组
            if (curIntervalSum + num > maxIntervalSum) {
                curIntervalSum = 0;
                splits++;
            }
            curIntervalSum += num;
        }
        return splits;




    }
}