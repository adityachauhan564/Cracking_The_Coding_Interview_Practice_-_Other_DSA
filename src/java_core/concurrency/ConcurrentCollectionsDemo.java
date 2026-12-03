package java_core.concurrency;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Demonstrates thread-safe concurrent collections:
 * 1. {@link CopyOnWriteArrayList}: fail-safe snapshot iteration during concurrent writes.
 * 2. {@link ConcurrentHashMap}: thread-safe atomic map updates across threads.
 */
public class ConcurrentCollectionsDemo {

    public static void main(String[] args) throws InterruptedException {
        demoCopyOnWriteArrayList();
        demoConcurrentHashMap();
    }

    private static void demoCopyOnWriteArrayList() throws InterruptedException {
        List<String> list = new CopyOnWriteArrayList<>(List.of("First", "Second", "Third"));

        Thread reader = new Thread(() -> {
            for (String item : list) {
                System.out.println("[CopyOnWriteArrayList] Snapshot item: " + item);
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        Thread writer = new Thread(() -> {
            list.add("Fourth");
            list.add("Fifth");
        });

        reader.start();
        writer.start();
        reader.join();
        writer.join();

        System.out.println("[CopyOnWriteArrayList] Final list: " + list);
    }

    private static void demoConcurrentHashMap() throws InterruptedException {
        Map<String, Integer> wordCounts = new ConcurrentHashMap<>();
        Runnable incrementTask = () -> {
            for (int i = 0; i < 1000; i++) {
                wordCounts.merge("java", 1, Integer::sum);
            }
        };

        Thread t1 = new Thread(incrementTask);
        Thread t2 = new Thread(incrementTask);
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("[ConcurrentHashMap] Total count for 'java': " + wordCounts.get("java"));
    }
}
