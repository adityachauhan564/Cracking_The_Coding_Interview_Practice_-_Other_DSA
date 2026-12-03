package ctci.ch03_stacks_queues;

import java.util.EmptyStackException;

/**
 * CTCI 3.1 — Three in One
 * <p>
 * Describe how you could use a single array to implement three stacks.
 */
public class P01_ThreeInOne {

    /**
     * Approach 1: Fixed Division.
     * Divides the backing array into 3 equal fixed-capacity partitions.
     * <p>
     * Time Complexity: O(1) for push, pop, peek, isEmpty, isFull.
     * Space Complexity: O(N) where N = 3 * stackCapacity.
     */
    public static class FixedMultiStack {
        private static final int NUM_STACKS = 3;
        private final int stackCapacity;
        private final int[] values;
        private final int[] sizes;

        public FixedMultiStack(int stackSize) {
            this.stackCapacity = stackSize;
            this.values = new int[stackSize * NUM_STACKS];
            this.sizes = new int[NUM_STACKS];
        }

        public void push(int stackNum, int value) {
            if (isFull(stackNum)) {
                throw new IllegalStateException("Stack " + stackNum + " is full");
            }
            sizes[stackNum]++;
            values[indexOfTop(stackNum)] = value;
        }

        public int pop(int stackNum) {
            if (isEmpty(stackNum)) {
                throw new EmptyStackException();
            }
            int topIndex = indexOfTop(stackNum);
            int value = values[topIndex];
            values[topIndex] = 0;
            sizes[stackNum]--;
            return value;
        }

        public int peek(int stackNum) {
            if (isEmpty(stackNum)) {
                throw new EmptyStackException();
            }
            return values[indexOfTop(stackNum)];
        }

        public boolean isEmpty(int stackNum) {
            return sizes[stackNum] == 0;
        }

        public boolean isFull(int stackNum) {
            return sizes[stackNum] == stackCapacity;
        }

        private int indexOfTop(int stackNum) {
            int offset = stackNum * stackCapacity;
            return offset + sizes[stackNum] - 1;
        }
    }

    /**
     * Approach 2: Flexible Division with Circular Array Shifting.
     * Allows stacks to grow dynamically by shifting adjacent stacks when needed.
     * <p>
     * Time Complexity: O(1) amortized push (O(N) worst-case when shifting), O(1) pop/peek.
     * Space Complexity: O(N).
     */
    public static class FlexibleMultiStack {
        private class StackInfo {
            int start;
            int size;
            int capacity;

            StackInfo(int start, int capacity) {
                this.start = start;
                this.capacity = capacity;
            }

            boolean isWithinStackCapacity(int index) {
                if (index < 0 || index >= values.length) {
                    return false;
                }
                int contiguousIndex = index < start ? index + values.length : index;
                int end = start + capacity;
                return start <= contiguousIndex && contiguousIndex < end;
            }

            int lastCapacityIndex() {
                return adjustIndex(start + capacity - 1);
            }

            int lastElementIndex() {
                return adjustIndex(start + size - 1);
            }

            boolean isFull() {
                return size == capacity;
            }

            boolean isEmpty() {
                return size == 0;
            }
        }

        private final StackInfo[] info;
        private final int[] values;

        public FlexibleMultiStack(int numberOfStacks, int defaultSize) {
            info = new StackInfo[numberOfStacks];
            for (int i = 0; i < numberOfStacks; i++) {
                info[i] = new StackInfo(defaultSize * i, defaultSize);
            }
            values = new int[numberOfStacks * defaultSize];
        }

        public void push(int stackNum, int value) {
            if (allStacksAreFull()) {
                throw new IllegalStateException("All stacks are full");
            }
            StackInfo stack = info[stackNum];
            if (stack.isFull()) {
                expand(stackNum);
            }
            stack.size++;
            values[stack.lastElementIndex()] = value;
        }

        public int pop(int stackNum) {
            StackInfo stack = info[stackNum];
            if (stack.isEmpty()) {
                throw new EmptyStackException();
            }
            int value = values[stack.lastElementIndex()];
            values[stack.lastElementIndex()] = 0;
            stack.size--;
            return value;
        }

        public int peek(int stackNum) {
            StackInfo stack = info[stackNum];
            if (stack.isEmpty()) {
                throw new EmptyStackException();
            }
            return values[stack.lastElementIndex()];
        }

        public boolean isEmpty(int stackNum) {
            return info[stackNum].isEmpty();
        }

        private boolean allStacksAreFull() {
            return numberOfElements() == values.length;
        }

        private int numberOfElements() {
            int size = 0;
            for (StackInfo sd : info) {
                size += sd.size;
            }
            return size;
        }

        private void expand(int stackNum) {
            shift((stackNum + 1) % info.length);
            info[stackNum].capacity++;
        }

        private void shift(int stackNum) {
            StackInfo stack = info[stackNum];
            if (stack.size >= stack.capacity) {
                int nextStack = (stackNum + 1) % info.length;
                shift(nextStack);
                stack.capacity++;
            }
            int index = stack.lastCapacityIndex();
            while (stack.isWithinStackCapacity(index)) {
                values[index] = values[previousIndex(index)];
                index = previousIndex(index);
            }
            values[stack.start] = 0;
            stack.start = nextIndex(stack.start);
            stack.capacity--;
        }

        private int adjustIndex(int index) {
            int max = values.length;
            return ((index % max) + max) % max;
        }

        private int nextIndex(int index) {
            return adjustIndex(index + 1);
        }

        private int previousIndex(int index) {
            return adjustIndex(index - 1);
        }
    }

    public static void main(String[] args) {
        FixedMultiStack fixed = new FixedMultiStack(3);
        fixed.push(0, 10);
        fixed.push(1, 20);
        fixed.push(2, 30);
        System.out.println("Fixed peaks: " + fixed.peek(0) + ", " + fixed.peek(1) + ", " + fixed.peek(2));

        FlexibleMultiStack flex = new FlexibleMultiStack(3, 2);
        flex.push(0, 1);
        flex.push(0, 2);
        flex.push(0, 3); // triggers shift into stack 1
        System.out.println("Flexible stack 0 pop: " + flex.pop(0));
    }
}
