package day19.颠倒二进制位;

class Solution {
    public int reverseBits(int n) {
        int res = 0;
        for (int i = 0; i < 32; i++) {
            res <<= 1;
            res += n & 1;
            n >>= 1;
        }
        return res;
    }
}

class Solution2 {
    public int reverseBits(int n) {
        return Integer.reverse(n);
    }
}

class Solution3 {
    public int reverseBits(int n) {
        int reversed = 0;
        for (int i = 0; i < 32 && n != 0; i++) {
            // 1. 取出n的最低位（0或1）
            // 2. 将该位左移到目标位置（31 - 当前位索引）
            // 3. 通过或运算将该位合并到结果中
            reversed |= (n & 1) << (31 - i);

            // 将n右移一位（无符号右移，高位补0）
            n >>>= 1;
        }


        return reversed;
    }
}
