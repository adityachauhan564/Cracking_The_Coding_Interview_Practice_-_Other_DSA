package ctci.ch02_linked_lists;

/**
 * CTCI 2.5 — Sum Lists
 * <p>
 * You have two numbers represented by a linked list, where each node contains a single digit.
 * Part A: Digits are stored in reverse order (1's digit at the head).
 * Part B (Follow-up): Digits are stored in forward order.
 */
public class P05_SumLists {

    /**
     * Part A — Approach 1: Iterative addition for reverse-order lists.
     * <p>
     * Time Complexity: O(max(A, B)).
     * Space Complexity: O(max(A, B)) for the result list.
     */
    public static LinkedListNode addReverseIterative(LinkedListNode l1, LinkedListNode l2) {
        LinkedListNode dummy = new LinkedListNode(0);
        LinkedListNode curr = dummy;
        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;
            if (l1 != null) {
                sum += l1.data;
                l1 = l1.next;
            }
            if (l2 != null) {
                sum += l2.data;
                l2 = l2.next;
            }
            curr.next = new LinkedListNode(sum % 10);
            curr = curr.next;
            carry = sum / 10;
        }
        return dummy.next;
    }

    /**
     * Part A — Approach 2: Recursive addition for reverse-order lists.
     * <p>
     * Time Complexity: O(max(A, B)).
     * Space Complexity: O(max(A, B)).
     */
    public static LinkedListNode addReverseRecursive(LinkedListNode l1, LinkedListNode l2) {
        return addReverseHelper(l1, l2, 0);
    }

    private static LinkedListNode addReverseHelper(LinkedListNode l1, LinkedListNode l2, int carry) {
        if (l1 == null && l2 == null && carry == 0) {
            return null;
        }
        int value = carry;
        if (l1 != null) {
            value += l1.data;
        }
        if (l2 != null) {
            value += l2.data;
        }
        LinkedListNode result = new LinkedListNode(value % 10);
        if (l1 != null || l2 != null) {
            result.next = addReverseHelper(
                    l1 == null ? null : l1.next,
                    l2 == null ? null : l2.next,
                    value / 10
            );
        }
        return result;
    }

    private static class PartialSum {
        LinkedListNode sum = null;
        int carry = 0;
    }

    /**
     * Part B (Follow-up) — Forward-order recursive addition with zero-padding.
     * <p>
     * Time Complexity: O(max(A, B)).
     * Space Complexity: O(max(A, B)).
     */
    public static LinkedListNode addForwardRecursive(LinkedListNode l1, LinkedListNode l2) {
        int len1 = LinkedListNode.length(l1);
        int len2 = LinkedListNode.length(l2);

        if (len1 < len2) {
            l1 = padList(l1, len2 - len1);
        } else if (len2 < len1) {
            l2 = padList(l2, len1 - len2);
        }

        PartialSum sum = addForwardHelper(l1, l2);
        if (sum.carry == 0) {
            return sum.sum;
        }
        return insertBefore(sum.sum, sum.carry);
    }

    private static PartialSum addForwardHelper(LinkedListNode l1, LinkedListNode l2) {
        if (l1 == null && l2 == null) {
            return new PartialSum();
        }
        PartialSum sum = addForwardHelper(l1.next, l2.next);
        int val = sum.carry + l1.data + l2.data;
        sum.sum = insertBefore(sum.sum, val % 10);
        sum.carry = val / 10;
        return sum;
    }

    private static LinkedListNode padList(LinkedListNode l, int padding) {
        LinkedListNode head = l;
        for (int i = 0; i < padding; i++) {
            head = insertBefore(head, 0);
        }
        return head;
    }

    private static LinkedListNode insertBefore(LinkedListNode list, int data) {
        return new LinkedListNode(data, list);
    }

    public static void main(String[] args) {
        // 617 + 295 = 912
        LinkedListNode rev1 = LinkedListNode.of(7, 1, 6);
        LinkedListNode rev2 = LinkedListNode.of(5, 9, 2);
        System.out.println("Reverse Iterative: " + LinkedListNode.toList(addReverseIterative(rev1, rev2)));
        System.out.println("Reverse Recursive: " + LinkedListNode.toList(addReverseRecursive(rev1, rev2)));

        LinkedListNode fwd1 = LinkedListNode.of(6, 1, 7);
        LinkedListNode fwd2 = LinkedListNode.of(2, 9, 5);
        System.out.println("Forward Recursive: " + LinkedListNode.toList(addForwardRecursive(fwd1, fwd2)));
    }
}
