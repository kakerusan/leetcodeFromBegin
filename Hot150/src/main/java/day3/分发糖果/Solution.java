package day3.分发糖果;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.candy(new int[]{1, 0, 2}));
        System.out.println(solution.candy(new int[]{1, 2, 2}));
        System.out.println(solution.candy(new int[]{1, 3, 2, 2, 1}));
    }

    public int candy(int[] ratings) {
        int n = ratings.length;
        int[] left = new int[n];
        // 从左到右 确保右边高的孩子能有更多的糖
        for (int i = 0; i < n; i++) {
            left[i] = 1;
            if (i > 0 && ratings[i] > ratings[i - 1]) {
                left[i] = Math.max(left[i], left[i - 1] + 1);
            }
        }

        int[] right = new int[n];
        int res1 = 0;
        // 从右向左遍历，确保左边评分高的孩子比右边的获得更多糖果
        for (int i = n - 1; i >= 0; i--) {
            if (i < n - 1 && ratings[i] > ratings[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
            res1 += Math.max(left[i], right[i]);
        }

        return res1;
    }public int candy1(int[] ratings) {
        int n = ratings.length;
        int total = 0;
        int up = 0, down = 0, peak = 0;

        for (int i = 1; i < n; i++) {
            if (ratings[i - 1] < ratings[i]) {
                // 上升序列
                up++;
                peak = up;
                down = 0;
                total += up;
            } else if (ratings[i - 1] == ratings[i]) {
                // 相等情况
                up = down = peak = 0;
            } else {
                // 下降序列
                up = 0;
                down++;
                total += down;
                // 如果下降序列长度超过峰值，需要额外增加糖果
                if (down > peak) {
                    total++;
                }
            }
        }

        return total + n; // 加上每个孩子基础的1颗糖果
    }

}