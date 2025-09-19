package 最小栈;

import java.util.Comparator;
import java.util.Stack;
import java.util.TreeMap;

class MinStack {
    private final Stack<Integer> stack;
    private final TreeMap<Integer, Integer> map;

    public MinStack() {
        stack = new Stack<>();
        map = new TreeMap<>(Comparator.comparingInt(o -> o));
    }

    public void push(int val) {
        stack.push(val);
        map.put(val, map.getOrDefault(val, 0) + 1);
    }

    public void pop() {
        int val = stack.pop();
        map.put(val, map.getOrDefault(val, 0) - 1);
        if (map.get(val) == 0) {
            map.remove(val);
        }
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return map.firstKey();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */