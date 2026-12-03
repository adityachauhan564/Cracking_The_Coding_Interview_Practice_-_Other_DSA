package ctci.ch03_stacks_queues;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * CTCI 3.5 — Sort Stack
 * <p>
 * Write a program to sort a stack such that the smallest items are on the top.
 * You can use an additional temporary stack, but you may not copy the elements into
 * any other data structure (such as an array).
 */
public class P05_SortStack {

    /**
     * Approach 1: Single Auxiliary Stack (Insertion Sort on Stack).
     * Builds a descending-sorted temporary stack, then pours it back onto {@code s}
     * so the smallest element ends up on top.
     * <p>
     * Time Complexity: O(N^2).
     * Space Complexity: O(N) for the temporary stack.
     */
    public static void sort(Deque<Integer> s) {
        Deque<Integer> r = new ArrayDeque<>();
        while (!s.isEmpty()) {
            int tmp = s.pop();
            while (!r.isEmpty() && r.peek() > tmp) {
                s.push(r.pop());
            }
            r.push(tmp);
        }

        while (!r.isEmpty()) {
            s.push(r.pop());
        }
    }

    public static void main(String[] args) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(5);
        stack.push(10);
        stack.push(1);
        stack.push(3);
        stack.push(7);

        sort(stack);
        System.out.print("Sorted (top to bottom): ");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop() + " ");
        }
        System.out.println();
    }
}
