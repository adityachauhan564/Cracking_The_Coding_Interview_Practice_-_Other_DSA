package ctci.ch02_linked_lists;

import java.util.HashSet;
import java.util.Set;

/**
 * CTCI 2.8 — Loop Detection
 * <p>
 * Given a circular linked list, implement an algorithm that returns the node at the
 * beginning of the loop (or {@code null} if there is no loop).
 */
public class P08_LoopDetection {

    /**
     * Approach 1: HashSet of visited node references.
     * <p>
     * Time Complexity: O(N).
     * Space Complexity: O(N).
     */
    public static LinkedListNode findBeginningWithSet(LinkedListNode head) {
        Set<LinkedListNode> visited = new HashSet<>();
        LinkedListNode curr = head;
        while (curr != null) {
            if (!visited.add(curr)) {
                return curr;
            }
            curr = curr.next;
        }
        return null;
    }

    /**
     * Approach 2 (Optimal): Floyd's Cycle Detection (Fast/Slow Pointers).
     * <p>
     * Time Complexity: O(N).
     * Space Complexity: O(1).
     */
    public static LinkedListNode findBeginningFloyd(LinkedListNode head) {
        LinkedListNode slow = head;
        LinkedListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                break;
            }
        }

        if (fast == null || fast.next == null) {
            return null;
        }

        slow = head;
        while (slow != fast) {
            slow = slow.next;
            fast = fast.next;
        }
        return fast;
    }

    public static void main(String[] args) {
        LinkedListNode n1 = new LinkedListNode(1);
        LinkedListNode n2 = new LinkedListNode(2);
        LinkedListNode n3 = new LinkedListNode(3);
        LinkedListNode n4 = new LinkedListNode(4);
        LinkedListNode n5 = new LinkedListNode(5);
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        n5.next = n3; // loop starts at 3

        System.out.println("HashSet: " + findBeginningWithSet(n1).data);
        System.out.println("Floyd:   " + findBeginningFloyd(n1).data);
    }
}
