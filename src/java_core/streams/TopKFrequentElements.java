package java_core.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.stream.Collectors;

/**
 * Interview Prep (Airtel Payment Bank) — Top K Frequent Elements.
 * <p>
 * Given an array of strings and an integer {@code k}, return the {@code k} most
 * frequent words.
 */
public class TopKFrequentElements {

    /**
     * Approach 1 (Optimal): Frequency Map + Min-Heap of size K.
     * <p>
     * Time Complexity: O(N log K) where N is the number of words.
     * Space Complexity: O(N) for the frequency map and heap.
     */
    public static List<String> topKFrequentMinHeap(String[] words, int k) {
        if (words == null || words.length == 0 || k <= 0) {
            return List.of();
        }

        Map<String, Long> freq = Arrays.stream(words)
                .collect(Collectors.groupingBy(w -> w, Collectors.counting()));

        PriorityQueue<Map.Entry<String, Long>> heap =
                new PriorityQueue<>(Map.Entry.comparingByValue());

        for (Map.Entry<String, Long> entry : freq.entrySet()) {
            heap.offer(entry);
            if (heap.size() > k) {
                heap.poll();
            }
        }

        return heap.stream().map(Map.Entry::getKey).toList();
    }

    /**
     * Approach 2: Frequency Map + Full Stream Sort (descending by count, then lexicographical).
     * <p>
     * Time Complexity: O(N log N).
     * Space Complexity: O(N).
     */
    public static List<String> topKFrequentStreamSort(String[] words, int k) {
        if (words == null || words.length == 0 || k <= 0) {
            return List.of();
        }

        Map<String, Long> freq = Arrays.stream(words)
                .collect(Collectors.groupingBy(w -> w, Collectors.counting()));

        return freq.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue(Comparator.reverseOrder())
                        .thenComparing(Map.Entry.comparingByKey()))
                .limit(k)
                .map(Map.Entry::getKey)
                .toList();
    }

    public static void main(String[] args) {
        String[] words = {"pay", "upi", "pay", "wallet", "pay", "upi"};
        int k = 2;

        System.out.println("Approach 1 (Min-Heap):    " + topKFrequentMinHeap(words, k));
        System.out.println("Approach 2 (Stream Sort): " + topKFrequentStreamSort(words, k));
    }
}
