package ctci.ch02_linked_lists;

import java.util.HashSet;
import java.util.Set;

/**
 * CTCI 2.1 — Remove Dups
 * <p>
 * Write code to remove duplicates from an unsorted linked list.
 * Follow up: How would you solve this problem if a temporary buffer is not allowed?
 */
public class P01_RemoveDups {

    /**
     * Approach 1 (Optimal Time): HashSet buffer to track seen values.
     * <p>
     * Time Complexity: O(N) where N is the number of nodes.
     * Space Complexity: O(N) for the HashSet.
     */
    public static void removeDupsWithBuffer(LinkedListNode head) {
        Set<Integer> seen = new HashSet<>();
        LinkedListNode prev = null;
        LinkedListNode curr = head;

        while (curr != null) {
            if (seen.contains(curr.data)) {
                prev.next = curr.next;
            } else {
                seen.add(curr.data);
                prev = curr;
            }
            curr = curr.next;
        }
    }

    /**
     * Approach 2 (Follow-up — No Buffer): Runner pointer checks all subsequent nodes.
     * <p>
     * Time Complexity: O(N^2).
     * Space Complexity: O(1).
     */
    public static void removeDupsNoBuffer(LinkedListNode head) {
        LinkedListNode current = head;
        while (current != null) {
            LinkedListNode runner = current;
            while (runner.next != null) {
                if (runner.next.data == current.data) {
                    runner.next = runner.next.next;
                } else {
                    runner = runner.next;
                }
            }
            current = current.next;
        }
    }

    public static void main(String[] args) {
        LinkedListNode list1 = LinkedListNode.of(1, 2, 3, 2, 1, 4, 3);
        removeDupsWithBuffer(list1);
        System.out.println("With Buffer: " + LinkedListNode.toList(list1));

        LinkedListNode list2 = LinkedListNode.of(1, 2, 3, 2, 1, 4, 3);
        removeDupsNoBuffer(list2);
        System.out.println("No Buffer:   " + LinkedListNode.toList(list2));
    }
}
