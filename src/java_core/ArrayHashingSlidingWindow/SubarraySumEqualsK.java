package java_core.ArrayHashingSlidingWindow;


import java.util.HashMap;
import java.util.Map;

public class SubarraySumEqualsK {


        public static int subarraySum(int[] nums, int k) {
            Map<Integer, Integer> seenSums = new HashMap<>();
            seenSums.put(0, 1);   // an empty prefix (sum 0) counts as seen once

            int runningSum = 0;
            int count = 0;

            for (int num : nums) {
                runningSum += num;                           // update running total
                int needed = runningSum - k;                 // what earlier sum makes a valid subarray end here?
                count += seenSums.getOrDefault(needed, 0);    // add however many times we've seen it
                seenSums.merge(runningSum, 1, Integer::sum);  // record this running sum occurred once more
            }

            return count;
        }

        public static void main(String[] args) {

            // Test case 1 — from your original problem statement
            int[] nums1 = {1, -1, 1, 1};
            int k1 = 1;
            System.out.println("nums = [1, -1, 1, 1], k = 1 -> " + subarraySum(nums1, k1));
            // Actual correct output: 5 (not 4 — see note below)

            // Test case 2 — an example that genuinely outputs 4
            int[] nums2 = {1, 0, 1, 0, 1};
            int k2 = 2;
            System.out.println("nums = [1, 0, 1, 0, 1], k = 2 -> " + subarraySum(nums2, k2));
            // Expected output: 4

            // Test case 3 — edge case: single element equal to k
            int[] nums3 = {5};
            int k3 = 5;
            System.out.println("nums = [5], k = 5 -> " + subarraySum(nums3, k3));
            // Expected output: 1

            // Test case 4 — all negatives, k = 0
            int[] nums4 = {-1, -2, -3};
            int k4 = 0;
            System.out.println("nums = [-1, -2, -3], k = 0 -> " + subarraySum(nums4, k4));
            // Expected output: 0
        }
    }

