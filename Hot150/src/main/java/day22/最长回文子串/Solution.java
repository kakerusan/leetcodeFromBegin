package day22.最长回文子串;

class Solution {
    public String longestPalindrome(String s) {
        if(s == null || s.isEmpty()) {
            return "";
        }
        int start = 0, end = 0;
        for(int i = 0; i < s.length(); i++) {
            // i为回文中心，len1为奇数长度，len2为偶数长度
            int len1 = expandAroundCenter(s,i,i);
            int len2 = expandAroundCenter(s,i,i+1);
            int len = Math.max(len1,len2);
            // 更新最长回文子串
            if(len > end - start) {
                if(len == len1){
                    start = i - (len - 1) / 2;
                    end = i + (len -1) / 2;
                }else {
                    // 由于调用方法的适合传递的是下一个的索引，所以这里要减1，保证是右边界能取到下一个值
                    start = i - (len -1) / 2;
                    end = i + len / 2;
                }
            }
        }
        return s.substring(start,end + 1);
    }
    // 中心扩展算法
    public int expandAroundCenter(String s, int left, int right) {
        while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            --left;
            ++right;
        }
        return right - left - 1;
    }
}