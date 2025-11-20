package 树.路径总和III;

import 树.TreeNode;

import javax.swing.plaf.InsetsUIResource;
import java.util.HashMap;

class Solution {
    static void main() {
//        System.out.println(new Solution().pathSum(new TreeNode(10,new TreeNode(5,new TreeNode(3,new TreeNode(3),new TreeNode(-2)),new TreeNode(2,null,new TreeNode(1))),new TreeNode(-3,null,new TreeNode(11))),8));
        System.out.println(new Solution().pathSum(new TreeNode(5,new TreeNode(4,new TreeNode(11,new TreeNode(7),new TreeNode(2)),null),new TreeNode(8,new TreeNode(13),new TreeNode(4,null,new TreeNode(1)))),22));
    }
    int sumPath=0;
    public int pathSum(TreeNode root, int targetSum) {
        HashMap<Long, Integer> path = new HashMap<>();
        path.put(0L,1);
        dfs(path,root,targetSum, 0L);
        return sumPath;

    }

    private void dfs(HashMap<Long, Integer> path, TreeNode root, int targetSum, Long cursum) {
        if (root==null) return;
        cursum +=root.val;
        sumPath+=path.getOrDefault(cursum-targetSum,0);
        path.merge(cursum,1,Integer::sum);

            dfs(path,root.left,targetSum,cursum);
            dfs(path,root.right,targetSum,cursum);

        // 添加回溯：递归结束后恢复状态
        path.merge(cursum, -1, Integer::sum);

    }
}
class Solution2{
    int sumPath=0;
    HashMap<Long, Integer> path = new HashMap<>();
    public int pathSum(TreeNode root, int targetSum){
        path.put(0L,1);
        dfs(root,0L,targetSum);
        return sumPath;

    }

    private void dfs(TreeNode root, long l, int targetSum) {
        if (root== null){
            return;
        }
        l += root.val;
        sumPath += path.getOrDefault(l-targetSum,0);
        path.merge(l,1,Integer::sum);
        dfs(root.left,l,targetSum);
        dfs(root.right,l,targetSum);
        path.merge(l,-1,Integer::sum);
        if(path.get(l)==0){
            path.remove(l);
        }
    }
}