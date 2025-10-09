package 二叉搜索树中第K小的元素.二叉搜索树节点最小距离;

import entity.TreeNode;

import java.util.ArrayList;

class Solution {
    private int minDiff = Integer.MAX_VALUE;
    private final ArrayList<Integer> list = new ArrayList<>();

    public int minDiffInBST(TreeNode root) {
        dfs(root);
        for (int i = 1; i < list.size(); i++) {
            minDiff = Math.min(minDiff, list.get(i) - list.get(i - 1));
        }
        return minDiff;
    }

    private void dfs(TreeNode root) {
        if (root == null){
            return;
        }
        dfs(root.left);
        list.add(root.val);
        dfs(root.right);

    }

}
