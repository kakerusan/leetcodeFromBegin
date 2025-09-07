package quickSort.根据字符出现频率排序;

import java.util.HashMap;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.frequencySort("Aabb"));
        System.out.println(solution.frequencySort("cccaaa"));
    }

    public String frequencySort(String s) {
        HashMap<Character, Integer> characterIntegerHashMap = new HashMap<>();
        for (char c : s.toCharArray()) {
            characterIntegerHashMap.put(c, characterIntegerHashMap.getOrDefault(c, 0) + 1);
        }
        StringBuilder stringBuilder = new StringBuilder();
        characterIntegerHashMap.entrySet().stream()
                .sorted((o1, o2) -> o2.getValue() - o1.getValue())
                .forEach(o ->
                        stringBuilder.append
                                (String.valueOf(o.getKey()).repeat(Math.max(0, o.getValue()))));

        return stringBuilder.toString();
    }
}