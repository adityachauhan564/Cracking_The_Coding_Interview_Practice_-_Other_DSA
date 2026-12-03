package java_core.streams;

import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Interview Prep (Airtel Payment Bank) — Deduplicate Transactions by Composite Key.
 * <p>
 * Given a list of transactions {@code (accountId, txnRef, ts)}, deduplicate by
 * {@code (accountId, txnRef)} keeping the transaction with the latest timestamp.
 */
public class DuplicateTransactionCompositeKey {

    public record Transaction(String accountId, String txnRef, long ts) {}

    public record TxnKey(String accountId, String txnRef) {}

    /**
     * Approach 1: String composite key ({@code accountId + "|" + txnRef}).
     * Simple, but assumes the delimiter does not appear in either field.
     * <p>
     * Time Complexity: O(N).
     * Space Complexity: O(N).
     */
    public static Collection<Transaction> deduplicateWithStringKey(List<Transaction> transactions) {
        return transactions.stream()
                .collect(Collectors.toMap(
                        t -> t.accountId() + "|" + t.txnRef(),
                        Function.identity(),
                        (a, b) -> a.ts() >= b.ts() ? a : b
                ))
                .values();
    }

    /**
     * Approach 2 (Recommended): Type-safe {@link TxnKey} record as composite key.
     * Avoids delimiter collision bugs and allocates no intermediate string concatenation.
     * <p>
     * Time Complexity: O(N).
     * Space Complexity: O(N).
     */
    public static Collection<Transaction> deduplicateWithRecordKey(List<Transaction> transactions) {
        return transactions.stream()
                .collect(Collectors.toMap(
                        t -> new TxnKey(t.accountId(), t.txnRef()),
                        Function.identity(),
                        (a, b) -> a.ts() >= b.ts() ? a : b
                ))
                .values();
    }

    public static void main(String[] args) {
        List<Transaction> transactions = List.of(
                new Transaction("A1", "R1", 100),
                new Transaction("A1", "R1", 200),
                new Transaction("A2", "R2", 150)
        );

        System.out.println("Approach 1 (String Key): " + deduplicateWithStringKey(transactions));
        System.out.println("Approach 2 (Record Key): " + deduplicateWithRecordKey(transactions));
    }
}
