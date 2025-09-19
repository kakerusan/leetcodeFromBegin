package 柱状图中最大的矩形;

import java.util.Stack;

class Solution {
    public int largestRectangleArea(int[] heights) {
        if (heights == null || heights.length == 0) {
            return 0;
        }

        int res = 0;
        Stack<Integer> stack = new Stack<>();

        // 遍历所有柱子
        for (int i = 0; i <= heights.length; i++) {
            // 在末尾添加一个高度为0的虚拟柱子，确保所有元素都能出栈
            int height = (i == heights.length) ? 0 : heights[i];

            // 当前高度小于栈顶高度时，计算以栈顶为高的矩形面积
            while (!stack.isEmpty() && heights[stack.peek()] >= height) {
                int poppedIndex = stack.pop();
                int poppedHeight = heights[poppedIndex];

                // 计算宽度：如果栈为空，说明可以扩展到最左边；否则到前一个柱子
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;

                // 更新最大面积
                res = Math.max(res, poppedHeight * width);
            }
            stack.push(i);
        }

        return res;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.largestRectangleArea(new int[]{2,1,5,6,2,3}));
    }
}