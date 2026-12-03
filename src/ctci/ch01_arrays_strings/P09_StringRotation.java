package ctci.ch01_arrays_strings;

/**
 * CTCI 1.9 — String Rotation
 * <p>
 * Assume you have a method {@code isSubstring} which checks if one word is a substring
 * of another. Given two strings, {@code s1} and {@code s2}, write code to check if
 * {@code s2} is a rotation of {@code s1} using only one call to {@code isSubstring}
 * (e.g., "waterbottle" is a rotation of "erbottlewat").
 */
public class P09_StringRotation {

    /**
     * Approach 1 (Brute Force): Try every possible rotation offset and compare.
     * <p>
     * Time Complexity: O(N^2) where N is the length of s1.
     * Space Complexity: O(N) for substring/concatenation.
     */
    public static boolean isRotationBruteForce(String s1, String s2) {
        if (s1 == null || s2 == null || s1.length() != s2.length() || s1.isEmpty()) {
            return false;
        }
        int n = s1.length();
        for (int i = 0; i < n; i++) {
            String rotated = s1.substring(i) + s1.substring(0, i);
            if (rotated.equals(s2)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Approach 2 (Optimal): Concatenate {@code s1 + s1} and check with one {@code isSubstring} call.
     * Any rotation of {@code s1} is guaranteed to be a substring of {@code s1 + s1}.
     * <p>
     * Time Complexity: O(N) (assuming {@code isSubstring} is O(N)).
     * Space Complexity: O(N) for {@code s1 + s1}.
     */
    public static boolean isRotation(String s1, String s2) {
        if (s1 == null || s2 == null) {
            return false;
        }
        int len = s1.length();
        if (len == s2.length() && len > 0) {
            String s1s1 = s1 + s1;
            return isSubstring(s1s1, s2);
        }
        return false;
    }

    public static boolean isSubstring(String big, String small) {
        return big.indexOf(small) >= 0;
    }

    public static void main(String[] args) {
        String[][] pairs = {
                {"apple", "pleap"},
                {"waterbottle", "erbottlewat"},
                {"camera", "macera"}
        };
        for (String[] pair : pairs) {
            System.out.printf("(%s, %s) -> BruteForce: %b | Optimal: %b%n",
                    pair[0], pair[1],
                    isRotationBruteForce(pair[0], pair[1]),
                    isRotation(pair[0], pair[1]));
        }
    }
}
