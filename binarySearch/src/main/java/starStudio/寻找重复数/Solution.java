package starStudio.寻找重复数;
/*
注意好前提条件，没有前提条件该解法不成立

数组长度为 5，n=4（元素范围 [1,4]）。

步骤 1：初始范围 [1,4]

left=1，right=4，mid=2（抽屉上限 2）。
统计 <=2 的元素：数组中的 1,2 满足条件，共 2 个（count=2）。
判断：count=2 <= mid=2 → [1,2] 范围内元素 “塞得下”，重复数在 [3,4] 中。
缩小范围：left=3（新范围 [3,4]）。

步骤 2：范围 [3,4]

left=3，right=4，mid=(3+4)/2=3（抽屉上限 3）。
统计 <=3 的元素：数组中的 3,1,3,2 满足条件，共 4 个（count=4）。
判断：count=4 > mid=3 → [3,3] 范围内元素超过 3 个（抽屉不够用），重复数在 [3,3] 中。
缩小范围：right=3（新范围 [3,3]）。

结束

此时 left=right=3 → 返回 3。

例子 3：nums = [3,3,3,3,3]（目标：3）

数组长度为 5，n=4（元素范围 [1,4]）。

步骤 1：初始范围 [1,4]

left=1，right=4，mid=2（抽屉上限 2）。
统计 <=2 的元素：数组中没有 <=2 的元素，count=0。
判断：count=0 <= mid=2 → 重复数在 [3,4] 中，left=3。

步骤 2：范围 [3,4]

left=3，right=4，mid=3（抽屉上限 3）。
统计 <=3 的元素：数组中所有 5 个元素都是 3，count=5。
判断：count=5 > mid=3 → 重复数在 [3,3] 中，right=3。

结束

left=right=3 → 返回 3。



核心就是用二分查找不断缩小范围，每次用 count 和 mid 的关系判断重复数在哪一侧，最终锁定唯一重复数
 */
class Solution {
    public int findDuplicate(int[] nums) {
        //定义查找区间，初始区间为【1，n】
        //对于猜测的中间值，统计数组中小于等于 mid 的元素个数 count
        int n = nums.length - 1;
        int left = 1, right = n;
        while (left < right) {
            int mid = left + (right - left) / 2;
            int count = 0;
            for (int num : nums) {
                if (num <= mid) {
                    count++;
                }
            }
            if (count > mid) {
                right = mid;
            } else
                left = mid + 1;


        }
        return left;
    }
}