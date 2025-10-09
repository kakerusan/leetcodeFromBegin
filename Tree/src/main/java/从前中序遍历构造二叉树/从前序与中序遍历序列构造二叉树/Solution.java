package 从前中序遍历构造二叉树.从前序与中序遍历序列构造二叉树;

import entity.TreeNode;

import java.util.HashMap;
import java.util.Map;

/**
 * 从前序与中序遍历序列构造二叉树
 *
 * 前序遍历：根节点 -> 左子树 -> 右子树
 * 中序遍历：左子树 -> 根节点 -> 右子树
 *
 * 算法思路：
 * 1. 前序遍历的第一个元素总是当前子树的根节点
 * 2. 在中序遍历中找到根节点的位置，可以确定左右子树的范围
 * 3. 递归地构建左子树和右子树
 * 4. 使用哈希表优化中序遍历中根节点位置的查找
 */
class Solution {
    // 用于存储中序遍历中每个值对应的索引位置，提高查找效率
    private Map<Integer, Integer> inorderMap;
    // 前序遍历的索引指针
    private int preorderIndex;

    /**
     * 根据前序遍历和中序遍历序列构造二叉树
     *
     * @param preorder 前序遍历序列
     * @param inorder 中序遍历序列
     * @return 构造的二叉树根节点
     */
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        // 初始化哈希表，存储中序遍历中值与索引的映射关系
        inorderMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }

        // 初始化前序遍历索引
        preorderIndex = 0;

        // 调用递归函数构建二叉树
        return buildTreeHelper(preorder, 0, preorder.length - 1);
    }

    /**
     * 递归构建二叉树的辅助函数
     *
     * @param preorder 前序遍历序列
     * @param inorderLeft 中序遍历的左边界
     * @param inorderRight 中序遍历的右边界
     * @return 当前子树的根节点
     */
    private TreeNode buildTreeHelper(int[] preorder, int inorderLeft, int inorderRight) {
        // 递归终止条件：左边界大于右边界，说明没有节点可构建
        if (inorderLeft > inorderRight) {
            return null;
        }

        // 前序遍历中当前索引对应的值就是当前子树的根节点
        int rootValue = preorder[preorderIndex++];
        TreeNode root = new TreeNode(rootValue);

        // 在中序遍历中找到根节点的位置
        int inorderRootIndex = inorderMap.get(rootValue);

        // 递归构建左子树
        // 在中序遍历中，左子树的范围是 [inorderLeft, inorderRootIndex - 1]
        root.left = buildTreeHelper(preorder, inorderLeft, inorderRootIndex - 1);

        // 递归构建右子树
        // 在中序遍历中，右子树的范围是 [inorderRootIndex + 1, inorderRight]
        root.right = buildTreeHelper(preorder, inorderRootIndex + 1, inorderRight);

        return root;
    }
}
