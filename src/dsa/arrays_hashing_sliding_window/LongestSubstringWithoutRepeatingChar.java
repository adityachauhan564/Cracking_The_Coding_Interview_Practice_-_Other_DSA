package dsa.arrays_hashing_sliding_window;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Longest Substring Without Repeating Characters (LeetCode 3).
 * <p>
 * Given a string {@code s}, find the length of the longest substring
 * without duplicate characters.
 */
public class LongestSubstringWithoutRepeatingChar {

    /**
     * Approach 1: Sliding Window + HashSet.
     * <p>
     * Time Complexity: O(N) (each character is added and removed at most once).
     * Space Complexity: O(min(N, M)) where M is the character set size.
     */
    public static int lengthOfLongestSubstringSet(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        Set<Character> window = new HashSet<>();
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            // Shrink from left until the duplicate is removed
            while (window.contains(c)) {
                window.remove(s.charAt(left++));
            }
            window.add(c);
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    /**
     * Approach 2 (Optimal): Sliding Window + Last-Seen Index Map.
     * <p>
     * Time Complexity: O(N) in a single pass.
     * Space Complexity: O(min(N, M)) where M is the character set size.
     */
    public static int lengthOfLongestSubstringMap(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        Map<Character, Integer> lastSeen = new HashMap<>();
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            // Jump left past the previous occurrence, never moving left backward
            if (lastSeen.containsKey(c)) {
                left = Math.max(left, lastSeen.get(c) + 1);
            }
            lastSeen.put(c, right);
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        String s = "abcabcbb";

        System.out.println("Approach 1 (HashSet): " + lengthOfLongestSubstringSet(s));
        System.out.println("Approach 2 (HashMap): " + lengthOfLongestSubstringMap(s));
    }
}
