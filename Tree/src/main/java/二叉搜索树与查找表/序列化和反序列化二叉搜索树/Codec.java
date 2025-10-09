package 二叉搜索树与查找表.序列化和反序列化二叉搜索树;

import entity.TreeNode;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

/**
 * 序列化是将数据结构或对象转换为一系列位的过程，
 * 以便它可以存储在文件或内存缓冲区中，或通过网络连接链路传输，以便稍后在同一个或另一个计算机环境中重建。
 *
 * 设计一个算法来序列化和反序列化 二叉搜索树 。 对序列化/反序列化算法的工作方式没有限制。
 * 您只需确保二叉搜索树可以序列化为字符串，并且可以将该字符串反序列化为最初的二叉搜索树。
 *
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        serializeHelper(root, sb);
        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if (data.isEmpty()) {
            return null;
        }
        Queue<String> queue = new LinkedList<>(Arrays.asList(data.split(",")));
        return deserializeHelper(queue, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    // 序列化辅助方法 - 使用前序遍历
    private void serializeHelper(TreeNode node, StringBuilder sb) {
        if (node == null) {
            return;
        }
        sb.append(node.val).append(",");
        serializeHelper(node.left, sb);
        serializeHelper(node.right, sb);
    }

    // 反序列化辅助方法 - 利用BST特性进行重构
    private TreeNode deserializeHelper(Queue<String> queue, int min, int max) {
        if (queue.isEmpty()) {
            return null;
        }

        String valStr = queue.peek();
        int val = Integer.parseInt(valStr);

        // 检查当前值是否在有效范围内
        if (val < min || val > max) {
            return null;
        }

        queue.poll(); // 消费这个值
        TreeNode node = new TreeNode(val);
        node.left = deserializeHelper(queue, min, val);
        node.right = deserializeHelper(queue, val, max);

        return node;
    }
}

 class Codec1 {

    private static TreeNode t;
    private String s;
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        t = root;
        return s;
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        return t;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// String tree = ser.serialize(root);
// TreeNode ans = deser.deserialize(tree);
// return ans;