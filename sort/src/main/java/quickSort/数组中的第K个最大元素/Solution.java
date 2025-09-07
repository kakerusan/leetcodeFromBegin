package quickSort.数组中的第K个最大元素;

import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
/*    public int findKthLargest(int[] nums, int k) {
        int p = 0;
        int q = nums.length - 1;
        quickSort(nums, p, q);
        return nums[nums.length - k];
    }
    private void quickSort(int[] nums, int left, int right) {
        // 注意：这里包括 > 的情况，与归并排序不同，请通过调试理解这件事情
        if (left >= right) {
            return;
        }
        int p = partition(nums, left, right);
        quickSort(nums, left, p - 1);
        quickSort(nums, p + 1, right);
    }
    private int partition(int[] nums, int p, int q) {
        if (p >= q){
            return p;
        }
        int pivot = nums[p];
        int lt = p;
        for (int i = p+1; i <= q; i++) {
            if (nums[i] < pivot){
                lt++;
                swap(nums, i, lt);
            }
        }
       swap(nums, p, lt);
        return lt;
    }

    private void swap(int[] nums, int i, int p) {
        int temp = nums[i];
        nums[i] = nums[p];
        nums[p] = temp;
    }


    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.findKthLargest(new int[]{3,2,1,5,6,4}, 2));
        System.out.println(solution.findKthLargest(new int[]{3,2,3,1,2,4,5,5,6}, 4));
        System.out.println(solution.findKthLargest(new int[]{1}, 1));
    }*/


    /**
     * 原本是k个元素的最小堆，也就是堆中保存的元素都是nums[0:k-1]的元素 堆顶是nums[0:k-1]中最小的
     * 开始处理后续内容，如果当前元素比堆顶元素大，说明堆顶元素不是第k大的
     *  需要将堆顶元素弹出，将当前元素加入堆中
     *  此时堆顶元素就是遍历到nums[0:i-1]第k大的元素
     * 最后遍历完成就是整个数组中第k大的元素
     * @param nums
     * @param k
     * @return
     */
    public int findKthLargest(int[] nums, int k) {
        // 使用最小堆来维护k个最大元素
        // PriorityQueue默认是最小堆，Comparator.comparingInt(o1 -> o1)表示自然排序
        PriorityQueue<Integer> pq = new PriorityQueue<>(k, Comparator.comparingInt(o1 -> o1));

        // 先将前k个元素放入堆中，此时堆顶是最小元素
        for (int i = 0; i < k; i++){
            pq.offer(nums[i]);
        }

        int n = nums.length;

        // 遍历剩余的元素
        for (int i = k; i < n; i++){
            // 如果当前元素比堆顶元素大，说明堆顶元素不是第k大的
            // 需要将堆顶元素弹出，将当前元素加入堆中
            if (nums[i] > pq.peek()){
                pq.poll();     // 弹出堆顶最小元素
                pq.offer(nums[i]); // 加入当前较大的元素
            }
        }

        // 最终堆顶元素就是第k大的元素（因为堆中维护了k个最大的元素，而堆顶是最小的）
        return pq.peek();
    }



}