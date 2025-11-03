package day10.从前序与中序遍历序列构造二叉树;

import day10.TreeNode;

import java.util.HashMap;
class Solution {
    private int preorderIndex;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        // 使用HashMap提高查找效率
        HashMap<Integer, Integer> inorderMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }

        preorderIndex = 0;
        return buildTreeHelper(preorder, inorder, 0, inorder.length - 1, inorderMap);
    }

    private TreeNode buildTreeHelper(int[] preorder, int[] inorder,
                                     int inorderLeft, int inorderRight,
                                     HashMap<Integer, Integer> inorderMap) {
        // 边界条件
        if (inorderLeft > inorderRight) {
            return null;
        }

        // 获取当前根节点值并前进索引
        int rootValue = preorder[preorderIndex++];
        TreeNode root = new TreeNode(rootValue);

        // 在中序遍历中找到根节点位置
        int inorderRootIndex = inorderMap.get(rootValue);

        // 递归构建左子树
        root.left = buildTreeHelper(preorder, inorder, inorderLeft, inorderRootIndex - 1, inorderMap);

        // 递归构建右子树
        root.right = buildTreeHelper(preorder, inorder, inorderRootIndex + 1, inorderRight, inorderMap);

        return root;
    }
}
