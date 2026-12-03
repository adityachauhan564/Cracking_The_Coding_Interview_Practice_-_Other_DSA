package ctci.ch02_linked_lists;

import java.util.ArrayList;
import java.util.List;

/**
 * Shared singly-linked list node and helper utilities for CTCI Chapter 2.
 */
public class LinkedListNode {
    public int data;
    public LinkedListNode next;

    public LinkedListNode(int data) {
        this.data = data;
    }

    public LinkedListNode(int data, LinkedListNode next) {
        this.data = data;
        this.next = next;
    }

    /** Builds a linked list from varargs integers; returns null if empty. */
    public static LinkedListNode of(int... values) {
        if (values == null || values.length == 0) {
            return null;
        }
        LinkedListNode dummy = new LinkedListNode(0);
        LinkedListNode curr = dummy;
        for (int v : values) {
            curr.next = new LinkedListNode(v);
            curr = curr.next;
        }
        return dummy.next;
    }

    /** Converts a linked list to a {@link List} for easy assertions and printing. */
    public static List<Integer> toList(LinkedListNode head) {
        List<Integer> result = new ArrayList<>();
        LinkedListNode curr = head;
        while (curr != null) {
            result.add(curr.data);
            curr = curr.next;
        }
        return result;
    }

    /** Returns the number of nodes in the list. */
    public static int length(LinkedListNode head) {
        int len = 0;
        LinkedListNode curr = head;
        while (curr != null) {
            len++;
            curr = curr.next;
        }
        return len;
    }

    /** Returns the tail node and length in a single pass. */
    public static TailAndSize getTailAndSize(LinkedListNode head) {
        if (head == null) {
            return new TailAndSize(null, 0);
        }
        int size = 1;
        LinkedListNode curr = head;
        while (curr.next != null) {
            size++;
            curr = curr.next;
        }
        return new TailAndSize(curr, size);
    }

    public record TailAndSize(LinkedListNode tail, int size) {}
}
