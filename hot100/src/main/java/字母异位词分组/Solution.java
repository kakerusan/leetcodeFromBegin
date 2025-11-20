package 字母异位词分组;

import java.util.*;

class Solution {
    public static void main(String[] args) {
        List<List<String>> lists = new Solution().groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"});
        for (List<String> list : lists) {
            for (String s : list) {
                System.out.print(s + " ");
            }
            System.out.println();
        }

    }
    public List<List<String>> groupAnagrams(String[] strs) {
        int n = strs.length;
        if (n==0) return new ArrayList<>();
        List<List<String>> ans = new ArrayList<>();
        if (n==1) {
            ArrayList<String> strings = new ArrayList<>();
            strings.add(strs[0]);
            ans.add(strings);
            return ans;
        }
        HashMap<String, Integer> map = new HashMap<>();
        for (String str : strs) {
            char[] charArray = str.toCharArray();
            Arrays.sort(charArray);
            String key = Arrays.toString(charArray);
            //已经有这个组合
           if (map.containsKey(key)){
               Integer i = map.get(key);
               ans.get(i).add(str);
           }
           //还没有这个组合
           else {
               ArrayList<String> curList = new ArrayList<>();
               curList.add(str);
               ans.add(curList);
               map.put(key, ans.size()-1);
           }

        }
        return ans;
    }
}
class Solution2{
    public List<List<String>> groupAnagrams(String[] strs){
        int n = strs.length;
        if (n==0) return new ArrayList<>();
        List<List<String>> ans = new ArrayList<>();
        if (n==1) {
            ArrayList<String> strings = new ArrayList<>();
            strings.add(strs[0]);
            ans.add(strings);
            return ans;
        }
        HashMap<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            char[] charArray = str.toCharArray();
            Arrays.sort(charArray);
            String key = Arrays.toString(charArray);
            List<String> strings = map.computeIfAbsent(key, k -> new ArrayList<>());
            strings.add(str);

        }
        ans.addAll(map.values());
        return ans;

    }
}