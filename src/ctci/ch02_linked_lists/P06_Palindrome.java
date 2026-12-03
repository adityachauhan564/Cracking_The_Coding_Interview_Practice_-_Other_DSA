package ctci.ch02_linked_lists;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * CTCI 2.6 — Palindrome
 * <p>
 * Implement a function to check if a linked list is a palindrome.
 */
public class P06_Palindrome {

    /**
     * Approach 1: Reverse and Compare.
     * <p>
     * Time Complexity: O(N).
     * Space Complexity: O(N) for the reversed copy.
     */
    public static boolean isPalindromeReverse(LinkedListNode head) {
        LinkedListNode reversed = reverseAndClone(head);
        return isEqual(head, reversed);
    }

    private static LinkedListNode reverseAndClone(LinkedListNode node) {
        LinkedListNode head = null;
        while (node != null) {
            head = new LinkedListNode(node.data, head);
            node = node.next;
        }
        return head;
    }

    private static boolean isEqual(LinkedListNode one, LinkedListNode two) {
        while (one != null && two != null) {
            if (one.data != two.data) {
                return false;
            }
            one = one.next;
            two = two.next;
        }
        return one == null && two == null;
    }

    /**
     * Approach 2: Iterative Fast/Slow Runner + Stack.
     * Push first half onto a stack, skip middle if odd length, compare with second half.
     * <p>
     * Time Complexity: O(N).
     * Space Complexity: O(N) (half the elements on the stack).
     */
    public static boolean isPalindromeIterative(LinkedListNode head) {
        LinkedListNode fast = head;
        LinkedListNode slow = head;
        Deque<Integer> stack = new ArrayDeque<>();

        while (fast != null && fast.next != null) {
            stack.push(slow.data);
            slow = slow.next;
            fast = fast.next.next;
        }

        // Odd number of elements: skip the middle element
        if (fast != null) {
            slow = slow.next;
        }

        while (slow != null) {
            if (stack.pop() != slow.data) {
                return false;
            }
            slow = slow.next;
        }
        return true;
    }

    private static class Result {
        LinkedListNode node;
        boolean result;

        Result(LinkedListNode node, boolean result) {
            this.node = node;
            this.result = result;
        }
    }

    /**
     * Approach 3: Recursive comparison from outside in.
     * <p>
     * Time Complexity: O(N).
     * Space Complexity: O(N) due to recursion stack.
     */
    public static boolean isPalindromeRecursive(LinkedListNode head) {
        int length = LinkedListNode.length(head);
        return isPalindromeRecurse(head, length).result;
    }

    private static Result isPalindromeRecurse(LinkedListNode head, int length) {
        if (head == null || length <= 0) {
            return new Result(head, true);
        } else if (length == 1) {
            return new Result(head.next, true);
        }

        Result res = isPalindromeRecurse(head.next, length - 2);
        if (!res.result || res.node == null) {
            return res;
        }
        res.result = (head.data == res.node.data);
        res.node = res.node.next;
        return res;
    }

    public static void main(String[] args) {
        LinkedListNode pali = LinkedListNode.of(0, 1, 2, 1, 0);
        System.out.println("Reverse:   " + isPalindromeReverse(pali));
        System.out.println("Iterative: " + isPalindromeIterative(pali));
        System.out.println("Recursive: " + isPalindromeRecursive(pali));
    }
}
