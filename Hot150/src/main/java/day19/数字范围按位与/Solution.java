package day19.数字范围按位与;

class Solution {
    public int rangeBitwiseAnd(int left, int right) {
        int res = 0;
        for (int i = 31; i >= 0; i--) {
            int mask = 1 << i;
            if ((left & mask) == (right & mask)) {
                res |= left & mask;
                left &= ~mask;
                right &= ~mask;
            }
            else {
                break;
            }

        }
        return res;
    }
}