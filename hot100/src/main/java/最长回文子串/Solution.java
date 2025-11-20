package 最长回文子串;


class Solution {
    public String longestPalindrome(String s) {
        char[] charArray = s.toCharArray();
        int n = charArray.length;
        if (n == 0 || n == 1) {
            return s;
        }
        int start = 0, end = 0;
        for (int i = 0; i < charArray.length; i++) {
            int len1 = expand(charArray, i, i);
            int len2 = expand(charArray, i, i + 1);
            int len = Math.max(len1, len2);
            int prelen = end - start + 1;
            if (prelen < len) {
                if (len == len1) {
                    start = i - (len - 1) / 2;
                    end = i + (len - 1) / 2;
                } else {
                    start = i - (len - 1) / 2;
                    end = i + len / 2;
                }
            }
        }
        return s.substring(start, end + 1);
    }

    private int expand(char[] charArray, int left, int right) {
        while (left >= 0 && right < charArray.length && charArray[left] == charArray[right]) {
            left--;
            right++;
        }
        return right - left - 1;
    }

}