package day3.接雨水;

import java.util.ArrayDeque;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.trap4(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}));
        System.out.println(solution.trap4(new int[]{4, 2, 0, 3, 2, 5}));
        System.out.println(solution.trap4(new int[]{5, 4, 1, 2}));

    }

    // solution1 双指针
    public int trap(int[] height) {
        int len = height.length;
        if (len < 3) {
            return 0;
        }
        int res = 0;
        int[] leftMax = new int[len];
        for (int i = 1; i < len; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], height[i - 1]);

        }
        int[] rightMax = new int[len];
        for (int i = len - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], height[i + 1]);
        }
        for (int i = 1; i < len - 1; i++) {
            int minHeight = Math.min(leftMax[i], rightMax[i]);
            if (height[i] < minHeight) {
                res += minHeight - height[i];
            }
        }
        return res;
    }

    //双指针空间优化版
    public int trap2(int[] height) {
        int len = height.length;
        if (len < 3) {
            return 0;
        }
        int leftHigh = height[0];
        int rightHigh = height[len - 1];
        int left = 1;
        int right = len - 2;
        int res = 0;
        //等于号很重要
        while (left <= right) {
            leftHigh = Math.max(leftHigh, height[left]);
            rightHigh = Math.max(rightHigh, height[right]);
            if (leftHigh < rightHigh) {
                res += leftHigh - height[left];
                ++left;
            } else {
                res += rightHigh - height[right];
                --right;
            }
        }
        return res;
    }

    //单调栈
    public int trap3(int[] height) {
        int len = height.length;
        if (len < 3) {
            return 0;
        }
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        int res = 0;
        for (int i = 0; i < len; i++) {
            //栈非空且栈顶元素小于当前元素   形成了凹槽
            while (!stack.isEmpty() && height[stack.peek()] < height[i]) {
                int cur = stack.pop();
                //如果栈非空 那么还有更高的柱子
                if (stack.isEmpty()) {
                    continue;
                }
                //栈顶元素和当前元素之间的距离
                int pre = stack.peek(); //左边界
                int distance = i - pre - 1; //右边界减去左边界减1
                int minHeight = Math.min(height[pre], height[i]) - height[cur]; //凹槽高度
                res += distance * minHeight; //凹槽容量
            }
            stack.push(i);
        }
        return res;
    }

    //双遍历
    public int trap4(int[] height) {
        int len = height.length;
        if (len < 3) {
            return 0;
        }
        int[] leftResult = new int[len];
        int[] rightResult = new int[len];
        int leftMax = height[0];
        int rightMax = height[len - 1];
        for (int i = 1; i < len; i++) {
            leftMax = Math.max(leftMax, height[i]);
            if (height[i] < leftMax) {
                leftResult[i] = leftMax - height[i];
            }
        }
        for (int i = len - 2; i >= 0; i--) {
            rightMax = Math.max(rightMax, height[i]);
            if (height[i] < rightMax) {
                rightResult[i] = rightMax - height[i];
            }
        }
        int res = 0;
        for (int i = 0; i < len; i++) {
            res += Math.min(leftResult[i], rightResult[i]);
        }
        return res;
    }


}