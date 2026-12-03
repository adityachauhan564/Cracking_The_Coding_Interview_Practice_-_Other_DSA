package ctci.ch03_stacks_queues;

import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.List;

/**
 * CTCI 3.3 — Stack of Plates
 * <p>
 * Implement a data structure {@code SetOfStacks} that mimics a stack of plates:
 * it starts a new stack when the previous one exceeds capacity.
 * Follow up: Implement {@code popAt(int index)} which performs a pop operation on a specific sub-stack.
 */
public class P03_StackOfPlates {

    public static class SetOfStacks {
        private final List<BoundedStack> stacks = new ArrayList<>();
        private final int capacity;

        public SetOfStacks(int capacity) {
            if (capacity <= 0) {
                throw new IllegalArgumentException("Capacity must be positive");
            }
            this.capacity = capacity;
        }

        public void push(int v) {
            BoundedStack last = getLastStack();
            if (last != null && !last.isFull()) {
                last.push(v);
            } else {
                BoundedStack stack = new BoundedStack(capacity);
                stack.push(v);
                stacks.add(stack);
            }
        }

        public int pop() {
            BoundedStack last = getLastStack();
            if (last == null) {
                throw new EmptyStackException();
            }
            int v = last.pop();
            if (last.isEmpty()) {
                stacks.remove(stacks.size() - 1);
            }
            return v;
        }

        /**
         * Follow-up: Pops from a specific sub-stack and rolls over elements
         * from subsequent stacks to keep every sub-stack at full capacity.
         */
        public int popAt(int index) {
            if (index < 0 || index >= stacks.size()) {
                throw new IndexOutOfBoundsException("Invalid stack index: " + index);
            }
            return leftShift(index, true);
        }

        private int leftShift(int index, boolean removeTop) {
            BoundedStack stack = stacks.get(index);
            int removedItem = removeTop ? stack.pop() : stack.removeBottom();
            if (stack.isEmpty()) {
                stacks.remove(index);
            } else if (stacks.size() > index + 1) {
                int v = leftShift(index + 1, false);
                stack.push(v);
            }
            return removedItem;
        }

        public boolean isEmpty() {
            BoundedStack last = getLastStack();
            return last == null || last.isEmpty();
        }

        public int stackCount() {
            return stacks.size();
        }

        private BoundedStack getLastStack() {
            return stacks.isEmpty() ? null : stacks.get(stacks.size() - 1);
        }
    }

    private static class BoundedStack {
        private final int capacity;
        private Node top;
        private Node bottom;
        private int size = 0;

        private static class Node {
            int value;
            Node above;
            Node below;

            Node(int value) {
                this.value = value;
            }
        }

        BoundedStack(int capacity) {
            this.capacity = capacity;
        }

        boolean isFull() {
            return size == capacity;
        }

        boolean isEmpty() {
            return size == 0;
        }

        void push(int v) {
            if (size >= capacity) {
                throw new IllegalStateException("Stack is full");
            }
            size++;
            Node n = new Node(v);
            if (size == 1) {
                bottom = n;
            }
            if (top != null) {
                top.above = n;
                n.below = top;
            }
            top = n;
        }

        int pop() {
            if (top == null) {
                throw new EmptyStackException();
            }
            Node t = top;
            top = top.below;
            if (top != null) {
                top.above = null;
            } else {
                bottom = null;
            }
            size--;
            return t.value;
        }

        int removeBottom() {
            Node b = bottom;
            bottom = bottom.above;
            if (bottom != null) {
                bottom.below = null;
            } else {
                top = null;
            }
            size--;
            return b.value;
        }
    }

    public static void main(String[] args) {
        SetOfStacks set = new SetOfStacks(2);
        for (int i = 1; i <= 5; i++) {
            set.push(i);
        }
        System.out.println("Stack count: " + set.stackCount()); // 3
        System.out.println("popAt(0): " + set.popAt(0));       // 2
        System.out.println("pop(): " + set.pop());             // 5
    }
}
