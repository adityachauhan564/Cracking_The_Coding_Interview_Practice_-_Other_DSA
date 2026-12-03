package ctci.ch01_arrays_strings;

/**
 * CTCI 1.4 — Palindrome Permutation
 * <p>
 * Given a string, write a function to check if it is a permutation of a palindrome.
 * A palindrome does not need to be limited to just dictionary words.
 * Case-insensitive, non-letter characters are ignored.
 */
public class P04_PalindromePermutation {

    /**
     * Approach 1: Frequency Table + Second Pass to verify at most one odd count.
     * <p>
     * Time Complexity: O(N) where N is the length of the phrase.
     * Space Complexity: O(1) (fixed 26-letter frequency table).
     */
    public static boolean isPermutationOfPalindromeTwoPass(String phrase) {
        int[] table = buildCharFrequencyTable(phrase);
        return checkMaxOneOdd(table);
    }

    private static int[] buildCharFrequencyTable(String phrase) {
        int[] table = new int[Character.getNumericValue('z') - Character.getNumericValue('a') + 1];
        for (char c : phrase.toCharArray()) {
            int x = getCharNumber(c);
            if (x != -1) {
                table[x]++;
            }
        }
        return table;
    }

    private static boolean checkMaxOneOdd(int[] table) {
        boolean foundOdd = false;
        for (int count : table) {
            if (count % 2 == 1) {
                if (foundOdd) {
                    return false;
                }
                foundOdd = true;
            }
        }
        return true;
    }

    /**
     * Approach 2: Single-Pass Frequency Table with running oddCount.
     * <p>
     * Time Complexity: O(N).
     * Space Complexity: O(1) (fixed 26-letter frequency table).
     */
    public static boolean isPermutationOfPalindromeSinglePass(String phrase) {
        int[] table = new int[Character.getNumericValue('z') - Character.getNumericValue('a') + 1];
        int oddCount = 0;

        for (char c : phrase.toCharArray()) {
            int x = getCharNumber(c);
            if (x != -1) {
                table[x]++;
                if (table[x] % 2 == 1) {
                    oddCount++;
                } else {
                    oddCount--;
                }
            }
        }
        return oddCount <= 1;
    }

    /**
     * Approach 3 (Optimal Space): Bit Vector.
     * Uses a single 32-bit integer to toggle parity of each character 'a'..'z'.
     * <p>
     * Time Complexity: O(N).
     * Space Complexity: O(1) (single integer bitmask).
     */
    public static boolean isPermutationOfPalindromeBitVector(String phrase) {
        int bitVector = createBitVector(phrase);
        return bitVector == 0 || checkExactlyOneBitSet(bitVector);
    }

    private static int createBitVector(String phrase) {
        int bitVector = 0;
        for (char c : phrase.toCharArray()) {
            int x = getCharNumber(c);
            bitVector = toggle(bitVector, x);
        }
        return bitVector;
    }

    private static int toggle(int bitVector, int index) {
        if (index < 0) {
            return bitVector;
        }
        int mask = 1 << index;
        if ((bitVector & mask) == 0) {
            bitVector |= mask;
        } else {
            bitVector &= ~mask;
        }
        return bitVector;
    }

    private static boolean checkExactlyOneBitSet(int bitVector) {
        return (bitVector & (bitVector - 1)) == 0;
    }

    private static int getCharNumber(char c) {
        int a = Character.getNumericValue('a');
        int z = Character.getNumericValue('z');
        int val = Character.getNumericValue(c);
        if (a <= val && val <= z) {
            return val - a;
        }
        return -1;
    }

    public static void main(String[] args) {
        String pali = "tact coa";
        System.out.println("Two-Pass:   " + isPermutationOfPalindromeTwoPass(pali));
        System.out.println("Single-Pass:" + isPermutationOfPalindromeSinglePass(pali));
        System.out.println("Bit Vector: " + isPermutationOfPalindromeBitVector(pali));
    }
}
