package 从前中序遍历构造二叉树.从中序与后序遍历序列构造二叉树;

import entity.TreeNode;

import java.util.HashMap;

class Solution {

    //后续变量的索引
    int postIndex;
    //中序遍历的索引
     HashMap<Integer, Integer> inorderMap = new HashMap<>();

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        for (int i = 0; i < inorder.length; i++){
            inorderMap.put(inorder[i], i);
        }
        postIndex = postorder.length - 1;
        return buildTreeHelper(inorder, 0, inorder.length - 1, postorder);

    }

    private TreeNode buildTreeHelper(int[] inorder,int inorderLeft, int inorderRight, int[] postorder) {
        if (inorderLeft > inorderRight) {
            return null;
        }
        int rootValue = postorder[postIndex--];
        TreeNode root = new TreeNode(rootValue);
        int inorderRootIndex = inorderMap.get(rootValue);
        root.right = buildTreeHelper(inorder, inorderRootIndex + 1, inorderRight, postorder);
        root.left = buildTreeHelper(inorder, inorderLeft, inorderRootIndex - 1, postorder);
        return root;
    }


}