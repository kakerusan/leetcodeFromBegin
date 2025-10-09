package 二叉树的最近公共祖先.二叉树的直径;

import entity.TreeNode;

/**
 * `经过该节点：
 *      这条路径会经过该节点的左子树中的某个节点，经过该节点本身，然后到达右子树中的某个节点。
 *      因此，以该节点为起点的最长路径长度 = (左子树最大深度) + (右子树最大深度)。
 * `不经过该节点：
 *      这条路径完全位于左子树中，或者完全位于右子树中。
 *      在这种情况下，该路径的长度就是左子树的直径或右子树的直径。
 */
class Solution {
    int MaxDiameter = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        maxDepth(root);
        return MaxDiameter;
    }

    /**
     * 计算以root为根的子树的最大深度
     * @param root
     */
    private int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftMaxDepth = maxDepth(root.left);
        int rightMaxDepth = maxDepth(root.right);
        MaxDiameter = Math.max(MaxDiameter, leftMaxDepth + rightMaxDepth);
        return Math.max(leftMaxDepth, rightMaxDepth) + 1;
    }


}