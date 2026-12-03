import ctci.ch01_arrays_strings.P03_URLify;
import ctci.ch01_arrays_strings.P04_PalindromePermutation;
import ctci.ch01_arrays_strings.P05_OneAway;
import ctci.ch01_arrays_strings.P06_StringCompression;
import ctci.ch01_arrays_strings.P09_StringRotation;
import ctci.ch02_linked_lists.LinkedListNode;
import ctci.ch02_linked_lists.P01_RemoveDups;
import ctci.ch02_linked_lists.P02_ReturnKthToLast;
import ctci.ch02_linked_lists.P03_DeleteMiddleNode;
import ctci.ch02_linked_lists.P04_Partition;
import ctci.ch02_linked_lists.P05_SumLists;
import ctci.ch02_linked_lists.P06_Palindrome;
import ctci.ch02_linked_lists.P07_Intersection;
import ctci.ch02_linked_lists.P08_LoopDetection;
import ctci.ch03_stacks_queues.P01_ThreeInOne.FixedMultiStack;
import ctci.ch03_stacks_queues.P01_ThreeInOne.FlexibleMultiStack;
import ctci.ch03_stacks_queues.P02_StackMin.StackWithMinStack;
import ctci.ch03_stacks_queues.P02_StackMin.StackWithNodeMin;
import ctci.ch03_stacks_queues.P03_StackOfPlates.SetOfStacks;
import ctci.ch03_stacks_queues.P04_QueueViaStacks.MyQueue;
import ctci.ch03_stacks_queues.P05_SortStack;
import ctci.ch03_stacks_queues.P06_AnimalShelter.AnimalQueue;
import ctci.ch03_stacks_queues.P06_AnimalShelter.Cat;
import ctci.ch03_stacks_queues.P06_AnimalShelter.Dog;
import dsa.arrays_hashing_sliding_window.LongestSubstringWithoutRepeatingChar;
import dsa.arrays_hashing_sliding_window.SubarraySumEqualsK;
import java_core.streams.DuplicateTransactionCompositeKey;
import java_core.streams.DuplicateTransactionCompositeKey.Transaction;
import java_core.streams.HighestPaidEmployeePerDepartment;
import java_core.streams.HighestPaidEmployeePerDepartment.Employee;
import java_core.streams.TopKFrequentElements;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Lightweight standalone test runner verifying all approaches and edge cases
 * without requiring external test dependencies.
 */
public class AllTests {

    private static int passed = 0;
    private static int failed = 0;

    private static void assertEquals(Object expected, Object actual, String testName) {
        if (Objects.equals(expected, actual)) {
            passed++;
        } else {
            failed++;
            System.err.printf("FAIL [%s]: expected <%s> but got <%s>%n", testName, expected, actual);
        }
    }

