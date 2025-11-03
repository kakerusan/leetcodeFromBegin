package day10.从中序与后序遍历序列构造二叉树;

import day10.TreeNode;

import java.util.HashMap;

class Solution {
    private int postorderIndex;

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        HashMap<Integer, Integer> inorderMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }
        postorderIndex = postorder.length - 1;
        return buildTreeHelper(inorder, postorder, 0, inorder.length - 1, inorderMap);


    }

    private TreeNode buildTreeHelper(int[] inorder, int[] postorder,
                                     int inorderLeft, int inorderRight,
                                     HashMap<Integer, Integer> inorderMap) {
      if (inorderLeft > inorderRight){
          return null;
      }
        TreeNode treeNode = new TreeNode(postorder[postorderIndex]);
        int inorderRootIndex = inorderMap.get(treeNode.val);
        postorderIndex--;
        treeNode.right = buildTreeHelper
                (inorder, postorder, inorderRootIndex + 1, inorderRight, inorderMap);
        treeNode.left = buildTreeHelper
                (inorder, postorder, inorderLeft, inorderRootIndex - 1, inorderMap);
        return treeNode;
    }
}