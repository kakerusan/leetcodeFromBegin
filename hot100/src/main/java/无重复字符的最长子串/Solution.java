package 无重复字符的最长子串;

import java.util.HashMap;

class Solution {
    public static void main(String[] args) {
/*        System.out.println(new Solution().lengthOfLongestSubstring("abcabcbb"));
        System.out.println(new Solution().lengthOfLongestSubstring("bbbbb"));*/
        System.out.println(new Solution().lengthOfLongestSubstring("aab"));
    }
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        if (n==0||n==1) return n;
        int left=0;
        int right=0;
        int maxlen=1;

        HashMap<Character, Integer> map = new HashMap<>();
        char[] charArray = s.toCharArray();
        while (right<n){
            if (map.containsKey(charArray[right])) {
                Integer i = map.get(charArray[right]);
                while (left<=i){
                    map.remove(charArray[left]);
                    left++;
                }
            }
            map.put(charArray[right],right);
            maxlen=Math.max(maxlen,map.size());
            right++;
        }

        return maxlen;
    }
}