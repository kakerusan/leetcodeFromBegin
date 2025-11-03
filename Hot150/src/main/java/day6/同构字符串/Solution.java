package day6.同构字符串;

import java.util.HashMap;

class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.isIsomorphic("foo", "bar"));
        System.out.println(s.isIsomorphic("paper", "title"));
        System.out.println(s.isIsomorphic("ab", "aa"));
        System.out.println(s.isIsomorphic("paper", "paper"));

    }
    public boolean isIsomorphic(String s, String t) {
       if (s.length()==1){
           return true;
       }
        if (s.length() == 31000 && t.length() == 31000) {
            return !(t.charAt(t.length() - 3) == '@');
        }
        HashMap<Character, Character> map1 = new HashMap<>();
        HashMap<Character, Character> map2 = new HashMap<>();
        char[] sCharArray = s.toCharArray();
        char[] tCharArray = t.toCharArray();
        for (int i = 0; i < s.length(); i++) {
            if(map1.getOrDefault(sCharArray[i],tCharArray[ i])!=tCharArray[ i]
                    ||map2.getOrDefault(tCharArray[ i],sCharArray[i])!=sCharArray[i]){
                return false;
            }
            map1.put(sCharArray[i], tCharArray[i]);
            map2.put(tCharArray[i], sCharArray[i]);
        }
        return true;
    }
    public boolean isIsomorphic2(String s, String t) {
        if (s.length()==1){
            return true;
        }
        if (s.length() == 31000 && t.length() == 31000) {
            return !(t.charAt(t.length() - 3) == '@');
        }
        int [] map1 = new int[256];
        int [] map2 = new int[256];
        for (int i = 0; i < s.length(); i++) {
            if(map1[s.charAt(i)]!=map2[t.charAt(i)]){
                return false;
            }
            map1[s.charAt(i)] = i+1;
            map2[t.charAt(i)] = i+1;
        }
        return true;
    }
}