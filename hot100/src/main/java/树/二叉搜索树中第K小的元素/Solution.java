package 树.二叉搜索树中第K小的元素;

import 树.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;

class Solution {
    public int kthSmallest(TreeNode root, int k) {


        ArrayList<Integer> treeNodes = new ArrayList<>();
        ArrayDeque<TreeNode> deque = new ArrayDeque<>();
        TreeNode cur =root;
        while (cur!=null || !deque.isEmpty()){
            while (cur!=null){
                deque.push(cur);
                cur =cur.left;
            }
             cur = deque.pop();
             treeNodes.add(cur.val);
             if (treeNodes.size() == k){
                 return treeNodes.getLast();
             }

             cur = cur.right;
        }
        return -1;

    }
}
class Solution2 {
    int ansInt ;
    public int kthSmallest(TreeNode root, int k) {
        ArrayList<Integer> list = new ArrayList<>();
        dfs(root, list,k);
        return ansInt;

    }

    private void dfs(TreeNode root, ArrayList<Integer> list, int k) {
        if (root==null) return;



    }
}