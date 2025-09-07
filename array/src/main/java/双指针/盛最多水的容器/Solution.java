package 双指针.盛最多水的容器;

class Solution {
    public static void main(String[] args) {

        Solution solution = new Solution();
        System.out.println(solution.maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}));
        System.out.println(solution.maxArea(new int[]{1, 1}));
    }

    /*public int maxArea(int[] height) {
        int length = height.length;
        int left = 0;
        int right = length - 1;
        int[] leftmax = new int[length];
        int res = 0;
        if (length == 2) {
            return Math.min(height[left], height[right]);
        }
        int[] rightmax = new int[length];
        int aleftMax = height[left];
        int arightMax = height[right];
        for (int i = 0; i < height.length; i++) {
            if (height[i] > aleftMax) {
                leftmax[i] = height[i];
                aleftMax = height[i];
            } else {
                leftmax[i] = aleftMax;
            }

        }
        错误！！！
        不应该计算最大值 而应该是最小值
        木桶原理： 根据最小的值来计算
        for (int i = length - 1; i >= 0; i--) {
            if (height[i] > arightMax) {
                rightmax[i] = height[i];
                arightMax = height[i];
            } else {
                rightmax[i] = arightMax;
            }
        }
        while (left <= right) {

            if (leftmax[left] < rightmax[right]) {
                res = Math.max(res, leftmax[left] * (right - left));
                left++;
                while (left < right) {
                    if (leftmax[left] >= leftmax[left + 1]) {
                        left++;
                    } else {
                        break;
                    }
                }
            } else {
                res = Math.max(res, rightmax[right] * (right - left));
                right--;
               while (left < right){
                   if (rightmax[right] >= rightmax[right - 1]){
                       right--;
                   }else {
                       break;
                   }
               }
            }


        }
        return res;
    }*/

    public int maxArea(int[] height) {
        // 提前处理边界：空数组或长度不足2，直接返回0
        if (height == null || height.length < 2) {
            return 0;
        }

        int left = 0;
        int right = height.length - 1;
        int maxArea = 0;

        while (left < right) {
            // 缓存当前指针的柱子高度（减少数组访问次数）
            int leftH = height[left];
            int rightH = height[right];
            // 计算当前容器的高度（三元运算符替代Math.min，更快）
            int currH = Math.min(leftH, rightH);
            // 计算当前容器的宽度
            int width = right - left;
            // 计算当前面积（乘法运算极快，无需优化）
            int currArea = currH * width;

            // 更新最大面积（if替代Math.max，避免函数调用）
            if (currArea > maxArea) {
                maxArea = currArea;
            }

            // 关键优化：跳过所有无法产生更大面积的无效指针
            if (leftH < rightH) {
                // 左指针较矮，右移左指针，直到找到比currH更高的柱子
                while (left < right && height[left] <= currH) {
                    left++;
                }
            } else {
                // 右指针较矮（或相等），左移右指针，直到找到比currH更高的柱子
                while (left < right && height[right] <= currH) {
                    right--;
                }
            }
        }

        return maxArea;
    }

}