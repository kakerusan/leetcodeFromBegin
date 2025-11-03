package day7.最小覆盖子串;

import java.util.HashMap;

class Solution {
    public String minWindow(String s, String t) {
        if (s == null || t == null || s.isEmpty() || t.isEmpty()) {
            return "";
        }
        HashMap<Character, Integer> windows = new HashMap<>();
        HashMap<Character, Integer> needs = new HashMap<>();
        for (char c : t.toCharArray()) {
            needs.put(c, needs.getOrDefault(c, 0) + 1);
        }
        int left = 0;
        int right = 0;
        //已满足条件的字符个数
        int valid = 0;
        //最小覆盖子串的起始位置和长度
        int start = 0;
        int len = Integer.MAX_VALUE;
        while (right < s.length()) {
            //扩大窗口
            char c = s.charAt(right);
            right++;
            if (needs.containsKey(c)) {
                //窗口中该字符数量+1
                windows.put(c, windows.getOrDefault(c, 0) + 1);
                //某个字符的频数已满足要求
                if (windows.get(c).equals(needs.get(c))) {
                    valid++;
                }
            }
            while (valid == needs.size()) {
                if (right - left < len) {
                    start = left;
                    len = right - left;
                }
                char d = s.charAt(left);
                left++;
                //对窗口内数据进行更新
                if (needs.containsKey(d)) {
                    windows.put(d, windows.getOrDefault(d, 0) - 1);
                    if (windows.get(d) < needs.get(d)) {
                        valid--;
                    }
                }
            }
        }
        return len == Integer.MAX_VALUE ? "" : s.substring(start, start + len);
    }
}
