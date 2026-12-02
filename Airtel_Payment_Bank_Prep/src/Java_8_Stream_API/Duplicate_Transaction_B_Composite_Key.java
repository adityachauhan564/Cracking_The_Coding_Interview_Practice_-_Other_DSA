package Java_8_Stream_API;

import java.util.*;
import java.util.stream.Collectors;

public class Duplicate_Transaction_B_Composite_Key {

    public static void main(String[] args) {

            record Transaction(String accountId, String txnRef, long ts) { }

            // Sample input: [(A1,R1,t=100), (A1,R1,t=200), (A2,R2,t=150)]
            List<Transaction> transactions = List.of(
                    new Transaction("A1", "R1", 100),
                    new Transaction("A1", "R1", 200),
                    new Transaction("A2", "R2", 150)
            );

        Collection<Transaction> deduped = transactions.stream()
                .collect(Collectors.toMap(
                        t -> t.accountId() + "|" + t.txnRef(), // composite key as string
                        t -> t,                                 // value = the transaction itself
                        (a, b) -> a.ts() >= b.ts() ? a : b       // merge: keep newer timestamp
                ))
                .values();

        System.out.println("Deduped transactions:");
        deduped.forEach(System.out::println);

        }
    }

