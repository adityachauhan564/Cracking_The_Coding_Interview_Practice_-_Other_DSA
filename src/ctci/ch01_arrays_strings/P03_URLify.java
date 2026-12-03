package ctci.ch01_arrays_strings;

/**
 * CTCI 1.3 — URLify
 * <p>
 * Write a method to replace all spaces in a string with '%20'. You may assume that
 * the string has sufficient space at the end to hold the additional characters, and
 * that you are given the "true" length of the string.
 */
public class P03_URLify {

    /**
     * Approach 1: Extra Space using StringBuilder.
     * <p>
     * Time Complexity: O(N) where N is trueLength.
     * Space Complexity: O(N) for the StringBuilder.
     */
    public static String replaceSpacesExtraSpace(String str, int trueLength) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < trueLength; i++) {
            char c = str.charAt(i);
            if (c == ' ') {
                sb.append("%20");
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    /**
     * Approach 2 (Optimal): In-place two-pass backward scan on char[].
     * <p>
     * Time Complexity: O(N) where N is trueLength.
     * Space Complexity: O(1) auxiliary space (in-place modification).
     */
    public static void replaceSpacesInPlace(char[] str, int trueLength) {
        int spaceCount = 0;
        for (int i = 0; i < trueLength; i++) {
            if (str[i] == ' ') {
                spaceCount++;
            }
        }

        int index = trueLength + spaceCount * 2;
        if (index < str.length) {
            str[index] = '\0';
        }

        for (int i = trueLength - 1; i >= 0; i--) {
            if (str[i] == ' ') {
                str[index - 1] = '0';
                str[index - 2] = '2';
                str[index - 3] = '%';
                index -= 3;
            } else {
                str[index - 1] = str[i];
                index--;
            }
        }
    }

    public static int findLastCharacter(char[] str) {
        for (int i = str.length - 1; i >= 0; i--) {
            if (str[i] != ' ') {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        String input = "i love programming    ";
        char[] arr = input.toCharArray();
        int trueLength = findLastCharacter(arr) + 1;

        System.out.println("Approach 1 (Extra Space): \"" + replaceSpacesExtraSpace(input, trueLength) + "\"");

        replaceSpacesInPlace(arr, trueLength);
        System.out.println("Approach 2 (In-Place):    \"" + new String(arr) + "\"");
    }
}
