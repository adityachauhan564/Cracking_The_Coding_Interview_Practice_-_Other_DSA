package ctci.ch02_linked_lists;

/**
 * CTCI 2.2 — Return Kth to Last
 * <p>
 * Implement an algorithm to find the kth to last element of a singly linked list.
 * Here, k = 1 returns the last element, k = 2 returns the second-to-last, etc.
 */
public class P02_ReturnKthToLast {

    private static class Index {
        int value = 0;
    }

    /**
     * Approach 1: Recursive traversal with a mutable counter wrapper.
     * <p>
     * Time Complexity: O(N).
     * Space Complexity: O(N) due to recursion call stack.
     */
    public static LinkedListNode kthToLastRecursive(LinkedListNode head, int k) {
        if (k <= 0) {
            return null;
        }
        return kthToLastHelper(head, k, new Index());
    }

    private static LinkedListNode kthToLastHelper(LinkedListNode head, int k, Index idx) {
        if (head == null) {
            return null;
        }
        LinkedListNode node = kthToLastHelper(head.next, k, idx);
        idx.value++;
        if (idx.value == k) {
            return head;
        }
        return node;
    }

    /**
     * Approach 2 (Optimal): Iterative Two-Pointer (Runner) technique.
     * Advance {@code p1} by {@code k} steps, then move {@code p1} and {@code p2} together.
     * <p>
     * Time Complexity: O(N).
     * Space Complexity: O(1).
     */
    public static LinkedListNode kthToLastIterative(LinkedListNode head, int k) {
        if (head == null || k <= 0) {
            return null;
        }
        LinkedListNode p1 = head;
        LinkedListNode p2 = head;

        for (int i = 0; i < k; i++) {
            if (p1 == null) {
                return null; // Out of bounds
            }
            p1 = p1.next;
        }

        while (p1 != null) {
            p1 = p1.next;
            p2 = p2.next;
        }
        return p2;
    }

    public static void main(String[] args) {
        LinkedListNode head = LinkedListNode.of(10, 20, 30, 40, 50);
        System.out.println("Recursive (k=2): " + kthToLastRecursive(head, 2).data);
        System.out.println("Iterative (k=2): " + kthToLastIterative(head, 2).data);
    }
}
