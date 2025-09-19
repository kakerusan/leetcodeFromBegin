package 数组中的第K个最大元素;

class Solution {
    /* public int findKthLargest(int[] nums, int k) {
         PriorityQueue<Integer> heap = new PriorityQueue<>();
         for (int num : nums) {
             heap.add(num);
             if (heap.size() > k) {
                 heap.poll();
             }
         }
         return heap.peek();
     }*/
    /**
     * 使用计数排序的思想查找数组中第K个最大的元素
     * 通过统计每个元素出现的次数，然后从大到小遍历找到第K大的元素
     *
     * @param nums 整数数组
     * @param k 要查找的第K个最大元素（k从1开始计数）
     * @return 数组中第K个最大的元素
     */
    public int findKthLargest(int[] nums, int k) {
        // 找到数组中的最大值和最小值
        int Max = nums[0];
        int Min = nums[0];
        for (int num : nums) {
            if (num > Max) {
                Max = num;
            }
            if (num < Min) {
                Min = num;
            }
        }

        // 创建计数数组，用于统计每个元素出现的次数
        // 数组长度为 Max-Min+1，索引范围 [0, Max-Min]
        // counts[i] 表示值为 (Min+i) 的元素在数组中出现的次数
        int[] counts = new int[Max - Min + 1];

        // 统计每个元素出现的次数
        // 将元素值 num 映射到计数数组的索引 (num - Min)
        for (int num : nums) {
            counts[num - Min]++;
        }

        // 从大到小遍历计数数组，查找第K大的元素
        // i 从 counts.length-1 到 0，对应元素值从 Max 到 Min
        int length = counts.length;
        for (int i = length - 1; i >= 0; i--) {
            // 如果当前元素出现次数不为0，说明存在该元素
            if (counts[i] != 0 && k >= 1) {
                // 从k中减去当前元素的出现次数
                k = k - counts[i];
            }

            // 如果当前元素出现次数不为0，且k已经小于1
            // 说明第K大的元素就在当前这个值上
            if (counts[i] != 0 && k < 1) {
                // 返回当前元素值：Min + i
                return Min + i;
            }
        }

        // 理论上不会执行到这里，但为了语法正确性返回0
        return 0;
    }

}