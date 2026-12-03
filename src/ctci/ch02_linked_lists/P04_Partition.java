package ctci.ch02_linked_lists;

/**
 * CTCI 2.4 — Partition
 * <p>
 * Write code to partition a linked list around a value {@code x}, such that all nodes
 * less than {@code x} come before all nodes greater than or equal to {@code x}.
 */
public class P04_Partition {

    /**
     * Approach 1 (Stable): Build separate {@code before} and {@code after} lists and merge.
     * Preserves the relative order of elements within each partition.
     * <p>
     * Time Complexity: O(N).
     * Space Complexity: O(1) auxiliary space (reuses existing nodes).
     */
    public static LinkedListNode partitionStable(LinkedListNode node, int x) {
        LinkedListNode beforeStart = null;
        LinkedListNode beforeEnd = null;
        LinkedListNode afterStart = null;
        LinkedListNode afterEnd = null;

        while (node != null) {
            LinkedListNode next = node.next;
            node.next = null;
            if (node.data < x) {
                if (beforeStart == null) {
                    beforeStart = node;
                    beforeEnd = beforeStart;
                } else {
                    beforeEnd.next = node;
                    beforeEnd = node;
                }
            } else {
                if (afterStart == null) {
                    afterStart = node;
                    afterEnd = afterStart;
                } else {
                    afterEnd.next = node;
                    afterEnd = node;
                }
            }
            node = next;
        }

        if (beforeStart == null) {
            return afterStart;
        }
        beforeEnd.next = afterStart;
        return beforeStart;
    }

    /**
     * Approach 2 (Head/Tail Growth): Prepend smaller nodes to head, append others to tail.
     * <p>
     * Time Complexity: O(N).
     * Space Complexity: O(1).
     */
    public static LinkedListNode partitionHeadTail(LinkedListNode node, int x) {
        if (node == null) {
            return null;
        }
        LinkedListNode head = node;
        LinkedListNode tail = node;

        while (node != null) {
            LinkedListNode next = node.next;
            if (node.data < x) {
                node.next = head;
                head = node;
            } else {
                tail.next = node;
                tail = node;
            }
            node = next;
        }
        tail.next = null;
        return head;
    }

    public static void main(String[] args) {
        LinkedListNode list1 = LinkedListNode.of(3, 5, 8, 5, 10, 2, 1);
        System.out.println("Stable (x=5):    " + LinkedListNode.toList(partitionStable(list1, 5)));

        LinkedListNode list2 = LinkedListNode.of(3, 5, 8, 5, 10, 2, 1);
        System.out.println("Head/Tail (x=5): " + LinkedListNode.toList(partitionHeadTail(list2, 5)));
    }
}
