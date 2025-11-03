package day2.H指数;

import java.util.Arrays;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.hIndex2(new int[]{3, 0, 6, 1, 5}));
    }

    //排序
    public int hIndex(int[] citations) {
        Arrays.sort(citations);
        int len = citations.length;
        for (int i = 0; i < len; i++) {
            if (citations[i] >= len - i) {
                return len - i;
            }
        }
        return 0;
    }

    //计数
    public int hIndex2(int[] citations) {
        int n = citations.length;
        int[] cnt = new int[n + 1];
        for (int citation : citations) {
            if (citation >= n) {
                cnt[n]++;
            } else {
                cnt[citation]++;
            }
        }
        int total = 0;
        for (int i = n; i >= 0; i--) {
            total += cnt[i];
            if (total >= i) {
                return i;
            }
        }
        return 0;


    }

}