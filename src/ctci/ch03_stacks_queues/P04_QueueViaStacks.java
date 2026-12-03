package ctci.ch03_stacks_queues;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * CTCI 3.4 — Queue via Stacks
 * <p>
 * Implement a {@code MyQueue} class which implements a queue using two stacks.
 */
public class P04_QueueViaStacks {

    /**
     * Lazy-Transfer Two-Stack Queue:
     * {@code stackNewest} holds newly pushed items; {@code stackOldest} holds items
     * ready to be dequeued/peeked. Elements are shifted from newest to oldest only
     * when {@code stackOldest} is empty.
     * <p>
     * Time Complexity: Amortized O(1) per add/remove/peek; O(N) worst-case during shift.
     * Space Complexity: O(N).
     */
    public static class MyQueue<T> {
        private final Deque<T> stackNewest = new ArrayDeque<>();
        private final Deque<T> stackOldest = new ArrayDeque<>();

        public int size() {
            return stackNewest.size() + stackOldest.size();
        }

        public boolean isEmpty() {
            return size() == 0;
        }

        public void add(T value) {
            stackNewest.push(value);
        }

        public T peek() {
            shiftStacks();
            return stackOldest.peek();
        }

        public T remove() {
            shiftStacks();
            return stackOldest.pop();
        }

        private void shiftStacks() {
            if (stackOldest.isEmpty()) {
                while (!stackNewest.isEmpty()) {
                    stackOldest.push(stackNewest.pop());
                }
            }
        }
    }

    public static void main(String[] args) {
        MyQueue<Integer> q = new MyQueue<>();
        q.add(1);
        q.add(2);
        q.add(3);
        System.out.println("Peek: " + q.peek());     // 1
        System.out.println("Remove: " + q.remove()); // 1
        q.add(4);
        System.out.println("Remove: " + q.remove()); // 2
        System.out.println("Remove: " + q.remove()); // 3
        System.out.println("Remove: " + q.remove()); // 4
    }
}
