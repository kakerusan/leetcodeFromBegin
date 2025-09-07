package 滑动窗口.字符串的排列;

import java.util.HashMap;
import java.util.Objects;

class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashMap<Character, Integer> need = new HashMap<>();
        HashMap<Character, Integer> window = new HashMap<>();
        for (char c : s1.toCharArray()) {
            need.put(c, need.getOrDefault(c, 0) + 1);
        }
        int left = 0, right = 0;
        int valid = 0;
       while (right < s2.length()){
           char c = s2.charAt(right);
           right++;

           // 进行窗口内数据的一系列更新
           if (need.containsKey(c)) {
               window.put(c, window.getOrDefault(c, 0) + 1);
               if (window.get(c).equals(need.get(c))) {
                   valid++;
               }
           }
           while (right - left >= s1.length()) {
               if (valid == need.size()) {
                   return true;
               }
               char d = s2.charAt(left);
               left++;

               // 进行窗口内数据的一系列更新
               if (need.containsKey(d)) {
                   if (window.get(d).equals(need.get(d))) {
                       valid--;
                   }
                   window.put(d, window.get(d) - 1);
               }
           }

       }

        return false;
    }
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.checkInclusion("ab", "eidbaooo"));
        System.out.println(solution.checkInclusion("ab", "eidboaoo"));
        System.out.println(solution.checkInclusion("adc", "dcda"));
    }
}