package 树.二叉树的直径;

import 树.TreeNode;


class Solution {
    static void main() {
        Solution solution = new Solution();
        System.out.println(solution.diameterOfBinaryTree(new TreeNode(1, new TreeNode(2), new TreeNode(3))));
    }
    int MaxDiameter=0;
    public int diameterOfBinaryTree(TreeNode root) {
        maxDepth(root);
        return MaxDiameter;
    }

    private int maxDepth(TreeNode root) {
        if (root==null){
            return 0;
        }
        int leftMaxDepth = maxDepth(root.left);
        int rightMaxDepth = maxDepth(root.right);
        MaxDiameter = Math.max(MaxDiameter, leftMaxDepth + rightMaxDepth);
        return Math.max(leftMaxDepth, rightMaxDepth) + 1;
    }
}