    public static void main(String[] args) {
        testURLify();
        testPalindromePermutation();
        testOneAway();
        testStringCompression();
        testStringRotation();
        testChapter02LinkedLists();
        testChapter03StacksAndQueues();
        testHighestPaidEmployeePerDepartment();
        testDuplicateTransactionCompositeKey();
        testTopKFrequentElements();
        testSubarraySumEqualsK();
        testLongestSubstringWithoutRepeatingChar();

        System.out.printf("Tests completed: %d passed, %d failed.%n", passed, failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void testURLify() {
        String input = "Mr John Smith    ";
        int trueLength = 13;
        assertEquals("Mr%20John%20Smith",
                P03_URLify.replaceSpacesExtraSpace(input, trueLength),
                "URLify.extraSpace");

        char[] chars = input.toCharArray();
        P03_URLify.replaceSpacesInPlace(chars, trueLength);
        assertEquals("Mr%20John%20Smith", new String(chars), "URLify.inPlace");

        String noSpaces = "hello";
        char[] noSpaceChars = noSpaces.toCharArray();
        P03_URLify.replaceSpacesInPlace(noSpaceChars, 5);
        assertEquals("hello", new String(noSpaceChars), "URLify.noSpaces");
    }

    private static void testPalindromePermutation() {
        String[] trueCases = {"tact coa", "Rats live on no evil star", "a", ""};
        String[] falseCases = {"abc", "tact coab", "palindrome"};

        for (String s : trueCases) {
            assertEquals(true, P04_PalindromePermutation.isPermutationOfPalindromeTwoPass(s), "PalPerm.twoPass: " + s);
            assertEquals(true, P04_PalindromePermutation.isPermutationOfPalindromeSinglePass(s), "PalPerm.singlePass: " + s);
            assertEquals(true, P04_PalindromePermutation.isPermutationOfPalindromeBitVector(s), "PalPerm.bitVector: " + s);
        }
        for (String s : falseCases) {
            assertEquals(false, P04_PalindromePermutation.isPermutationOfPalindromeTwoPass(s), "PalPerm.twoPass: " + s);
            assertEquals(false, P04_PalindromePermutation.isPermutationOfPalindromeSinglePass(s), "PalPerm.singlePass: " + s);
            assertEquals(false, P04_PalindromePermutation.isPermutationOfPalindromeBitVector(s), "PalPerm.bitVector: " + s);
        }
    }

    private static void testOneAway() {
        Object[][] cases = {
                {"pale", "ple", true},
                {"pales", "pale", true},
                {"pale", "bale", true},
                {"pale", "pale", true},
                {"paleb", "ple", false},
                {"pale", "bake", false},
                {"", "a", true},
                {"", "ab", false}
        };

        for (Object[] c : cases) {
            String a = (String) c[0];
            String b = (String) c[1];
            boolean expected = (boolean) c[2];
            assertEquals(expected, P05_OneAway.isOneEditAwaySeparate(a, b), "OneAway.separate: " + a + "," + b);
            assertEquals(expected, P05_OneAway.isOneEditAway(a, b), "OneAway.merged: " + a + "," + b);
        }
    }

    private static void testStringCompression() {
        String[][] cases = {
                {"aabcccccaaa", "a2b1c5a3"},
                {"abcd", "abcd"},
                {"aabb", "aabb"},
                {"", ""},
                {"a", "a"}
        };

        for (String[] c : cases) {
            assertEquals(c[1], P06_StringCompression.compress(c[0]), "Compression.sb: " + c[0]);
            assertEquals(c[1], P06_StringCompression.compressWithPreCheck(c[0]), "Compression.preCheck: " + c[0]);
        }
    }

    private static void testHighestPaidEmployeePerDepartment() {
        List<Employee> employees = List.of(
                new Employee("Eng", "Asha", 90000),
                new Employee("Eng", "Bob", 75000),
                new Employee("Sales", "Diana", 55000),
                new Employee("Sales", "Eve", 45000),
                new Employee("HR", "Fosos", 30000)
        );

        Map<String, String> grouped = HighestPaidEmployeePerDepartment.findHighestPaidGroupingBy(employees);
        assertEquals("Asha(90000)", grouped.get("Eng"), "Streams.groupingBy.Eng");
        assertEquals("Diana(55000)", grouped.get("Sales"), "Streams.groupingBy.Sales");
        assertEquals("Fosos(30000)", grouped.get("HR"), "Streams.groupingBy.HR");

        Map<String, Employee> toMap = HighestPaidEmployeePerDepartment.findHighestPaidToMap(employees);
        assertEquals("Asha", toMap.get("Eng").name(), "Streams.toMap.Eng");
        assertEquals("Diana", toMap.get("Sales").name(), "Streams.toMap.Sales");
        assertEquals("Fosos", toMap.get("HR").name(), "Streams.toMap.HR");
    }

    private static void testStringRotation() {
        Object[][] cases = {
                {"apple", "pleap", true},
                {"waterbottle", "erbottlewat", true},
                {"camera", "macera", false},
                {"abc", "abcd", false},
                {"", "", false}
        };
        for (Object[] c : cases) {
            String s1 = (String) c[0];
            String s2 = (String) c[1];
            boolean expected = (boolean) c[2];
            assertEquals(expected, P09_StringRotation.isRotationBruteForce(s1, s2), "Rotation.brute: " + s1 + "," + s2);
            assertEquals(expected, P09_StringRotation.isRotation(s1, s2), "Rotation.optimal: " + s1 + "," + s2);
        }
    }

    private static void testDuplicateTransactionCompositeKey() {
        List<Transaction> txns = List.of(
                new Transaction("A1", "R1", 100),
                new Transaction("A1", "R1", 200),
                new Transaction("A2", "R2", 150)
        );
        Set<Transaction> expected = Set.of(
                new Transaction("A1", "R1", 200),
                new Transaction("A2", "R2", 150)
        );

        Collection<Transaction> strKey = DuplicateTransactionCompositeKey.deduplicateWithStringKey(txns);
        Collection<Transaction> recKey = DuplicateTransactionCompositeKey.deduplicateWithRecordKey(txns);
        assertEquals(expected, new HashSet<>(strKey), "Dedup.stringKey");
        assertEquals(expected, new HashSet<>(recKey), "Dedup.recordKey");
    }

    private static void testTopKFrequentElements() {
        String[] words = {"pay", "upi", "pay", "wallet", "pay", "upi"};
        Set<String> expected = Set.of("pay", "upi");

        assertEquals(expected, new HashSet<>(TopKFrequentElements.topKFrequentMinHeap(words, 2)), "TopK.minHeap");
        assertEquals(expected, new HashSet<>(TopKFrequentElements.topKFrequentStreamSort(words, 2)), "TopK.streamSort");
    }

    private static void testChapter02LinkedLists() {
        // 2.1 Remove Dups
        LinkedListNode d1 = LinkedListNode.of(1, 2, 3, 2, 1, 4, 3);
        P01_RemoveDups.removeDupsWithBuffer(d1);
        assertEquals(List.of(1, 2, 3, 4), LinkedListNode.toList(d1), "Ch02.P01.buffer");

        LinkedListNode d2 = LinkedListNode.of(1, 2, 3, 2, 1, 4, 3);
        P01_RemoveDups.removeDupsNoBuffer(d2);
        assertEquals(List.of(1, 2, 3, 4), LinkedListNode.toList(d2), "Ch02.P01.noBuffer");

        // 2.2 Kth to Last
        LinkedListNode kList = LinkedListNode.of(10, 20, 30, 40, 50);
        assertEquals(40, P02_ReturnKthToLast.kthToLastRecursive(kList, 2).data, "Ch02.P02.recursive");
        assertEquals(40, P02_ReturnKthToLast.kthToLastIterative(kList, 2).data, "Ch02.P02.iterative");
        assertEquals(null, P02_ReturnKthToLast.kthToLastIterative(kList, 6), "Ch02.P02.outOfBounds");

        // 2.3 Delete Middle Node
        LinkedListNode delHead = LinkedListNode.of(1, 2, 3, 4, 5);
        assertEquals(true, P03_DeleteMiddleNode.deleteNode(delHead.next.next), "Ch02.P03.delete");
        assertEquals(List.of(1, 2, 4, 5), LinkedListNode.toList(delHead), "Ch02.P03.result");

        // 2.4 Partition
        LinkedListNode p1 = P04_Partition.partitionStable(LinkedListNode.of(3, 5, 8, 5, 10, 2, 1), 5);
        assertEquals(List.of(3, 2, 1, 5, 8, 5, 10), LinkedListNode.toList(p1), "Ch02.P04.stable");
        LinkedListNode p2 = P04_Partition.partitionHeadTail(LinkedListNode.of(3, 5, 8, 5, 10, 2, 1), 5);
        assertEquals(7, LinkedListNode.length(p2), "Ch02.P04.headTailLength");

        // 2.5 Sum Lists
        LinkedListNode rev1 = LinkedListNode.of(7, 1, 6);
        LinkedListNode rev2 = LinkedListNode.of(5, 9, 2);
        assertEquals(List.of(2, 1, 9), LinkedListNode.toList(P05_SumLists.addReverseIterative(rev1, rev2)), "Ch02.P05.revIter");
        assertEquals(List.of(2, 1, 9), LinkedListNode.toList(P05_SumLists.addReverseRecursive(rev1, rev2)), "Ch02.P05.revRec");
        LinkedListNode fwd1 = LinkedListNode.of(6, 1, 7);
        LinkedListNode fwd2 = LinkedListNode.of(2, 9, 5);
        assertEquals(List.of(9, 1, 2), LinkedListNode.toList(P05_SumLists.addForwardRecursive(fwd1, fwd2)), "Ch02.P05.fwdRec");

        // 2.6 Palindrome
        LinkedListNode paliOdd = LinkedListNode.of(0, 1, 2, 1, 0);
        LinkedListNode paliEven = LinkedListNode.of(1, 2, 2, 1);
        LinkedListNode notPali = LinkedListNode.of(1, 2, 3);
        assertEquals(true, P06_Palindrome.isPalindromeReverse(paliOdd), "Ch02.P06.revOdd");
        assertEquals(true, P06_Palindrome.isPalindromeIterative(paliEven), "Ch02.P06.iterEven");
        assertEquals(true, P06_Palindrome.isPalindromeRecursive(paliOdd), "Ch02.P06.recOdd");
        assertEquals(false, P06_Palindrome.isPalindromeIterative(notPali), "Ch02.P06.false");

        // 2.7 Intersection
        LinkedListNode shared = LinkedListNode.of(7, 2, 1);
        LinkedListNode l1 = new LinkedListNode(3, new LinkedListNode(1, shared));
        LinkedListNode l2 = new LinkedListNode(4, shared);
        assertEquals(shared, P07_Intersection.findIntersectionWithSet(l1, l2), "Ch02.P07.set");
        assertEquals(shared, P07_Intersection.findIntersectionOptimal(l1, l2), "Ch02.P07.optimal");
        assertEquals(null, P07_Intersection.findIntersectionOptimal(LinkedListNode.of(1, 2), LinkedListNode.of(1, 2)), "Ch02.P07.disjoint");

        // 2.8 Loop Detection
        LinkedListNode n1 = new LinkedListNode(1);
        LinkedListNode n2 = new LinkedListNode(2);
        LinkedListNode n3 = new LinkedListNode(3);
        n1.next = n2;
        n2.next = n3;
        n3.next = n2;
        assertEquals(n2, P08_LoopDetection.findBeginningWithSet(n1), "Ch02.P08.set");
        assertEquals(n2, P08_LoopDetection.findBeginningFloyd(n1), "Ch02.P08.floyd");
        assertEquals(null, P08_LoopDetection.findBeginningFloyd(LinkedListNode.of(1, 2, 3)), "Ch02.P08.noLoop");
    }

    private static void testChapter03StacksAndQueues() {
        // 3.1 Three in One
        FixedMultiStack fixed = new FixedMultiStack(2);
        fixed.push(0, 10);
        fixed.push(1, 20);
        fixed.push(2, 30);
        assertEquals(10, fixed.pop(0), "Ch03.P01.fixed0");
        assertEquals(20, fixed.peek(1), "Ch03.P01.fixed1");
        assertEquals(30, fixed.pop(2), "Ch03.P01.fixed2");

        FlexibleMultiStack flex = new FlexibleMultiStack(3, 2);
        flex.push(0, 1);
        flex.push(0, 2);
        flex.push(0, 3);
        assertEquals(3, flex.pop(0), "Ch03.P01.flexPop");

        // 3.2 Stack Min
        StackWithNodeMin sNode = new StackWithNodeMin();
        sNode.push(5);
        sNode.push(3);
        sNode.push(7);
        assertEquals(3, sNode.min(), "Ch03.P02.nodeMin1");
        sNode.pop();
        sNode.pop();
        assertEquals(5, sNode.min(), "Ch03.P02.nodeMin2");

        StackWithMinStack sMin = new StackWithMinStack();
        sMin.push(5);
        sMin.push(3);
        sMin.push(3);
        sMin.pop();
        assertEquals(3, sMin.min(), "Ch03.P02.minStackDup");
        sMin.pop();
        assertEquals(5, sMin.min(), "Ch03.P02.minStackAfter");

        // 3.3 Stack of Plates
        SetOfStacks plates = new SetOfStacks(2);
        for (int i = 1; i <= 5; i++) {
            plates.push(i);
        }
        assertEquals(3, plates.stackCount(), "Ch03.P03.count");
        assertEquals(2, plates.popAt(0), "Ch03.P03.popAt0");
        assertEquals(5, plates.pop(), "Ch03.P03.popLast");

        // 3.4 Queue via Stacks
        MyQueue<Integer> q = new MyQueue<>();
        q.add(1);
        q.add(2);
        assertEquals(1, q.remove(), "Ch03.P04.remove1");
        q.add(3);
        assertEquals(2, q.peek(), "Ch03.P04.peek2");
        assertEquals(2, q.remove(), "Ch03.P04.remove2");
        assertEquals(3, q.remove(), "Ch03.P04.remove3");

        // 3.5 Sort Stack
        Deque<Integer> unsorted = new ArrayDeque<>(List.of(5, 10, 1, 3, 7));
        P05_SortStack.sort(unsorted);
        assertEquals(1, unsorted.pop(), "Ch03.P05.top1");
        assertEquals(3, unsorted.pop(), "Ch03.P05.top2");
        assertEquals(5, unsorted.pop(), "Ch03.P05.top3");
        assertEquals(7, unsorted.pop(), "Ch03.P05.top4");
        assertEquals(10, unsorted.pop(), "Ch03.P05.top5");

        // 3.6 Animal Shelter
        AnimalQueue shelter = new AnimalQueue();
        shelter.enqueue(new Cat("Whiskers"));
        shelter.enqueue(new Dog("Rex"));
        shelter.enqueue(new Cat("Mittens"));
        assertEquals("Whiskers", shelter.dequeueAny().getName(), "Ch03.P06.any");
        assertEquals("Rex", shelter.dequeueDog().getName(), "Ch03.P06.dog");
        assertEquals("Mittens", shelter.dequeueCat().getName(), "Ch03.P06.cat");
    }

    private static void testSubarraySumEqualsK() {
        int[][] inputs = {
                {1, -1, 1, 1},
                {1, 0, 1, 0, 1},
                {5},
                {-1, -2, -3},
                {}
        };
        int[] ks = {1, 2, 5, 0, 0};
        int[] expected = {5, 4, 1, 0, 0};

        for (int i = 0; i < inputs.length; i++) {
            assertEquals(expected[i], SubarraySumEqualsK.subarraySumBruteForce(inputs[i], ks[i]),
                    "SubarraySum.bruteForce." + i);
            assertEquals(expected[i], SubarraySumEqualsK.subarraySum(inputs[i], ks[i]),
                    "SubarraySum.prefixSum." + i);
        }
        assertEquals(0, SubarraySumEqualsK.subarraySumBruteForce(null, 0), "SubarraySum.bruteForce.null");
        assertEquals(0, SubarraySumEqualsK.subarraySum(null, 0), "SubarraySum.prefixSum.null");
    }

    private static void testLongestSubstringWithoutRepeatingChar() {
        String[] inputs = {"abcabcbb", "bbbbb", "pwwkew", "abba", "a", ""};
        int[] expected = {3, 1, 3, 2, 1, 0};

        for (int i = 0; i < inputs.length; i++) {
            assertEquals(expected[i], LongestSubstringWithoutRepeatingChar.lengthOfLongestSubstringSet(inputs[i]),
                    "LongestSubstring.set." + i);
            assertEquals(expected[i], LongestSubstringWithoutRepeatingChar.lengthOfLongestSubstringMap(inputs[i]),
                    "LongestSubstring.map." + i);
        }
        assertEquals(0, LongestSubstringWithoutRepeatingChar.lengthOfLongestSubstringSet(null),
                "LongestSubstring.set.null");
        assertEquals(0, LongestSubstringWithoutRepeatingChar.lengthOfLongestSubstringMap(null),
                "LongestSubstring.map.null");
    }
}
