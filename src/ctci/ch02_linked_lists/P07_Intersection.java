package ctci.ch02_linked_lists;

import java.util.HashSet;
import java.util.Set;

/**
 * CTCI 2.7 — Intersection
 * <p>
 * Given two (singly) linked lists, determine if the two lists intersect. Return the
 * intersecting node. Note that intersection is defined based on reference, not value.
 */
public class P07_Intersection {

    /**
     * Approach 1: HashSet of visited node references from list1.
     * <p>
     * Time Complexity: O(A + B).
     * Space Complexity: O(A).
     */
    public static LinkedListNode findIntersectionWithSet(LinkedListNode list1, LinkedListNode list2) {
        Set<LinkedListNode> visited = new HashSet<>();
        for (LinkedListNode curr = list1; curr != null; curr = curr.next) {
            visited.add(curr);
        }
        for (LinkedListNode curr = list2; curr != null; curr = curr.next) {
            if (visited.contains(curr)) {
                return curr;
            }
        }
        return null;
    }

    /**
     * Approach 2 (Optimal): Compare tails & lengths, then advance the longer list by |A - B|.
     * <p>
     * Time Complexity: O(A + B).
     * Space Complexity: O(1).
     */
    public static LinkedListNode findIntersectionOptimal(LinkedListNode list1, LinkedListNode list2) {
        if (list1 == null || list2 == null) {
            return null;
        }

        LinkedListNode.TailAndSize res1 = LinkedListNode.getTailAndSize(list1);
        LinkedListNode.TailAndSize res2 = LinkedListNode.getTailAndSize(list2);

        if (res1.tail() != res2.tail()) {
            return null;
        }

        LinkedListNode shorter = res1.size() < res2.size() ? list1 : list2;
        LinkedListNode longer = res1.size() < res2.size() ? list2 : list1;

        longer = advanceBy(longer, Math.abs(res1.size() - res2.size()));

        while (shorter != longer) {
            shorter = shorter.next;
            longer = longer.next;
        }
        return longer;
    }

    private static LinkedListNode advanceBy(LinkedListNode node, int k) {
        LinkedListNode curr = node;
        while (k > 0 && curr != null) {
            curr = curr.next;
            k--;
        }
        return curr;
    }

    public static void main(String[] args) {
        LinkedListNode shared = LinkedListNode.of(7, 2, 1);
        LinkedListNode list1 = new LinkedListNode(3, new LinkedListNode(1, new LinkedListNode(5, new LinkedListNode(9, shared))));
        LinkedListNode list2 = new LinkedListNode(4, new LinkedListNode(6, shared));

        System.out.println("HashSet: " + findIntersectionWithSet(list1, list2).data);
        System.out.println("Optimal: " + findIntersectionOptimal(list1, list2).data);
    }
}
