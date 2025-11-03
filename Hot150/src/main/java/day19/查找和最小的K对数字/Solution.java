package day19.查找和最小的K对数字;

import java.util.*;

class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        // 创建优先级队列，按照第一个数字大小进行排序
        pq.add(new int[]{nums1[0] + nums2[0], 0, 0});
        List<List<Integer>> res = new ArrayList<>();
        /*
        循环找出前k个最小的数字对
         */
        for (int i = 0; i <  k; i++) {
            // 从pq中取出最小的数字对
            int[] cur = pq.poll();
            int i1 = cur[1];
            int j = cur[2];
            res.add(Arrays.asList(nums1[i1], nums2[j]));
            // 添加新的候选数对
            //j==0 标识nums2[0]
            if (j==0 && i1 + 1 < nums1.length) {
                // 如果i1+1 < nums1.length，则添加nums1[i1+1] + nums2[j]
                pq.add(new int[]{nums1[i1 + 1] + nums2[j], i1 + 1, j});
            }
            if (j + 1 < nums2.length) {
                // 如果j+1 < nums2.length，则添加nums1[i1] + nums2[j+1]
                pq.add(new int[]{nums1[i1] + nums2[j + 1], i1, j + 1});
            }


        }
        return res;


    }
}
class Solution2 {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < nums1.length; i++) {
            pq.add(new int[]{nums1[i] + nums2[0], i, 0});
        }
        for (int i = 0; i < k; i++) {
            int[] cur = pq.poll();
            res.add(Arrays.asList(nums1[cur[1]], nums2[cur[2]]));
            if (cur[2] + 1 < nums2.length) {
                pq.add(new int[]{nums1[cur[1]] + nums2[cur[2] + 1], cur[1], cur[2] + 1});
            }
        }
        return res;
    }
}