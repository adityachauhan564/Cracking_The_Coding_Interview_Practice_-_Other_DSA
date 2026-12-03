package ctci.ch01_arrays_strings;

/**
 * CTCI 1.5 — One Away
 * <p>
 * There are three types of edits that can be performed on strings: insert a character,
 * remove a character, or replace a character. Given two strings, write a function to
 * check if they are one edit (or zero edits) away.
 */
public class P05_OneAway {

    /**
     * Approach 1: Separate Replace & Insert Helpers (High Readability).
     * <p>
     * Time Complexity: O(N) where N is the length of the shorter string.
     * Space Complexity: O(1).
     */
    public static boolean isOneEditAwaySeparate(String first, String second) {
        if (first.length() == second.length()) {
            return oneEditReplace(first, second);
        } else if (first.length() + 1 == second.length()) {
            return oneEditInsert(first, second);
        } else if (first.length() - 1 == second.length()) {
            return oneEditInsert(second, first);
        }
        return false;
    }

    private static boolean oneEditReplace(String s1, String s2) {
        boolean foundDifference = false;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                if (foundDifference) {
                    return false;
                }
                foundDifference = true;
            }
        }
        return true;
    }

    /** Check if you can insert a character into s1 to make s2 (s1.length() + 1 == s2.length()). */
    private static boolean oneEditInsert(String s1, String s2) {
        int index1 = 0;
        int index2 = 0;
        while (index2 < s2.length() && index1 < s1.length()) {
            if (s1.charAt(index1) != s2.charAt(index2)) {
                if (index1 != index2) {
                    return false;
                }
                index2++;
            } else {
                index1++;
                index2++;
            }
        }
        return true;
    }

    /**
     * Approach 2: Merged Single-Pass Two-Pointer Scan.
     * <p>
     * Time Complexity: O(N) where N is the length of the shorter string.
     * Space Complexity: O(1).
     */
    public static boolean isOneEditAway(String first, String second) {
        if (Math.abs(first.length() - second.length()) > 1) {
            return false;
        }

        String s1 = first.length() < second.length() ? first : second;
        String s2 = first.length() < second.length() ? second : first;

        int index1 = 0;
        int index2 = 0;
        boolean foundDifference = false;

        while (index2 < s2.length() && index1 < s1.length()) {
            if (s1.charAt(index1) != s2.charAt(index2)) {
                if (foundDifference) {
                    return false;
                }
                foundDifference = true;
                if (s1.length() == s2.length()) {
                    index1++;
                }
            } else {
                index1++;
            }
            index2++;
        }
        return true;
    }

    public static void main(String[] args) {
        String[][] cases = {
                {"paleb", "ple"},
                {"pale", "ple"},
                {"pales", "pale"},
                {"pale", "bale"},
                {"pale", "bake"}
        };
        for (String[] pair : cases) {
            System.out.printf("(%s, %s) -> Separate: %b | Merged: %b%n",
                    pair[0], pair[1],
                    isOneEditAwaySeparate(pair[0], pair[1]),
                    isOneEditAway(pair[0], pair[1]));
        }
    }
}
