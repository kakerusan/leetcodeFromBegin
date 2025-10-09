package 二叉树的遍历.求根到叶子节点数字之和;

import entity.TreeNode;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.sumNumbers(new TreeNode(1, new TreeNode(2), new TreeNode(3))));
        System.out.println(solution.sumNumbers(new TreeNode(4, new TreeNode(9, new TreeNode(5), new TreeNode(1)), new TreeNode(0))));
    }
    public int sumNumbers(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return dfs(root, 0);
    }

    private int dfs(TreeNode root, int i) {
        int temp = i * 10 + root.val;
        if (root.left == null && root.right == null) {
            return temp;
        }
        int left = 0;
        if (root.left != null){
            left = dfs(root.left, temp);
        }
        int right = 0;
        if (root.right != null){
            right = dfs(root.right, temp);
        }
        return left + right;
    }


}