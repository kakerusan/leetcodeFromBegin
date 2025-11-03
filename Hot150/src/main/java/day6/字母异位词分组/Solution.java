package day6.字母异位词分组;

import java.util.*;

class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
       // System.out.println(s.groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}));
        System.out.println(s.groupAnagrams(new String[]{""}));
        System.out.println(s.groupAnagrams(new String[]{"a"}));
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        if (strs.length == 0){
            return new ArrayList<>();
        }
        if (strs.length == 1){
            return new ArrayList<>(List.of(List.of(strs[0])));
        }
        List<List<String>> res = new ArrayList<>();
        List<String> list = new ArrayList<>();
        list.add(strs[0]);
        res.add(list);
        for (int i = 1; i < strs.length; i++) {
            boolean flag = false;
            for (List<String> re : res) {
                if (isAnagram(strs[i], re.getFirst())) {
                    re.add(strs[i]);
                    flag = true;
                }
            }
            if (!flag){
                list = new ArrayList<>();
                list.add(strs[i]);
                res.add(list);
            }
        }
        return res;
    }

    public boolean isAnagram(String s, String t) {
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

    public List<List<String>> groupAnagrams2(String[] strs) {
        if (strs.length == 0) {
            return new ArrayList<>();
        }

        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            // 对字符串排序作为键
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            // 将字符串添加到对应的组中
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(map.values());
    }

}