package starStudio.爱吃香蕉的珂珂;

class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        // 二分搜索的左右边界
        int left = 1;
        int right = getMaxPile(piles);

        // 二分搜索找最小速度
        while (left < right) {
            int mid = left + (right - left) / 2;
            // 计算以当前速度吃完所有香蕉需要的时间
            long time = getTime(piles, mid);

            if (time <= h) {
                // 时间够用，尝试更小的速度
                right = mid;
            } else {
                // 时间不够，需要更快的速度
                left = mid + 1;
            }
        }

        return left;
    }

    // 获取最大堆的数量作为右边界
    private int getMaxPile(int[] piles) {
        int max = 0;
        for (int pile : piles) {
            max = Math.max(max, pile);
        }
        return max;
    }

    // 计算以给定速度吃完所有香蕉需要的时间
    private long getTime(int[] piles, int speed) {
        long time = 0;
        for (int pile : piles) {
            // 向上取整计算每堆需要的时间
            time += (pile + speed - 1) / speed;
        }
        return time;
    }
}
