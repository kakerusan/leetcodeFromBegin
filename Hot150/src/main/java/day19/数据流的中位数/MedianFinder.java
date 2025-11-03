package day19.数据流的中位数;

import java.util.PriorityQueue;

class MedianFinder {
    private final PriorityQueue<Integer> leftHeap;
    private final PriorityQueue<Integer> rightHeap;


    public MedianFinder() {
        leftHeap = new PriorityQueue<>((a,b)->b-a);
        rightHeap = new PriorityQueue<>();
    }

    public void addNum(int num) {
        if (leftHeap.isEmpty() || num <= leftHeap.peek()) {
            leftHeap.offer(num);
        } else {
            rightHeap.offer(num);
        }

        // 平衡两个堆的大小
        if (leftHeap.size() > rightHeap.size() + 1) {
            rightHeap.offer(leftHeap.poll());
        } else if (rightHeap.size() > leftHeap.size() + 1) {
            leftHeap.offer(rightHeap.poll());
        }
    }


    public double findMedian() {
        if (leftHeap.size() > rightHeap.size()) {
            return leftHeap.peek();
        }
        else if (leftHeap.size() < rightHeap.size()) {
            return rightHeap.peek();
        }
        return (leftHeap.peek() + rightHeap.peek()) / 2.0;

        
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */