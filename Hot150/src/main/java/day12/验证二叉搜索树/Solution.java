package day12.验证二叉搜索树;

import day10.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;

class Solution {
    public boolean isValidBST(TreeNode root) {
        if (root == null) {
            return true;
        }
        ArrayDeque<TreeNode> treeNodeArrayDeque = new ArrayDeque<>();

        TreeNode current = root;
        ArrayList<Integer> integers = new ArrayList<>();
        TreeNode pre = null; // 使用前驱节点替代数组存储

        while (!treeNodeArrayDeque.isEmpty()||current!=null) {
            while (current != null) {
                treeNodeArrayDeque.push(current);
                current = current.left;
            }
            current = treeNodeArrayDeque.poll();
            // 检查是否满足BST性质(当前节点值应大于前驱节点值)
            if (pre != null && pre.val >= current.val) {
                return false;
            }

            pre = current;
            if (current != null) {
                current = current.right;
            }
        }

        return true;
    }

}
class Solution2 {
    public boolean isValidBST(TreeNode root) {
        return dfs(root, null, null);
    }

    private boolean dfs(TreeNode root, Long min, Long max) {
        if (root == null) {
            return true;
        }
        if ((min != null && root.val <= min)
                || (max != null && root.val >= max)) {
            return false;
        }
        return dfs(root.left, min, (long) root.val) && dfs(root.right, (long) root.val, max);
    }
}