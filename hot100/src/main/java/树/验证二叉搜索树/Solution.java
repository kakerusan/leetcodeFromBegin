package 树.验证二叉搜索树;

import 树.TreeNode;

import java.util.ArrayList;

class Solution {
    static void main() {
      /*  System.out.println(new Solution().isValidBST(new TreeNode(2,new TreeNode(1),new TreeNode(3))));
        System.out.println(new Solution().isValidBST(new TreeNode(5,new TreeNode(1),new TreeNode(4,new TreeNode(3),new TreeNode(6)))));
        System.out.println(new Solution().isValidBST(new TreeNode(5,new TreeNode(4),new TreeNode(6,new TreeNode(3),new TreeNode(7)))));
        System.out.println(new Solution().isValidBST(new TreeNode(1,null,new TreeNode(1))));
        System.out.println(new Solution().isValidBST(new TreeNode(2147483647)));
*/        System.out.println(new Solution().isValidBST(new TreeNode(2,new TreeNode(2),new TreeNode(2))));
    }
    ArrayList<Integer> list = new ArrayList<>();
    public boolean isValidBST(TreeNode root) {
        dfs(root);
        for (int i = 0; i < list.size()-1; i++) {
            if (list.get(i)>=list.get(i+1)) {
                return false;
            }
        }
        return true;

    }

    private void dfs(TreeNode root) {
        if (root==null){
            return;
        }
        if (root.left!=null){
            dfs(root.left);
        }
        list.add(root.val);
        if (root.right != null){
            dfs(root.right);
        }
    }
}