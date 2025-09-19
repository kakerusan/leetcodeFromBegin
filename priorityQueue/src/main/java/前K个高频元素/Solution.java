package 前K个高频元素;

import java.util.ArrayList;
import java.util.List;

class Solution {
   /* public int[] topKFrequent(int[] nums, int k) {
        // 使用TreeMap存储元素值和对应的出现次数
        // TreeMap会根据key（元素值）自动排序（升序）
        TreeMap<Integer, Integer> countsMap = new TreeMap<>();
        for (int num : nums) {
            countsMap.put(num, countsMap.getOrDefault(num, 0) + 1);
        }
        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            res[i] = countsMap.firstKey();
            countsMap.remove(countsMap.firstKey());
        }
        return res;
    }
*/


    public int[] topKFrequent(int[] nums, int k) {
        int max = nums[0];
        int min = nums[0];
        for (int num : nums) {
            max = Math.max(num, max);
            min = Math.min(num, min);
        }
        int[] frequents = new int[max - min + 1];
        for (int num : nums) {
            frequents[num - min]++;
        }
        List<Integer>[] lists = new List[nums.length+1];
        for (int i = 0; i < frequents.length; i++) {
            int frequent = frequents[i];
            if (frequent != 0) {
                if (lists[frequent] == null) {
                    lists[frequent] = new ArrayList<>();
                }
                lists[frequent].add(i + min);
            }
        }
        int[] topK = new int[k];
        int index = 0;
        for (int i = lists.length - 1; i >= 0; i--) {
            if (lists[i] != null) {
                for (int num : lists[i]) {
                    topK[index++] = num;
                    if (index == k) {
                        return topK;
                    }
                }
            }
        }
        return topK;
    }

}