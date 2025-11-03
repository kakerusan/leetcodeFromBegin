package day4.找出字符串中第一个匹配项的下标;

class Solution {
    public static void main(String[] args) {
        System.out.println(new Solution().strStr1("babacbababbabacbababbabacbabab", "babacbabab"));
        System.out.println(new Solution().strStr1("hello", "ll"));
        System.out.println(new Solution().strStr1("aaaaa", "babacbabab"));
        System.out.println(new Solution().strStr1("", ""));
        System.out.println(new Solution().strStr1("leetcode", "leeto"));
        System.out.println(new Solution().strStr1("mississippi", "issipi"));

    }

    public int strStr2(String haystack, String needle) {

        int res = haystack.indexOf(needle);
        return res;

    }

    public int strStr(String haystack, String needle) {
        int n = haystack.length(), m = needle.length();
        for (int i = 0; i + m <= n; i++) {
            boolean flag = true;
            for (int j = 0; j < m; j++) {
                if (haystack.charAt(i + j) != needle.charAt(j)) {
                    flag = false;
                    break;
                }
            }
            if (flag) {
                return i;
            }
        }
        return -1;
    }

    //KMP   next字串中最长的相同前后缀
    public int strStr1(String haystack, String needle) {
        int n = haystack.length(), m = needle.length();
        if (m == 0) {
            return 0;
        }
        int[] next = new int[m];
        getNext(needle, next);
        int haystackIndex = 0;  // haystack的索引
        int needleIndex = 0;    // needle的索引
        while (haystackIndex < n) {
            // 字符匹配成功，两个索引都向前移动
            if (haystack.charAt(haystackIndex) == needle.charAt(needleIndex)) {
                haystackIndex++;
                needleIndex++;
            }

            // 如果needle全部匹配完成，返回匹配起始位置
            if (needleIndex == m) {
                return haystackIndex - needleIndex;
            }
            // 如果字符不匹配
            else if (haystackIndex < n && haystack.charAt(haystackIndex) != needle.charAt(needleIndex)) {
                // 如果needle还没有回到起始位置，则根据next数组调整needle的索引
                if (needleIndex != 0) {
                    needleIndex = next[needleIndex - 1];
                } else {
                    // 如果已经在起始位置，则haystack索引向前移动
                    haystackIndex++;
                }
            }
        }

        return -1;  // 没有找到匹配
    }

    private void getNext(String needle, int[] next) {
        int n = needle.length();
        int prefixLen = 0;  // 最长相等前后缀长度
        char[] charArray = needle.toCharArray();

        next[0] = 0;  // 第一个字符的最长相等前后缀长度为0

        for (int i = 1; i < n; i++) {
            // 如果当前字符与前缀字符相等，则最长相等前后缀长度加1
            if (charArray[i] == charArray[prefixLen]) {
                prefixLen++;
                next[i] = prefixLen;
            } else {
                // 如果不相等，则回退到上一个可能的位置
                if (prefixLen > 0) {
                    prefixLen = next[prefixLen - 1];
                    i--;  // 保持i不变，继续比较
                } else {
                    // 如果prefixLen已经为0，则当前字符的最长相等前后缀长度为0
                    next[i] = 0;
                }
            }
        }
    }


}

