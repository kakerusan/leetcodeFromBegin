package 无重复字符的最长子串;

import java.util.HashMap;

class Solution {
    public static void main(String[] args) {
        String s = "abcabcbb";
        System.out.println(new Solution().lengthOfLongestSubstring(s));
        s = "bbbbb";
        System.out.println(new Solution().lengthOfLongestSubstring(s));
        s="aab";
        System.out.println(new Solution().lengthOfLongestSubstring(s));

    }
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        if (n==0) return 0;
        int left=0;
        int right = n-1;
        int max =0;
        char[] charArray = s.toCharArray();
        boolean[] booleans = new boolean[26];
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < charArray.length; i++) {
            char c = charArray[i];
            if (map.containsKey(c)){
                Integer i1 = map.get(c);
                while (left<=i1){
                    map.remove(charArray[left++]);
                }
            }
            map.put(c,i);
            max = Math.max(max,map.size());
        }
        return max;

    }
}