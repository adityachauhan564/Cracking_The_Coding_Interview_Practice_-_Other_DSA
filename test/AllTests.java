import ctci.ch01_arrays_strings.P03_URLify;
import ctci.ch01_arrays_strings.P04_PalindromePermutation;
import ctci.ch01_arrays_strings.P05_OneAway;
import ctci.ch01_arrays_strings.P06_StringCompression;
import ctci.ch01_arrays_strings.P09_StringRotation;
import java_core.streams.DuplicateTransactionCompositeKey;
import java_core.streams.DuplicateTransactionCompositeKey.Transaction;
import java_core.streams.HighestPaidEmployeePerDepartment;
import java_core.streams.HighestPaidEmployeePerDepartment.Employee;
import java_core.streams.TopKFrequentElements;

import java.util.Collection;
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
        testHighestPaidEmployeePerDepartment();
        testDuplicateTransactionCompositeKey();
        testTopKFrequentElements();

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
}
