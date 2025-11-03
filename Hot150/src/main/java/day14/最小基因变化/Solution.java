package day14.最小基因变化;

import java.util.*;

class Solution {
    public static void main(String[] args) {
        String startGene = "AACCGGTT";
        String endGene = "AACCGGTA";
        String[] bank = {"AACCGGTA"};
        System.out.println(new Solution().minMutation(startGene, endGene, bank));
    }

    public int minMutation(String startGene, String endGene, String[] bank) {
        // 创建一个哈希表，用于存储基因序列
        Set<String> cnt = new HashSet<>();
        // 创建一个哈希表，用于存储访问过的基因序列
        Set<String> visited = new HashSet<>();
        char[] keys = {'A', 'C', 'G', 'T'};
        // 将基因序列添加到哈希表
        Collections.addAll(cnt, bank);

        // 判断起点和终点是否相同
        if (startGene.equals(endGene)) {
            return 0;
        }

        // 判断终点是否在基因序列中
        if (!cnt.contains(endGene)) {
            return -1;
        }

        // 创建一个队列，用于存储待处理的基因序列
        Queue<String> queue = new ArrayDeque<>();
        queue.offer(startGene);
        visited.add(startGene);

        // 创建一个变量，用于记录步数
        int step = 1;
        /*
        while (!queue.isEmpty()): 只要队列不为空，就说明还有可以探索的基因序列。
        int sz = queue.size():
         在每一轮循环开始时，记录当前队列的大小。这非常关键，它代表了当前搜索层级的所有节点。
        for (int i = 0; i < sz; i++):
        遍历当前层级的所有节点。通过固定 sz，可以确保我们只处理当前层级的节点，
        而不会处理在本次循环中新加入队列的下一层级的节点。
         */


        while (!queue.isEmpty()) {
            // 遍历当前队列中的基因序列
            int sz = queue.size();
            for (int i = 0; i < sz; i++) {
                // 取出队列中的基因序列
                String curr = queue.poll();
                // 遍历基因序列中的每个字符
                for (int j = 0; j < 8; j++) {
                    for (int k = 0; k < 4; k++) {
                        // 判断当前字符是否等于keys[k]
                        if (keys[k] != curr.charAt(j)) {

                            StringBuilder sb = new StringBuilder(curr);
                            sb.setCharAt(j, keys[k]);

                            String next = sb.toString();
                            // 判断下一个基因序列是否在基因序列中
                            //变化后的基因必须位于基因库 bank 中
                            if (!visited.contains(next) && cnt.contains(next)) {
                                if (next.equals(endGene)) {
                                    return step;
                                }
                                // 将下一个基因序列添加到队列中
                                queue.offer(next);
                                visited.add(next);
                            }
                        }

                    }
                }
            }
            //处理完当前层级的所有节点后，将步数+1 进去下一个层级的搜索
            step++;
        }
        return -1;
    }
}

class Solution2 {
    public int minMutation(String startGene, String endGene, String[] bank) {
        Set<String> bankSet = new HashSet<>(Arrays.asList(bank));
        if (!bankSet.contains(endGene)) {
            return -1;
        }
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        char[] keys = {'A', 'C', 'G', 'T'};
        queue.offer(startGene);
        visited.add(startGene);
        int step = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                String curr = queue.poll();
                for (int j = 0; j < 8; j++) {
                    for (int k = 0; k < 4; k++) {
                        if (keys[k] != curr.charAt(j)) {
                            StringBuilder sb = new StringBuilder(curr);
                            sb.setCharAt(j, keys[k]);
                            String next = sb.toString();
                            if (!visited.contains(next) && bankSet.contains(next)) {
                                if (next.equals(endGene)) {
                                    return step + 1;
                                }
                                queue.offer(next);
                                visited.add(next);
                            }
                        }
                    }
                }
            }
            step++;
        }
        return -1;

    }
}