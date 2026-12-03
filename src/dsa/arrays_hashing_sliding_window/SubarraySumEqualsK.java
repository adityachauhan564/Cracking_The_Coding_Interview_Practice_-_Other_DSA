package dsa.arrays_hashing_sliding_window;

import java.util.HashMap;
import java.util.Map;

/**
 * Subarray Sum Equals K (LeetCode 560).
 * <p>
 * Given an integer array {@code nums} and an integer {@code k}, return the total
 * number of contiguous subarrays whose sum equals {@code k}.
 */
public class SubarraySumEqualsK {

    /**
     * Approach 1: Brute Force (check every subarray sum).
     * <p>
     * Time Complexity: O(N^2).
     * Space Complexity: O(1).
     */
    public static int subarraySumBruteForce(int[] nums, int k) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        int count = 0;
        for (int start = 0; start < nums.length; start++) {
            int sum = 0;
            for (int end = start; end < nums.length; end++) {
                sum += nums[end];
                if (sum == k) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Approach 2 (Optimal): Prefix Sum + Frequency Map.
     * <p>
     * Time Complexity: O(N).
     * Space Complexity: O(N) for the prefix sum map.
     */
    public static int subarraySum(int[] nums, int k) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        Map<Integer, Integer> seenSums = new HashMap<>();
        seenSums.put(0, 1); // empty prefix has sum 0

        int runningSum = 0;
        int count = 0;

        for (int num : nums) {
            runningSum += num;
            // Each prior occurrence of (runningSum - k) forms a valid subarray ending here
            count += seenSums.getOrDefault(runningSum - k, 0);
            seenSums.merge(runningSum, 1, Integer::sum);
        }

        return count;
    }

    public static void main(String[] args) {
        int[] nums = {1, -1, 1, 1};
        int k = 1;

        System.out.println("Approach 1 (Brute Force): " + subarraySumBruteForce(nums, k));
        System.out.println("Approach 2 (Prefix Sum):  " + subarraySum(nums, k));
    }
}
