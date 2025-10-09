package 二叉搜索树中第K小的元素.二叉搜索树中第K小的元素;

import entity.TreeNode;

import java.util.ArrayList;
import java.util.List;

public class Solution {

    private int k;

    public int kthSmallest(TreeNode root, int k) {
        List<Integer> res = new ArrayList<>();
        this.k = k;
        dfs(root, res);
        return res.get(k - 1);
    }

    private void dfs(TreeNode node, List<Integer> res) {
        if (node == null) {
            return;
        }
        dfs(node.left, res);
        res.add(node.val);
        if (res.size() == k) {
            return;
        }
        dfs(node.right, res);
    }
    public int kthSmallest1(TreeNode root, int k) {
        count = k;
        dfs(root);
        return res;
    }

    private int count = 0;
    private int res = 0;

    private void dfs(TreeNode node) {
        // 先写递归终止条件
        if (node == null) {
            // 什么都不做
            return;
        }

        dfs(node.left);

        count--;
        if (count == 0) {
            this.res = node.val;
            // 这里写不写 return 都行，最好加上
            return;
        }

        dfs(node.right);
    }


}
