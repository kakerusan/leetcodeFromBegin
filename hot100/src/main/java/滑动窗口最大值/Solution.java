package 滑动窗口最大值;

import java.util.ArrayDeque;

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();
        int n = nums.length;
        int resLen = n - k + 1;
        int[] res = new int[resLen];
        for (int i = 0; i < k; i++) {
            while (!deque.isEmpty()&&deque.peekLast()<nums[i]){
                deque.pollLast();
            }
            deque.add(nums[i]);
        }
        res[0] =deque.peekFirst();
        for (int i = 1; i < resLen; i++) {
           int index = i + k -1;
            if (deque.peekFirst() == nums[i-1]) deque.pollFirst();
            while (!deque.isEmpty()&&deque.peekLast()<nums[index]){
               deque.pollLast();
           }
           deque.add(nums[index]);
           res[i] = deque.peekFirst();
        }
        return res;
    }
}