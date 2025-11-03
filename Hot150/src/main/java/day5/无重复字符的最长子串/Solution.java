package day5.无重复字符的最长子串;

import java.util.HashSet;
import java.util.Set;

class Solution {
    private final boolean[] isRepeat = new boolean[256];
    private final Set<Character> set = new HashSet<>();

    public static void main(String[] args) {
        System.out.println(new Solution().lengthOfLongestSubstring1("abcabcbb"));
        System.out.println(new Solution().lengthOfLongestSubstring1("bbbbb"));
        System.out.println(new Solution().lengthOfLongestSubstring1("pwwkew"));
    }

    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int right = 0;
        int max = 0;
        while (right < s.length()) {
            char currentChar = s.charAt(right);
            while (isRepeat[currentChar]) {
                isRepeat[s.charAt(left)] = false;
                left++;
            }
            isRepeat[currentChar] = true;
            max = Math.max(max, right - left + 1);
            right++;
        }
        return max;
    }

    public int lengthOfLongestSubstring1(String s) {
        int left = 0;
        int right = 0;
        int max = 0;
        char[] charArray = s.toCharArray();
        while (right < s.length()) {

            char currentChar = s.charAt(right);

            // 如果当前字符已存在，移动左指针直到没有重复
            while (set.contains(currentChar)) {
                set.remove(s.charAt(left));
                left++;
            }

            // 添加当前字符并更新最大长度
            set.add(currentChar);
            max = Math.max(max, right - left + 1);
            right++;
        }
        return max;
    }


}