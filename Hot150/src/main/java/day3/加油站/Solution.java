package day3.加油站;

class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int n = gas.length;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += gas[i] - cost[i];
        }
        if (sum < 0) {
            return -1;
        }
        int start = 0;
        int cur = 0;
        for (int i = 0; i < n; i++) {
            cur += gas[i] - cost[i];
            if (cur < 0) {
                start = i + 1;
                cur = 0;
            }
        }
        return start;
    }
/*
思路：去找油量最少的地方   油量最少的时候，下一个站点就是最佳出发站点
 */
    public int canCompleteCircuit1(int[] gas, int[] cost) {
        int n = gas.length;
        int curGas=0;
        int start = 0;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            curGas += gas[i] - cost[i];
            if (curGas < min) {
                min = curGas;
                start = i;
            }
        }
        return curGas >= 0 ? (start + 1) % n : -1;
    }
    public int canCompleteCircuit2(int[] gas, int[] cost) {
        int n = gas.length;
        int top = 0; // 当前油箱油量
        int min = Integer.MAX_VALUE; // 最小油量
        int res = 0; // 结果
        // 从每个点开始，判断是否能够完成一圈
        for (int i = 0; i < n; i++) {
            top += gas[i] - cost[i]; // 当前油箱油量
            if (top < min) {
                min = top; // 更新最小油量
                res = i;// 更新结果
            }
        }
        return top < 0 ? -1 : (res + 1) % n;
    }
}