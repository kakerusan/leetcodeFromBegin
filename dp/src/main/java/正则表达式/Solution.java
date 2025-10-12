package 正则表达式;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
       /* System.out.println(solution.isMatch2("aa", "a"));
        System.out.println(solution.isMatch2("ab", ".*"));*/
//        System.out.println(solution.isMatch2("aab", "c*a*b"));
       // System.out.println(solution.isMatch2("aaa", "a*a"));
    }

    public boolean isMatch(String s, String p) {
        int m = s.length();
        int n = p.length();

        // dp[i][j] 表示 s 的前 i 个字符与 p 的前 j 个字符是否匹配
        boolean[][] dp = new boolean[m + 1][n + 1];

        // 空字符串与空模式匹配
        dp[0][0] = true;

        // 处理空字符串与模式的匹配情况（如 a*, a*b* 等）
        for (int j = 2; j <= n; j += 2) {
            if (p.charAt(j - 1) == '*') {
                dp[0][j] = dp[0][j - 2];
            }
        }

        // 填充 dp 表格
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                char sc = s.charAt(i - 1);
                char pc = p.charAt(j - 1);

                if (pc == '.' || pc == sc) {
                    // 字符匹配
                    dp[i][j] = dp[i - 1][j - 1];
                } else if (pc == '*') {
                    // 处理 * 情况
                    // 匹配0次
                    dp[i][j] = dp[i][j - 2];

                    // 匹配多次（如果前一个字符匹配）
                    if (p.charAt(j - 2) == '.' || p.charAt(j - 2) == sc) {
                        dp[i][j] = dp[i][j] || dp[i - 1][j];
                    }
                }
            }
        }

        return dp[m][n];
    }




    //无法回溯，无法处理问题
    @Deprecated
    public boolean isMatch2(String s, String p) {
        int m = s.length();
        int n = p.length();
        int left = 0;
        int right = 0;
        char[] sCharArray = s.toCharArray();
        char[] pCharArray = p.toCharArray();
        while (left < m && right < n) {
            // 处理单个匹配
            if (sCharArray[left] == pCharArray[right] || pCharArray[right] == '.') {
                left++;
                right++;
            }
            // 处理 *
            else if (pCharArray[right] == '*') {
                if (pCharArray[right - 1] == '.' || pCharArray[right - 1] == sCharArray[left]) {
                    left++;
                } else if (pCharArray[right - 1] != sCharArray[left]) {
                    right++;
                }
            } else {
                right++;
            }
        }
        if (right< n){
            if (pCharArray[right] == '*'){

            }
        }

        return left == m && right == n;
    }
}