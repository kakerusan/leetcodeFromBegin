package 数据流的中位数;

import java.util.Comparator;
import java.util.PriorityQueue;

class MedianFinder {
    PriorityQueue<Integer> maxHeap;
    PriorityQueue<Integer> minHeap;

    public MedianFinder() {
        maxHeap = new PriorityQueue<>();
        minHeap = new PriorityQueue<>(Comparator.reverseOrder());
    }

    public void addNum(int num) {
        // 先插入大顶堆（存储较小的一半）
        maxHeap.offer(num);
        // 将大顶堆的堆顶（当前最大值）移到小顶堆
        minHeap.offer(maxHeap.poll());

        // 调整堆大小：确保小顶堆的大小不超过大顶堆
        if (minHeap.size() > maxHeap.size()) {
            maxHeap.offer(minHeap.poll());
        }
    }

    public double findMedian() {
        if (maxHeap.size() > minHeap.size()) {
            return maxHeap.peek(); // 奇数个元素，返回大顶堆堆顶
        } else {
            return (maxHeap.peek() + minHeap.peek()) / 2.0; // 偶数个元素，返回平均值
        }
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */