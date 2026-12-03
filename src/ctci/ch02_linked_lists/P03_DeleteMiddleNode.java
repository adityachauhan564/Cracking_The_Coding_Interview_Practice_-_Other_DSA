package ctci.ch02_linked_lists;

/**
 * CTCI 2.3 — Delete Middle Node
 * <p>
 * Implement an algorithm to delete a node in the middle (i.e., any node but the first
 * and last node, not necessarily the exact middle) of a singly linked list, given only
 * access to that node.
 */
public class P03_DeleteMiddleNode {

    /**
     * Optimal In-Place Copy & Skip:
     * Copy data from {@code node.next} into {@code node} and bypass {@code node.next}.
     * Cannot delete the last node using this technique.
     * <p>
     * Time Complexity: O(1).
     * Space Complexity: O(1).
     *
     * @return true if deletion succeeded, false if {@code node} is null or the tail.
     */
    public static boolean deleteNode(LinkedListNode node) {
        if (node == null || node.next == null) {
            return false;
        }
        LinkedListNode next = node.next;
        node.data = next.data;
        node.next = next.next;
        return true;
    }

    public static void main(String[] args) {
        LinkedListNode head = LinkedListNode.of(1, 2, 3, 4, 5);
        LinkedListNode middle = head.next.next; // node 3
        deleteNode(middle);
        System.out.println("After deleting 3: " + LinkedListNode.toList(head));
    }
}
