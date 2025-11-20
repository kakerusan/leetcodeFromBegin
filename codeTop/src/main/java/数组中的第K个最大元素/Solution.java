package 数组中的第K个最大元素;

import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    public int findKthLargest(int[] nums, int k) {
        //新创建的时候是升序
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(a -> a));
        int n = nums.length;
        for (int i = 0; i < k; i++) {
            priorityQueue.add(nums[i]);
        }
        for (int i = k; i < n; i++) {
           if (priorityQueue.peek()<nums[i]) {
               priorityQueue.remove(priorityQueue.peek());
               priorityQueue.add(nums[i]);
           }
        }
        return priorityQueue.peek();
    }
}