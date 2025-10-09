package 二叉树的遍历.后序遍历;

import entity.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        List<Integer> integers = solution.postorderTraversal(new TreeNode(1));
        System.out.println(integers); // 预期输出 [1]
        List<Integer> integers1 = solution.postorderTraversal(new TreeNode(1, null, new TreeNode(2, new TreeNode(3), null)));
        System.out.println(integers1); // 预期输出 [3, 2, 1]
    }
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null){
            return res;
        }

        ArrayDeque<TreeNode> stack1 = new ArrayDeque<>(); // 用于前序遍历 (根右左)
        ArrayDeque<TreeNode> stack2 = new ArrayDeque<>(); // 用于存储后序遍历结果

        stack1.push(root);

        while (!stack1.isEmpty()){
            TreeNode node = stack1.pop();
            stack2.push(node); // 将当前节点压入第二个栈

            if (node.left != null){
                stack1.push(node.left); // 先压左子节点，因为前序遍历 (根右左)
            }
            if (node.right != null){
                stack1.push(node.right); // 后压右子节点
            }
        }

        // 从第二个栈中弹出元素，即为后序遍历结果
        while (!stack2.isEmpty()){
            res.add(stack2.pop().val);
        }

        return res;
    }
}