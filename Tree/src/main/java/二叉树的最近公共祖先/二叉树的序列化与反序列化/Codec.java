package 二叉树的最近公共祖先.二叉树的序列化与反序列化;

import entity.TreeNode;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 * int val;
 * TreeNode left;
 * TreeNode right;
 * TreeNode(int x) { val = x; }
 * }
 */
public class Codec {
    public static void main(String[] args) {
        Codec codec = new Codec();
        String serialize = codec.serialize(new TreeNode(1));
        System.out.println(serialize);
        System.out.println(codec.deserialize(serialize));
        System.out.println(codec.deserialize("[1]"));


    }
    /**
     * 将二叉树序列化为字符串
     * 使用层序遍历(BFS)的方式进行序列化
     *
     * @param root 二叉树根节点
     * @return 序列化后的字符串，格式如 "[1,2,3,null,null,4,5]"
     */
    public String serialize(TreeNode root) {
        if (root == null) {
            return "[]";
        }

        StringBuilder stringBuffer = new StringBuilder();
        stringBuffer.append("[");

        // 使用队列进行层序遍历
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();

            if (node == null) {
                stringBuffer.append("null,");
            } else {
                stringBuffer.append(node.val).append(",");
                // 将左右子节点加入队列，即使它们是null
                queue.offer(node.left);
                queue.offer(node.right);
            }
        }

        // 删除最后一个逗号
        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    /**
     * 将序列化的字符串反序列化为二叉树
     *
     * @param data 序列化后的字符串
     * @return 重构的二叉树根节点
     */
    public TreeNode deserialize(String data) {
        if (data == null || "[]".equals(data)) {
            return null;
        }

        // 去除方括号并按逗号分割
        String[] values = data.substring(1, data.length() - 1).split(",");

        if (values.length == 0 || "null".equals(values[0]) || values[0].isEmpty()) {
            return null;
        }

        // 创建根节点
        TreeNode root = new TreeNode(Integer.parseInt(values[0]));

        // 使用队列辅助构建二叉树
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int i = 1;
        while (!queue.isEmpty() && i < values.length) {
            TreeNode node = queue.poll();

            // 处理左子节点
            if (!"null".equals(values[i]) && !values[i].isEmpty()) {
                node.left = new TreeNode(Integer.parseInt(values[i]));
                queue.offer(node.left);
            }
            i++;

            // 处理右子节点
            if (i < values.length && !"null".equals(values[i]) && !values[i].isEmpty()) {
                node.right = new TreeNode(Integer.parseInt(values[i]));
                queue.offer(node.right);
            }
            i++;
        }

        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));
