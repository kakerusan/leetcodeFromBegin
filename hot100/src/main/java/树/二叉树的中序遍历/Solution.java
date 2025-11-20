package 树.二叉树的中序遍历;

import 树.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        if (root == null) return List.of();
        ArrayDeque<TreeNode> deque = new ArrayDeque<>();
        TreeNode cur = root;
        List<Integer> ans = new ArrayList<>();
        while (cur != null || !deque.isEmpty()) {
            while (cur!=null) {
                deque.push(cur);
                cur = cur.left;
            }
            cur = deque.pop();
            ans.add(cur.val);


            cur = cur.right;
        }
        return ans;
    }
}