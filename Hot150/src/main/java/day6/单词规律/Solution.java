package day6.单词规律;

import java.util.HashMap;

class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.wordPattern("abba", "dog cat cat dog"));
        System.out.println(s.wordPattern("abba", "dog cat cat fish"));
        System.out.println(s.wordPattern("aaaa", "dog cat cat dog"));
    }
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        if (words.length != pattern.length()) {
            return false;
        }
        // 创建两个map 建立双向映射，防止映射关系被破坏
        HashMap<Character, String> map1 = new HashMap<>();
        HashMap<String, Character> map2 = new HashMap<>();

        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            String word = words[i];
            if (map1.containsKey(c) && !map1.get(c).equals(word)) {
                return false;
            }
            if (map2.containsKey(word) && map2.get(word) != c) {
                return false;
            }
            map1.put(c, word);
            map2.put(word, c);
        }
        return true;

    }
}