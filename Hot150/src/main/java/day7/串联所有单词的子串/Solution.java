package day7.串联所有单词的子串;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        // 创建结果列表
        List<Integer> res = new ArrayList<>();

        // 边界条件检查
        if (s == null || s.length() == 0 || words == null || words.length == 0) {
            return res;
        }

        // 初始化单词频率映射
        HashMap<String, Integer> wordCount = new HashMap<>();
        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        int wordLength = words[0].length();
        int totalWords = words.length;
        int substringLength = wordLength * totalWords;
        int sLength = s.length();

        // 遍历所有可能的起始位置
        for (int i = 0; i < sLength - substringLength + 1; i++) {
            // 为每次检查创建一个新的映射副本
            HashMap<String, Integer> seen = new HashMap<>();

            int j = 0;
            // 检查从当前位置开始的每个单词
            while (j < totalWords) {
                String word = s.substring(i + j * wordLength, i + (j + 1) * wordLength);

                // 如果单词不在原始单词列表中，则跳出循环
                if (!wordCount.containsKey(word)) {
                    break;
                }

                // 记录当前窗口中单词出现次数
                seen.put(word, seen.getOrDefault(word, 0) + 1);

                // 如果某个单词出现次数超过限制，则跳出循环
                if (seen.get(word) > wordCount.get(word)) {
                    break;
                }

                j++;
            }

            // 如果所有单词都匹配成功，则添加起始索引到结果列表
            if (j == totalWords) {
                res.add(i);
            }
        }

        return res;
    }

    class Solution2 {
        public List<Integer> findSubstring(String s, String[] words) {
            List<Integer> res = new ArrayList<>();

            if (s == null || s.isEmpty() || words == null || words.length == 0) {
                return res;
            }

            int wordLen = words[0].length();
            int wordCount = words.length;

            // 统计words中各单词出现次数
            Map<String, Integer> wordMap = new HashMap<>();
            for (String word : words) {
                wordMap.put(word, wordMap.getOrDefault(word, 0) + 1);
            }

            // 按照不同起始位置分别滑动窗口
            for (int i = 0; i < wordLen; i++) {
                int left = i;
                int right = i;
                int count = 0;
                Map<String, Integer> currentMap = new HashMap<>();

                while (right + wordLen <= s.length()) {
                    // 取右侧单词
                    String rightWord = s.substring(right, right + wordLen);
                    right += wordLen;

                    if (!wordMap.containsKey(rightWord)) {
                        // 遇到不在words中的单词，重置窗口
                        currentMap.clear();
                        count = 0;
                        left = right;
                        continue;
                    }

                    // 更新当前窗口统计
                    currentMap.put(rightWord, currentMap.getOrDefault(rightWord, 0) + 1);
                    count++;

                    // 如果当前单词数量超过要求，移动左边界
                    while (currentMap.get(rightWord) > wordMap.get(rightWord)) {
                        String leftWord = s.substring(left, left + wordLen);
                        currentMap.put(leftWord, currentMap.get(leftWord) - 1);
                        count--;
                        left += wordLen;
                    }

                    // 如果匹配成功，记录起始位置
                    if (count == wordCount) {
                        res.add(left);
                    }
                }
            }

            return res;
        }
    }
    class Solution3 {
        public List<Integer> findSubstring(String s, String[] words) {
            List<Integer> res = new ArrayList<>();
            if (s == null || s.isEmpty() || words == null || words.length == 0) {
                return res;
            }
            int wordLen = words[0].length();
            int wordCount = words.length;
            Map<String, Integer> wordMap = new HashMap<>();
            for (String word : words) {
                wordMap.put(word, wordMap.getOrDefault(word, 0) + 1);
            }
            for (int i = 0; i < wordLen; i++) {
                int left = i;
                int right = i;
                int count = 0;
                Map<String, Integer> currentMap = new HashMap<>();
                while (right + wordLen <= s.length()) {
                    String rightWord = s.substring(right, right + wordLen);
                    right += wordLen;
                    if (!wordMap.containsKey(rightWord)) {
                        currentMap.clear();
                        count = 0;
                        left = right;
                        continue;
                    }
                    currentMap.put(rightWord, currentMap.getOrDefault(rightWord, 0) + 1);
                    count++;
                    while (currentMap.get(rightWord) > wordMap.get(rightWord)) {
                        String leftWord = s.substring(left, left + wordLen);
                        currentMap.put(leftWord, currentMap.get(leftWord) - 1);
                        count--;
                        left += wordLen;
                    }
                    if (count == wordCount) {
                        res.add(left);
                    }
                }
            }
            return res;
        }
    }






}