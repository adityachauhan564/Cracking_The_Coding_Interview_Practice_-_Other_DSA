# Cracking the Coding Interview Practice & Other DSA

A structured collection of Java solutions for **Cracking the Coding Interview** problems, core Java concurrency concepts, and interview preparation, organized with multiple approaches, complexity analysis, and automated tests.

## Repository Structure

```text
.
├── src/
│   ├── ctci/
│   │   └── ch01_arrays_strings/
│   │       ├── P03_URLify.java
│   │       ├── P04_PalindromePermutation.java
│   │       ├── P05_OneAway.java
│   │       └── P06_StringCompression.java
│   └── java_core/
│       ├── concurrency/
│       │   ├── NonThreadSafeDemo.java
│       │   └── ConcurrentCollectionsDemo.java
│       └── streams/
│           └── HighestPaidEmployeePerDepartment.java
└── test/
    └── AllTests.java
```

## Topics & Approaches

### 1. Cracking the Coding Interview — Chapter 01: Arrays & Strings

| Problem | File | Approaches | Time | Space |
| :--- | :--- | :--- | :--- | :--- |
| 1.3 URLify | [P03_URLify.java](src/ctci/ch01_arrays_strings/P03_URLify.java) | 1. `StringBuilder` extra space<br>2. In-place two-pass backward scan | $O(N)$<br>$O(N)$ | $O(N)$<br>$O(1)$ |
| 1.4 Palindrome Permutation | [P04_PalindromePermutation.java](src/ctci/ch01_arrays_strings/P04_PalindromePermutation.java) | 1. Frequency array (two-pass)<br>2. Single-pass `oddCount`<br>3. Bit vector (`int` bitmask) | $O(N)$<br>$O(N)$<br>$O(N)$ | $O(1)$<br>$O(1)$<br>$O(1)$ |
| 1.5 One Away | [P05_OneAway.java](src/ctci/ch01_arrays_strings/P05_OneAway.java) | 1. Separate replace/insert helpers<br>2. Merged single-pass two-pointer | $O(N)$<br>$O(N)$ | $O(1)$<br>$O(1)$ |
| 1.6 String Compression | [P06_StringCompression.java](src/ctci/ch01_arrays_strings/P06_StringCompression.java) | 1. `StringBuilder` single-pass<br>2. Pre-check compressed length | $O(N)$<br>$O(N)$ | $O(N)$<br>$O(1)$* |

*\*When the string does not compress, Approach 2 avoids allocating a `StringBuilder`.*

### 2. Core Java — Concurrency & Streams

- **Concurrency**:
  - [NonThreadSafeDemo.java](src/java_core/concurrency/NonThreadSafeDemo.java) — Demonstrates `ConcurrentModificationException` on `ArrayList` under concurrent read/write.
  - [ConcurrentCollectionsDemo.java](src/java_core/concurrency/ConcurrentCollectionsDemo.java) — Demonstrates `CopyOnWriteArrayList` (fail-safe snapshot iteration) and `ConcurrentHashMap` (atomic `merge`).
- **Java 8 Stream API (Airtel Payment Bank Prep)**:
  - [HighestPaidEmployeePerDepartment.java](src/java_core/streams/HighestPaidEmployeePerDepartment.java) — Two approaches (`Collectors.groupingBy` + `collectingAndThen(maxBy)` and `Collectors.toMap` + `BinaryOperator.maxBy`).

## Running Tests

```bash
javac -d _out src/ctci/ch01_arrays_strings/*.java src/java_core/concurrency/*.java src/java_core/streams/*.java test/*.java
java -cp _out AllTests
```
