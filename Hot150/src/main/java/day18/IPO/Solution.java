package day18.IPO;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int n = profits.length;
        // 1. 创建项目列表，每个项目包含[启动资本, 利润]
        List<int[]> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(new int[]{capital[i], profits[i]});
        }

        // 2. 按启动资本升序排序
        list.sort(Comparator.comparingInt(a -> a[0]));

        // 3. 创建最大堆，存储当前可以启动的项目的利润
        PriorityQueue<Integer> q = new PriorityQueue<>((a,b)->b-a);

        int i = 0;
        // 4. 最多选择k个项目
        while (k-- > 0) {
            // 5. 将当前资本能够启动的所有项目加入优先队列
            while (i < n && list.get(i)[0] <= w)
                q.add(list.get(i++)[1]);

            // 6. 如果没有可选项目，提前结束
            if (q.isEmpty()) break;

            // 7. 选择利润最大的项目，并更新资本
            w += q.poll();
        }
        return w;
    }

}

