package 树.二叉树展开为链表;

import 树.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;

class Solution {
    public void flatten(TreeNode root) {
        if (root==null) return;

        ArrayDeque<TreeNode> stack = new ArrayDeque<>();
        TreeNode cur =root;
        stack.add(root);

        ArrayList<TreeNode> treeNodes = new ArrayList<>();
        while ( !stack.isEmpty()){
            TreeNode pop = stack.pop();
            treeNodes.add(pop);
            if (pop.right!=null){
                stack.push(pop.right);
            }
            if (pop.left!=null){
                stack.push(pop.left);
            }

        }
        treeNodes.removeFirst();
        for (TreeNode treeNode : treeNodes) {
            cur.left=null;
            cur.right=treeNode;
            cur=cur.right;
        }
    }
}

class Solution2 {

    public TreeNode dfs(TreeNode root){
        if(root == null) return root;
        TreeNode lTail = dfs(root.left);
        TreeNode rTail = dfs(root.right);
        if(lTail != null){
            lTail.right = root.right; //左子树尾部连接原右子树
            root.right = root.left; //根节点右指针指向左子树
            root.left = null; //清空左指针
        }
        if(rTail != null){
            return rTail;
        }else if(lTail !=null){
            return lTail;
        }else return root;
    }

    public void flatten(TreeNode root) {
        dfs(root);
    }
}