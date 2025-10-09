package 剪枝.排列序列;

import java.util.ArrayList;

class Solution {
    /**
     * 获取 1 到 n 的数字中字典序第 k 小的排列
     * @param n 数字范围上限（1 到 n）
     * @param k 目标排列的位置（从1开始计数）
     * @return 第k个排列组成的字符串
     */
    public String getPermutation(int n, int k) {
        // 边界检查：n必须大于等于1
        if (n < 1) {
            return "";
        }

        // 存储当前构建的排列路径
        StringBuilder path = new StringBuilder();
        // 预计算阶乘数组，factorial[i]表示i!的值
        int[] factorial = new int[n];
        // 记录已经使用的数字
        ArrayList<Integer> integers = new ArrayList<>();

        // 通过深度优先搜索找到第k个排列
        dfs(n, k, path, integers, factorial);

        // 返回最终结果字符串
        return path.toString();
    }

    /**
     * 深度优先搜索寻找第k个排列
     * @param n 数字范围上限
     * @param k 目标排列位置
     * @param path 当前正在构建的排列路径
     * @param integers 已经使用的数字集合
     * @param factorial 阶乘数组
     */
    private void dfs(int n, int k, StringBuilder path, ArrayList<Integer> integers, int[] factorial) {
        // 递归终止条件：当路径长度等于n时，说明已找到一个完整排列
        if (path.length() == n) {
            return;
        }

        // 遍历所有可能的数字（1到n）
        for (int i = 1; i <= n; i++) {
            // 如果当前数字已经被使用，则跳过
            if (integers.contains(i)) {
                continue;
            }

            // 选择当前数字：将其添加到路径和已使用数字列表中
            path.append(i);
            integers.add(i);

            // 注意：这里缺少了递归调用和剪枝逻辑
        }

        // 回溯操作：移除最后一个添加的数字
        path.deleteCharAt(path.length() - 1);
        integers.remove(integers.size() - 1);
    }
}
