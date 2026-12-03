package java_core.concurrency;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.List;

/**
 * Demonstrates why standard collections like {@link ArrayList} are not thread-safe:
 * concurrent iteration and modification trigger a fail-fast {@link ConcurrentModificationException}.
 */
public class NonThreadSafeDemo {

    public static void main(String[] args) throws InterruptedException {
        List<String> list = new ArrayList<>();
        list.add("First");
        list.add("Second");
        list.add("Third");

        Thread reader = new Thread(() -> {
            try {
                for (String item : list) {
                    System.out.println("Reading: " + item);
                    Thread.sleep(50);
                }
            } catch (ConcurrentModificationException e) {
                System.out.println("Caught expected ConcurrentModificationException on ArrayList!");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread writer = new Thread(() -> {
            try {
                Thread.sleep(20);
                list.add("Fourth");
                list.add("Fifth");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        reader.start();
        writer.start();
        reader.join();
        writer.join();
    }
}
