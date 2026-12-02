package Java_8_Stream_API;

import java.util.*;
import java.util.stream.Collectors;

public class Top_K_Frequent_Element {

    public static void main(String[] args) {

        // Sample input
        String[] words = {"pay", "upi", "pay", "wallet", "pay", "upi"};
        int k = 2;

        List<String> result = topKFrequent(words, k);

        System.out.println("Top " + k + " frequent words: " + result);
    }

    public static List<String> topKFrequent(String[] words, int k) {

        // Step 1: Count frequency of each word
        Map<String, Long> freq = Arrays.stream(words)
                .collect(Collectors.groupingBy(w -> w, Collectors.counting()));

        System.out.println("Frequency map: " + freq);

        // Step 2: Min-heap keeps only the top K by count
        PriorityQueue<Map.Entry<String, Long>> heap =
                new PriorityQueue<>(Map.Entry.comparingByValue());

        for (var e : freq.entrySet()) {
            heap.offer(e);
            if (heap.size() > k) {
                heap.poll(); // evict the smallest count
            }
        }

        // Step 3: Extract just the words from the heap
        return heap.stream().map(Map.Entry::getKey).toList();
    }

}
