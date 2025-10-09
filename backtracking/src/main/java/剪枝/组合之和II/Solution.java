package 剪枝.组合之和II;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        // 如果数组为空，直接返回空列表
        if (candidates.length == 0)
            return new ArrayList<>();

        List<List<Integer>> res = new ArrayList<>();
        // 对数组进行排序，便于后续剪枝操作
        Arrays.sort(candidates);
        // 用于标记元素是否被使用
        Boolean[] used = new Boolean[candidates.length];
        // 初始化used数组
        Arrays.fill(used, false);
        ArrayList<Integer> path = new ArrayList<>();

        dfs(candidates, 0, candidates.length, target, path, res, used);
        return res; // 添加返回语句
    }

    private void dfs(int[] candidates, int i, int length, int target,
                     ArrayList<Integer> path, List<List<Integer>> res, Boolean[] used) {
        // 如果目标值小于0，说明当前路径不可行
        if (target < 0)
            return;

        // 如果目标值等于0，说明找到了一个有效组合
        if (target == 0) {
            res.add(new ArrayList<>(path));
            return; // 添加return语句提高效率
        }

        // 遍历候选数组
        for (int j = i; j < length; j++) {
            // 剪枝：跳过重复元素（避免生成重复组合）
            if (j > 0 && candidates[j] == candidates[j - 1] && !used[j - 1])
                continue;

            // 选择当前元素
            path.add(candidates[j]);
            used[j] = true;

            // 递归搜索下一个元素
            dfs(candidates, j + 1, length, target - candidates[j], path, res, used);

            // 回溯：撤销选择
            path.removeLast();
            used[j] = false;
        }
    }
}
