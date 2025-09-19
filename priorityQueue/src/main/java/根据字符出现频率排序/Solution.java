package 根据字符出现频率排序;

import java.util.HashMap;

class Solution {
    public String frequencySort(String s) {
        char[] chars = s.toCharArray();
        HashMap<Character, Integer> count = new HashMap<>();
        for (char c : chars) {
            count.put(c, count.getOrDefault(c, 0) + 1);
        }
        StringBuilder stringBuilder = new StringBuilder();
        count.entrySet().stream()
                .sorted((o1, o2)
                        -> o2.getValue() - o1.getValue())
                .forEach(o -> stringBuilder.append(String.valueOf(o.getKey()).repeat(Math.max(0, o.getValue()))));
        return stringBuilder.toString();
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        String string = solution.frequencySort("tree");
        System.out.println(string);
        String string1 = solution.frequencySort("cccaaa");

    }
}