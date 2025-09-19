package 下一个更大元素I;

import java.util.ArrayDeque;
import java.util.HashMap;

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        ArrayDeque<Integer> integers = new ArrayDeque<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums2.length; i++) {
            while (!integers.isEmpty() && integers.peek() < nums2[i]) {
                map.put(integers.pop(), nums2[i]);
            }
            integers.push(nums2[i]);
        }
        // 处理栈中剩余元素（没有下一个更大元素的元素）
        while (!integers.isEmpty()) {
            map.put(integers.pop(), -1);
        }
        int[] res = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            res[i] = map.getOrDefault(nums1[i], -1);
        }
        return res;
    }
}