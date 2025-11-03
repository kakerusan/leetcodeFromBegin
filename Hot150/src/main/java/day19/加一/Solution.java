package day19.加一;

import java.util.Arrays;

class Solution {
    public static void main(String[] args) {
        int[] digits = {9,9,9};
        System.out.println(Arrays.toString(new Solution().plusOne(digits)));
    }
    public int[] plusOne(int[] digits) {
        int n = digits.length;
        int carry = 0;

        if (digits[n - 1] != 9){
            digits[n - 1]++;
            return digits;
        }
        carry = 1;
        for (int i = n - 1; i >= 0; i--) {
            int sum = digits[i] + carry;
            if (sum == 10){
                digits[i] = 0;
            }
            else{
                digits[i] = sum;
                return digits;
            }
        }
        int[] res = new int[n + 1];
        res[0] = 1;
        return res;
    }
}