package 用队列实现栈;

import java.util.ArrayDeque;
import java.util.Deque;

class MyStack {
    private final Deque<Integer> filo;
    private Deque<Integer> help;

    public MyStack() {
        filo = new ArrayDeque<Integer>();
    }
    
    public void push(int x) {
        filo.push(x);

    }
    
    public int pop() {
        int size = filo.size();
        for (int i = 0; i < size - 1; i++) {
            filo.push(filo.pop());
        }
        return filo.pop();
    }
    
    public int top() {
        int size = filo.size();
        for (int i = 0; i < size - 1; i++) {
            filo.push(filo.pop());
        }
        int res = filo.pop();
        filo.push(res);
        return res;
        
    }
    
    public boolean empty() {
        return filo.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */