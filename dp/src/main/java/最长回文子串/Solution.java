package 最长回文子串;

class Solution {

    public String longestPalindrome1(String s) {
        int len = s.length();
        if (len < 2) {
            return s;
        }

        // 在遍历的过程中，记录最长回文子串的长度 maxLen 和对应的起始下标 begin
        int maxLen = 1;
        int begin = 0;
        char[] charArray = s.toCharArray();
        // 到 len - 2 为止，因为 len - 1 的右边不能再扩散
        for (int i = 0; i < len - 1; i++) {
            int oddLen = expandAroundCenter(charArray, i, i);
            int evenLen = expandAroundCenter(charArray, i, i + 1);

            int curMaxLen = Math.max(oddLen, evenLen);
            if (curMaxLen > maxLen) {
                maxLen = curMaxLen;
                // 这一步要在纸上画图发现规律，分奇数长度回文子串和偶数长度回文子串分类讨论，统一表达式
                begin = i - (maxLen - 1) / 2;
            }
        }
        // 在最后一步截取字符串
        return s.substring(begin, begin + maxLen);
    }


    /**
     * 当 left = right 的时候，回文中心是一个字符，回文串的长度是奇数
     * 当 right = left + 1 的时候，此时回文中心两个字符，回文串的长度是偶数
     *
     * @param charArray 原始字符串的字符数组
     * @param left      起始左边界（可以取到）
     * @param right     起始右边界（可以取到）
     * @return 回文串的长度
     */
    private int expandAroundCenter(char[] charArray, int left, int right) {
        int len = charArray.length;
        int i = left;
        int j = right;
        while (i >= 0 && j < len) {
            if (charArray[i] == charArray[j]) {
                i--;
                j++;
            } else {
                break;
            }
        }
        // 跳出 while 循环时，恰好满足 s.charAt(i) != s.charAt(j)，返回的回文串的长度是 j - i + 1 - 2 = j - i - 1
        return j - i - 1;
    }

    //回文串天然具有状态转移性质，即：一个回文去掉两头以后，剩下的部分依然是回文
    //如果一个字符串的头尾两个字符都不相等，那么这个字符串一定不是回文串
    public String longestPalindrome(String s) {
        int n = s.length();
        if (n < 2) {
            return s;
        }

        int maxLen = 1;
        int begin = 0;
        // dp[i][j] 表示 s[i..j] 是否是回文串
        boolean[][] dp = new boolean[n][n];
        // 初始化：所有长度为 1 的子串都是回文串
        for (int i = 0; i < n; i++) {
            dp[i][i] = true;
        }
        char[] charArray = s.toCharArray();
        //L 是子串的长度
        for (int L = 2; L <= n; L++) {
            // i 为子串的起始索引
            for (int i = 0; i < n; i++) {
                // j 为子串的结束索引
                int j = L + i - 1;
                if (j >= n) {
                    break;
                }
                //如果头尾字符不相等，那么 s[i..j] 不是回文串
                if (charArray[i] != charArray[j]) {
                    dp[i][j] = false;
                }
               // 如果头尾字符相等 需要分两种情况讨论
                else {
                    //如果长度小于 3，那么 s[i..j] 就是回文串
                    if (j - i < 3) {
                        dp[i][j] = true;
                    }
                    //如果长度大于 3，那么 s[i..j] 的回文串需要依赖 s[i+1..j-1] 的回文串
                    else {
                        dp[i][j] = dp[i + 1][j - 1];
                    }
                }

                // 更新最长回文子串的起始索引和长度
                if (dp[i][j] && j - i + 1 > maxLen) {
                    maxLen = j - i + 1;
                    begin = i;
                }
            }
        }
        return s.substring(begin, begin + maxLen);
    }


}