package starStudio.制作m束花所需的最少天数;

class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        // 如果总花数不够制作m束花，直接返回-1
        if (m > (bloomDay.length / k)) {
            return -1;
        }

        // 确定二分搜索的边界
        int left = 1;
        int right = getMaxBloomDay(bloomDay);

        // 二分搜索找最少天数
        while (left < right) {
            int mid = left + (right - left) / 2;
            // 检查在mid天内是否能制作足够的花束
            if (canMakeBouquets(bloomDay, m, k, mid)) {
                // 能制作足够花束，尝试更少的天数
                right = mid;
            } else {
                // 不能制作足够花束，需要更多天数
                left = mid + 1;
            }
        }

        return left;
    }

    // 获取开花时间的最大值
    private int getMaxBloomDay(int[] bloomDay) {
        int max = 0;
        for (int day : bloomDay) {
            max = Math.max(max, day);
        }
        return max;
    }

    // 检查在给定天数内是否能制作足够的花束
    private boolean canMakeBouquets(int[] bloomDay, int m, int k, int days) {
        int bouquets = 0;  // 已制作的花束数
        int consecutive = 0;  // 连续盛开的花朵数

        for (int i = 0; i < bloomDay.length; i++) {
            if (bloomDay[i] <= days) {
                // 当前花朵已盛开
                consecutive++;
                if (consecutive == k) {
                    // 够k朵连续盛开的花，可以制作一束花
                    bouquets++;
                    consecutive = 0;  // 重置计数
                }
            } else {
                // 当前花朵未盛开，重置连续计数
                consecutive = 0;
            }
        }

        return bouquets >= m;
    }
}
