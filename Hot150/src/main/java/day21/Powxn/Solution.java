package day21.Powxn;

class Solution {
    public double myPow(double x, int n) {
        // 基础情况
        if (n == 0) return 1;
        if (x == 0) return 0;
        if (n == 1) return x;

        // 负指数处理
        long power = n;
        if (power < 0) {
            x = 1 / x;
            power = -power;
        }

        // 快速幂递归
        if (power % 2 == 0) {
            return myPow(x * x, (int)(power / 2));
        } else {
            return x * myPow(x * x, (int)(power / 2));
        }
    }

}

class Solution1 {
    public double myPow(double x, int n) {
        return Math.pow(x, n);
    }
}

class Solution2 {
    public double myPow(double x, int n) {
        long   power = n;
        double result = 1;
        if (power < 0) {
            power = power*-1;
        }
        while (power > 0) {
            if (power % 2 == 1) {
                result *= x;
                power--;
            }
            else {
                x *= x;
                power /= 2;
            }
        }
        return n < 0 ? 1/result : result;
    }
}
