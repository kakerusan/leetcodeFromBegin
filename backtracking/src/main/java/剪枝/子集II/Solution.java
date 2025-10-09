package 剪枝.子集II;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        int length = nums.length;
        if (length == 0) {
            return res;
        }

        Arrays.sort(nums);
        ArrayDeque<Integer> path = new ArrayDeque<>();
        dfs(nums, 0, path, res);
        return res;
    }

    private void dfs(int[] nums, int start, ArrayDeque<Integer> path, List<List<Integer>> res) {
        // 每次进入递归都要将当前路径加入结果集（因为空集也是子集）
        res.add(new ArrayList<>(path));

        for (int i = start; i < nums.length; i++) {
            // 剪枝：跳过重复元素
            if (i > start && nums[i] == nums[i - 1]) {
                continue;
            }

            // 选择当前元素
            path.push(nums[i]);

            // 递归处理下一个位置
            dfs(nums, i + 1, path, res);

            // 回溯：撤销选择
            path.pop();
        }
    }
}
