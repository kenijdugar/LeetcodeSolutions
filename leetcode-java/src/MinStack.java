import java.util.ArrayDeque;
import java.util.Deque;

// LeetCode 155 - Min Stack (Medium)
// Idea: keep a second stack whose top is always the current minimum.
// All operations: O(1)
public class MinStack {
    private final Deque<Integer> stack = new ArrayDeque<>();
    private final Deque<Integer> mins = new ArrayDeque<>();

    public void push(int val) {
        stack.push(val);
        if (mins.isEmpty() || val <= mins.peek()) mins.push(val);
    }

    public void pop() {
        int removed = stack.pop();
        if (removed == mins.peek()) mins.pop();
    }

    public int top() { return stack.peek(); }

    public int getMin() { return mins.peek(); }

    public static void main(String[] args) {
        MinStack ms = new MinStack();
        ms.push(-2);
        ms.push(0);
        ms.push(-3);
        System.out.println(ms.getMin()); // -3
        ms.pop();
        System.out.println(ms.top());    // 0
        System.out.println(ms.getMin()); // -2
    }
}
