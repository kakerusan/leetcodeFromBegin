package mergeSort.计算右侧小于当前元素的个数;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 小区间内使用插入排序 Java中定义这个临界值为47
 * 小区间外使用归并排序
 * 子区间本身有序就无需排序
 * 在整个归并的过程中，使用同一个辅助数组
 *
 * TODO: 暴力解法 超时
 */
class Solution {
  /*  public List<Integer> countSmaller(int[] nums) {
        int length = nums.length;
        if (length == 1){
            return List.of(0);
        }
        int[] result = new int[length];
        int left = 0;
        for (int i = 0; i < length-1; i++) {
            for (int j = i+1; j < length; j++) {
                if (nums[i] > nums[j]){
                    result[i]++;
                }
            }
        }
        List<Integer> integers = new ArrayList<>();
         Arrays.stream(result).mapToObj(integers::add).toList();
        return integers;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        solution.countSmaller(new int[]{5,2,6,1});
    }*/
  public List<Integer> countSmaller(int[] nums) {
      int n = nums.length;
      int[] result = new int[n];
      int[] indices = new int[n]; // 索引数组

      // 初始化索引数组
      for (int i = 0; i < n; i++) {
          indices[i] = i;
      }

      mergeSort(nums, indices, result, 0, n - 1);

      List<Integer> resultList = new ArrayList<>();
      for (int count : result) {
          resultList.add(count);
      }
      return resultList;
  }

    private void mergeSort(int[] nums, int[] indices, int[] result, int left, int right) {
        if (left >= right) return;

        int mid = left + (right - left) / 2;
        mergeSort(nums, indices, result, left, mid);
        mergeSort(nums, indices, result, mid + 1, right);
        merge(nums, indices, result, left, right, mid);
    }

    private void merge(int[] nums, int[] indices, int[] result, int left, int right, int mid) {
        int[] temp = new int[right - left + 1];
        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            if (nums[indices[i]] <= nums[indices[j]]) {
                // 关键：左边元素被选中时，统计右边已经处理的元素个数
                result[indices[i]] += j - (mid + 1);
                temp[k++] = indices[i++];
            } else {
                temp[k++] = indices[j++];
            }
        }

        // 处理左边剩余元素
        while (i <= mid) {
            result[indices[i]] += right - mid;
            temp[k++] = indices[i++];
        }

        // 处理右边剩余元素
        while (j <= right) {
            temp[k++] = indices[j++];
        }

        // 更新索引数组
        System.arraycopy(temp, 0, indices, left, temp.length);
    }



}