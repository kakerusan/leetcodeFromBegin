package day6.有效的字母异位词;

import java.util.HashMap;
import java.util.Map;

class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.isAnagram("anagram", "nagaram"));
        System.out.println(s.isAnagram("rat", "car"));
        System.out.println(s.isAnagram("ab", "a"));
    }
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()){
            return false;
        }
        Map<Character, Integer> count = new HashMap<>();
        for (char c : s.toCharArray()) {
            count.put(c, count.getOrDefault(c, 0) + 1);
        }
        for (char c : t.toCharArray()) {
            boolean b = count.containsKey(c);
            if (!b) {
                return false;
            }
            count.put(c, count.getOrDefault(c, 0) - 1);
            if (count.get(c) == 0) {
                count.remove(c);
            }
        }
        return count.isEmpty();
    }
    public boolean isAnagram2(String s, String t) {
        if (s.length() != t.length()){
            return false;
        }
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }
        for (int j : count) {
            if (j != 0) {
                return false;
            }
        }
       return true;
    }
    public boolean isAnagram3(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] cnt = new int[26];
        int type = 0;
        for (char ch : s.toCharArray()) {
            if (cnt[ch - 'a'] == 0) {
                type++;
            }
            cnt[ch - 'a']++;
        }

        for (char ch : t.toCharArray()) {
            cnt[ch - 'a']--;
            if (cnt[ch - 'a'] == 0) {
                type--;
            }
        }
        return type == 0;
    }
}