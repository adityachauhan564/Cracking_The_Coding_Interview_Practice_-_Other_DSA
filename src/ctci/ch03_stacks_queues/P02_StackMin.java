package ctci.ch03_stacks_queues;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * CTCI 3.2 — Stack Min
 * <p>
 * How would you design a stack which, in addition to {@code push} and {@code pop},
 * has a function {@code min} which returns the minimum element?
 * {@code push}, {@code pop}, and {@code min} should all operate in O(1) time.
 */
public class P02_StackMin {

    /**
     * Approach 1: Store {@code (value, minSoFar)} in each stack node.
     * <p>
     * Time Complexity: O(1) for push, pop, min.
     * Space Complexity: O(N) (each node stores an extra min int).
     */
    public static class StackWithNodeMin {
        private record NodeWithMin(int value, int min) {}

        private final Deque<NodeWithMin> stack = new ArrayDeque<>();

        public void push(int value) {
            int newMin = Math.min(value, min());
            stack.push(new NodeWithMin(value, newMin));
        }

        public int pop() {
            return stack.pop().value();
        }

        public int min() {
            return stack.isEmpty() ? Integer.MAX_VALUE : stack.peek().min();
        }
    }

    /**
     * Approach 2 (Space-Optimized): Maintain an auxiliary {@code minStack}.
     * Only push onto {@code minStack} when {@code value <= min()}.
     * <p>
     * Time Complexity: O(1) for push, pop, min.
     * Space Complexity: O(N) worst-case, much smaller in practice.
     */
    public static class StackWithMinStack {
        private final Deque<Integer> stack = new ArrayDeque<>();
        private final Deque<Integer> minStack = new ArrayDeque<>();

        public void push(int value) {
            if (value <= min()) {
                minStack.push(value);
            }
            stack.push(value);
        }

        public int pop() {
            int value = stack.pop();
            if (value == min()) {
                minStack.pop();
            }
            return value;
        }

        public int min() {
            return minStack.isEmpty() ? Integer.MAX_VALUE : minStack.peek();
        }
    }

    public static void main(String[] args) {
        StackWithMinStack s = new StackWithMinStack();
        s.push(5);
        s.push(6);
        s.push(3);
        s.push(7);
        System.out.println("Min: " + s.min()); // 3
        s.pop();
        s.pop();
        System.out.println("Min after pops: " + s.min()); // 5
    }
}
