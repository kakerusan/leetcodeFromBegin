package FloodFill.水壶问题;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.canMeasureWater(3, 5, 4));
        System.out.println(solution.canMeasureWater(2, 6, 5));
    }

    /*  public boolean canMeasureWater(int x, int y, int target) {
          if(x + y < target) return false;
          return target % gcd(x, y) == 0;

      }

      private int gcd(int x, int y) {
          return y == 0 ? x : gcd(y, x % y);
      }*/public boolean canMeasureWater(int x, int y, int target) {
        // 如果总容量小于目标值，则不可能达成
        if (x + y < target) return false;

        // 使用记忆化搜索避免重复计算
        Boolean[][] memo = new Boolean[x + 1][y + 1];
        return dfs(0, 0, x, y, target, memo);
    }

    private boolean dfs(int curX, int curY, int x, int y, int target, Boolean[][] memo) {
        // 达到目标状态
        if (curX == target || curY == target || curX + curY == target) {
            return true;
        }

        // 检查是否已计算过该状态
        if (memo[curX][curY] != null) {
            return memo[curX][curY];
        }

        // 标记当前状态正在访问，防止循环
        memo[curX][curY] = false;

        // 尝试六种操作:
        boolean result = false;

        // 1. 把第一个水壶装满
        result |= dfs(x, curY, x, y, target, memo);
        // 2. 把第二个水壶装满
        result |= dfs(curX, y, x, y, target, memo);
        // 3. 把第一个水壶倒空
        result |= dfs(0, curY, x, y, target, memo);
        // 4. 把第二个水壶倒空
        result |= dfs(curX, 0, x, y, target, memo);
        // 5. 把第一个水壶的水倒入第二个水壶
        int pour1 = Math.min(curX, y - curY);
        result |= dfs(curX - pour1, curY + pour1, x, y, target, memo);
        // 6. 把第二个水壶的水倒入第一个水壶
        int pour2 = Math.min(curY, x - curX);
        result |= dfs(curX + pour2, curY - pour2, x, y, target, memo);

        // 记录结果并返回
        memo[curX][curY] = result;
        return result;
    }

}