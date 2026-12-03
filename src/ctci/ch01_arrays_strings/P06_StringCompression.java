package ctci.ch01_arrays_strings;

/**
 * CTCI 1.6 — String Compression
 * <p>
 * Implement a method to perform basic string compression using the counts of repeated characters.
 * For example, "aabcccccaaa" would become "a2b1c5a3". If the compressed string would not become
 * smaller than the original string, return the original string.
 */
public class P06_StringCompression {

    /**
     * Approach 1: StringBuilder Single-Pass.
     * <p>
     * Time Complexity: O(N) where N is the length of str.
     * Space Complexity: O(N) for the StringBuilder.
     */
    public static String compress(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        StringBuilder compressed = new StringBuilder();
        int countConsecutive = 0;

        for (int i = 0; i < str.length(); i++) {
            countConsecutive++;
            if (i + 1 >= str.length() || str.charAt(i) != str.charAt(i + 1)) {
                compressed.append(str.charAt(i));
                compressed.append(countConsecutive);
                countConsecutive = 0;
            }
        }
        return compressed.length() < str.length() ? compressed.toString() : str;
    }

    /**
     * Approach 2: Pre-Check Compressed Length before allocating StringBuilder.
     * Optimal when many inputs do not compress (avoids unnecessary StringBuilder allocation).
     * <p>
     * Time Complexity: O(N).
     * Space Complexity: O(1) when not compressed; O(N) when compressed.
     */
    public static String compressWithPreCheck(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        int finalLength = countCompression(str);
        if (finalLength >= str.length()) {
            return str;
        }

        StringBuilder compressed = new StringBuilder(finalLength);
        int countConsecutive = 0;
        for (int i = 0; i < str.length(); i++) {
            countConsecutive++;
            if (i + 1 >= str.length() || str.charAt(i) != str.charAt(i + 1)) {
                compressed.append(str.charAt(i));
                compressed.append(countConsecutive);
                countConsecutive = 0;
            }
        }
        return compressed.toString();
    }

    private static int countCompression(String str) {
        int compressedLength = 0;
        int countConsecutive = 0;
        for (int i = 0; i < str.length(); i++) {
            countConsecutive++;
            if (i + 1 >= str.length() || str.charAt(i) != str.charAt(i + 1)) {
                compressedLength += 1 + String.valueOf(countConsecutive).length();
                countConsecutive = 0;
            }
        }
        return compressedLength;
    }

    public static void main(String[] args) {
        String[] inputs = {"aabcccccaaa", "abcd", "aabb"};
        for (String input : inputs) {
            System.out.printf("%s -> StringBuilder: %s | PreCheck: %s%n",
                    input, compress(input), compressWithPreCheck(input));
        }
    }
}
