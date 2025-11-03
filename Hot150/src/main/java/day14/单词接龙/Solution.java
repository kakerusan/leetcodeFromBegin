package day14.单词接龙;

import java.util.*;

class Solution {
    public static void main(String[] args) {
        String beginWord = "hit";
        String endWord = "cog";
        String[] wordList = {"hot","dot","dog","lot","log","cog"};
        System.out.println(new Solution().ladderLength(beginWord, endWord, Arrays.asList(wordList)));
    }
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> wordSet = new HashSet<>(wordList);
        if (!wordSet.contains(endWord)) {
            return 0;
        }
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new ArrayDeque<>();
        queue.offer(beginWord);
        int step = 1;
        while (!queue.isEmpty()) {
            int sz = queue.size();
            for (int i = 0; i < sz; i++) {
                String curr = queue.poll();
                for (int j = 0; j < curr.length(); j++) {
                    for (char c = 'a'; c <= 'z'; c++) {
                        char[] chars = curr.toCharArray();
                        chars[j] = c;
                        String next = new String(chars);
                        if (!visited.contains(next) && wordSet.contains(next)) {
                            if (next.equals(endWord)) {
                                return step + 1;
                            }
                            queue.offer(next);
                            visited.add(next);
                            // 移除已经访问过的单词，避免重复处理
                            wordSet.remove(next);
                        }

                    }
                    //移除当前正在处理的单词，避免重复处理
                    wordSet.remove(curr);
                }
            }
            step++;
        }
        return 0;
    }
}