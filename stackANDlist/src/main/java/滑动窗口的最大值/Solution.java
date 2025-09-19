package 滑动窗口的最大值;

import java.util.Deque;
import java.util.LinkedList;

class Solution {
    //TreeSet 会自动去重，如果窗口中有重复元素，TreeSet 只会保留一个，导致结果错误
   /* public int[] maxSlidingWindow(int[] nums, int k) {
        TreeSet<Integer> integers = new TreeSet<>();
        for (int i = 0; i < k; i++) {
            integers.add(nums[i]);
        }
        int[] res = new int[nums.length - k + 1];
        res[0] = integers.last();
        for (int i = k; i < nums.length; i++) {
            integers.add(nums[i]);
            integers.remove(nums[i - k]);
            res[i - k + 1] = integers.last();
        }
        return res;
    }*/

    public int[] maxSlidingWindow(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) return new int[0];

        int n = nums.length;
        int[] res = new int[n - k + 1];
        Deque<Integer> deque = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            // 移除队列中不在窗口范围内的元素
            while (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
                deque.pollFirst();
            }

            // 移除队列中比当前元素小的元素（它们不可能是最大值了）
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }

            deque.offerLast(i);

            // 当窗口形成时，记录最大值
            if (i >= k - 1) {
                res[i - k + 1] = nums[deque.peekFirst()];
            }
        }

        return res;
    }

}
