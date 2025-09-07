package starStudio.在D天内送达包裹的能力;

class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int left = 0;
        int sum = 0;

        for (int weight : weights) {
            sum += weight;
            left = Math.max(left, weight);
        }
        int right = sum;

        while (left < right) {
            int mid = left + (right - left) / 2;
            int splits = split(weights,mid);
            if (splits > days){
                left = mid + 1;
            }
            else {
                right = mid;
            }



        }
    return left;




    }

    /**
     *
     * @param weights 传送带上的包裹
     * @param mid  尝试的运载能力
     * @return  尝试运载能力为mid时，需要多少天
     */
    private int split(int[] weights, int mid) {
        int splits = 1;
        int curIntervalSum = 0;
        for (int weight : weights) {
            //尝试加上当前便利的这个数，如果加上去超过了阈值，则将当前子数组的结束位置移动到当前位置，并开始新的子数组
            if (curIntervalSum + weight > mid){
                curIntervalSum = 0;
                splits++;
            }
            curIntervalSum += weight;
        }

        return splits;
    }
}