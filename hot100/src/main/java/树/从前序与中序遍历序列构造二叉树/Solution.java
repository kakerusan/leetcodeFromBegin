package 树.从前序与中序遍历序列构造二叉树;

import 树.TreeNode;

class Solution {
    public TreeNode sortedArrayToBST(int[] nums) {

        return dfsBulider(nums, 0, nums.length - 1);

    }

    private TreeNode dfsBulider(int[] nums, int left, int right) {
        if (left>right) return null;

        int mid = left+ (right-left)/2;
        TreeNode cur = new TreeNode(nums[mid]);
        cur.left = dfsBulider(nums,left,mid-1);
        cur.right = dfsBulider(nums,mid+1,right);
        return cur;

    }
}