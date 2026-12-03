# Cracking the Coding Interview Practice & Other DSA

A structured collection of Java solutions for **Cracking the Coding Interview** problems, core Java concurrency concepts, and interview preparation, organized with multiple approaches, complexity analysis, and automated tests.

## Repository Structure

```text
.
├── src/
│   ├── ctci/
│   │   ├── ch01_arrays_strings/
│   │   │   ├── P03_URLify.java
│   │   │   ├── P04_PalindromePermutation.java
│   │   │   ├── P05_OneAway.java
│   │   │   ├── P06_StringCompression.java
│   │   │   └── P09_StringRotation.java
│   │   ├── ch02_linked_lists/
│   │   │   ├── LinkedListNode.java
│   │   │   ├── P01_RemoveDups.java
│   │   │   ├── P02_ReturnKthToLast.java
│   │   │   ├── P03_DeleteMiddleNode.java
│   │   │   ├── P04_Partition.java
│   │   │   ├── P05_SumLists.java
│   │   │   ├── P06_Palindrome.java
│   │   │   ├── P07_Intersection.java
│   │   │   └── P08_LoopDetection.java
│   │   └── ch03_stacks_queues/
│   │       ├── P01_ThreeInOne.java
│   │       ├── P02_StackMin.java
│   │       ├── P03_StackOfPlates.java
│   │       ├── P04_QueueViaStacks.java
│   │       ├── P05_SortStack.java
│   │       └── P06_AnimalShelter.java
│   ├── dsa/
│   │   └── arrays_hashing_sliding_window/
│   │       ├── LongestSubstringWithoutRepeatingChar.java
│   │       └── SubarraySumEqualsK.java
│   └── java_core/
│       ├── concurrency/
│       │   ├── NonThreadSafeDemo.java
│       │   └── ConcurrentCollectionsDemo.java
│       └── streams/
│           ├── DuplicateTransactionCompositeKey.java
│           ├── HighestPaidEmployeePerDepartment.java
│           └── TopKFrequentElements.java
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
| 1.9 String Rotation | [P09_StringRotation.java](src/ctci/ch01_arrays_strings/P09_StringRotation.java) | 1. Brute force rotations<br>2. `s1 + s1` `isSubstring` check | $O(N^2)$<br>$O(N)$ | $O(N)$<br>$O(N)$ |

*\*When the string does not compress, Approach 2 avoids allocating a `StringBuilder`.*

### 2. Cracking the Coding Interview — Chapter 02: Linked Lists

| Problem | File | Approaches | Time | Space |
| :--- | :--- | :--- | :--- | :--- |
| 2.1 Remove Dups | [P01_RemoveDups.java](src/ctci/ch02_linked_lists/P01_RemoveDups.java) | 1. `HashSet` buffer<br>2. No buffer (runner pointer) | $O(N)$<br>$O(N^2)$ | $O(N)$<br>$O(1)$ |
| 2.2 Return Kth to Last | [P02_ReturnKthToLast.java](src/ctci/ch02_linked_lists/P02_ReturnKthToLast.java) | 1. Recursive with counter<br>2. Iterative two-pointer | $O(N)$<br>$O(N)$ | $O(N)$<br>$O(1)$ |
| 2.3 Delete Middle Node | [P03_DeleteMiddleNode.java](src/ctci/ch02_linked_lists/P03_DeleteMiddleNode.java) | 1. In-place copy & skip | $O(1)$ | $O(1)$ |
| 2.4 Partition | [P04_Partition.java](src/ctci/ch02_linked_lists/P04_Partition.java) | 1. Stable two-list merge<br>2. Head/tail prepend & append | $O(N)$<br>$O(N)$ | $O(1)$<br>$O(1)$ |
| 2.5 Sum Lists | [P05_SumLists.java](src/ctci/ch02_linked_lists/P05_SumLists.java) | 1. Reverse iterative & recursive<br>2. Forward recursive with zero-padding | $O(\max(A,B))$ | $O(\max(A,B))$ |
| 2.6 Palindrome | [P06_Palindrome.java](src/ctci/ch02_linked_lists/P06_Palindrome.java) | 1. Reverse & compare<br>2. Fast/slow + stack<br>3. Recursive | $O(N)$<br>$O(N)$<br>$O(N)$ | $O(N)$<br>$O(N)$<br>$O(N)$ |
| 2.7 Intersection | [P07_Intersection.java](src/ctci/ch02_linked_lists/P07_Intersection.java) | 1. `HashSet` node references<br>2. Tail & length alignment | $O(A+B)$<br>$O(A+B)$ | $O(A)$<br>$O(1)$ |
| 2.8 Loop Detection | [P08_LoopDetection.java](src/ctci/ch02_linked_lists/P08_LoopDetection.java) | 1. `HashSet` visited nodes<br>2. Floyd's fast/slow pointers | $O(N)$<br>$O(N)$ | $O(N)$<br>$O(1)$ |

### 3. Cracking the Coding Interview — Chapter 03: Stacks & Queues

| Problem | File | Approaches | Time | Space |
| :--- | :--- | :--- | :--- | :--- |
| 3.1 Three in One | [P01_ThreeInOne.java](src/ctci/ch03_stacks_queues/P01_ThreeInOne.java) | 1. Fixed division (`FixedMultiStack`)<br>2. Circular flexible division (`FlexibleMultiStack`) | $O(1)$<br>Amort. $O(1)$ | $O(N)$<br>$O(N)$ |
| 3.2 Stack Min | [P02_StackMin.java](src/ctci/ch03_stacks_queues/P02_StackMin.java) | 1. Node with local `min`<br>2. Auxiliary `minStack` | $O(1)$<br>$O(1)$ | $O(N)$<br>$O(N)$ |
| 3.3 Stack of Plates | [P03_StackOfPlates.java](src/ctci/ch03_stacks_queues/P03_StackOfPlates.java) | 1. `SetOfStacks` + `popAt(index)` rollover | $O(1)$ / $O(N)$ | $O(N)$ |
| 3.4 Queue via Stacks | [P04_QueueViaStacks.java](src/ctci/ch03_stacks_queues/P04_QueueViaStacks.java) | 1. Two stacks with lazy shift | Amort. $O(1)$ | $O(N)$ |
| 3.5 Sort Stack | [P05_SortStack.java](src/ctci/ch03_stacks_queues/P05_SortStack.java) | 1. Single auxiliary stack | $O(N^2)$ | $O(N)$ |
| 3.6 Animal Shelter | [P06_AnimalShelter.java](src/ctci/ch03_stacks_queues/P06_AnimalShelter.java) | 1. Separate `Dog`/`Cat` queues + timestamp | $O(1)$ | $O(N)$ |

### 4. DSA — Arrays, Hashing & Sliding Window

| Problem | File | Approaches | Time | Space |
| :--- | :--- | :--- | :--- | :--- |
| Subarray Sum Equals K | [SubarraySumEqualsK.java](src/dsa/arrays_hashing_sliding_window/SubarraySumEqualsK.java) | 1. Brute force<br>2. Prefix sum + frequency map | $O(N^2)$<br>$O(N)$ | $O(1)$<br>$O(N)$ |
| Longest Substring Without Repeating Chars | [LongestSubstringWithoutRepeatingChar.java](src/dsa/arrays_hashing_sliding_window/LongestSubstringWithoutRepeatingChar.java) | 1. Sliding window + `HashSet`<br>2. Sliding window + last-seen index `HashMap` | $O(N)$<br>$O(N)$ | $O(\min(N,M))$<br>$O(\min(N,M))$ |

### 5. Core Java — Concurrency & Streams

- **Concurrency**:
  - [NonThreadSafeDemo.java](src/java_core/concurrency/NonThreadSafeDemo.java) — Demonstrates `ConcurrentModificationException` on `ArrayList` under concurrent read/write.
  - [ConcurrentCollectionsDemo.java](src/java_core/concurrency/ConcurrentCollectionsDemo.java) — Demonstrates `CopyOnWriteArrayList` (fail-safe snapshot iteration) and `ConcurrentHashMap` (atomic `merge`).
- **Java 8 Stream API (Airtel Payment Bank Prep)**:
  - [DuplicateTransactionCompositeKey.java](src/java_core/streams/DuplicateTransactionCompositeKey.java) — Deduplicate transactions keeping latest timestamp (`String` composite key vs type-safe `TxnKey` record).
  - [HighestPaidEmployeePerDepartment.java](src/java_core/streams/HighestPaidEmployeePerDepartment.java) — Two approaches (`Collectors.groupingBy` + `collectingAndThen(maxBy)` and `Collectors.toMap` + `BinaryOperator.maxBy`).
  - [TopKFrequentElements.java](src/java_core/streams/TopKFrequentElements.java) — Top $K$ frequent words (`PriorityQueue` min-heap $O(N \log K)$ vs pure stream sort $O(N \log N)$).

## Running Tests

```bash
javac -d _out src/ctci/ch01_arrays_strings/*.java src/ctci/ch02_linked_lists/*.java src/ctci/ch03_stacks_queues/*.java src/dsa/arrays_hashing_sliding_window/*.java src/java_core/concurrency/*.java src/java_core/streams/*.java test/*.java
java -cp _out AllTests
```
