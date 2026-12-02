# Cracking the Coding Interview Practice & Other DSA

A structured collection of Java solutions for **Cracking the Coding Interview** problems, core Java concurrency concepts, and company-specific interview preparation.

## Repository Structure

```text
.
├── src/
│   ├── Chapter01_Arrays_Strings/        # CTCI Chapter 1: Arrays and Strings
│   │   ├── OneAway.java
│   │   ├── Palindrome_Permutation.java
│   │   ├── StringCompression.java
│   │   └── URLify.java
│   └── Important_Topics/                # Core Java & Concurrency
│       ├── Concurrent_Collection.java
│       └── Non_Threadsafe.java
└── Airtel_Payment_Bank_Prep/            # Company-specific Interview Prep
    └── src/
        └── Java_8_Stream_API/
            └── Highest_Paid_Employee_Per_Department.java
```

## Topics Covered

### 1. Cracking the Coding Interview — Chapter 01: Arrays & Strings
- [OneAway.java](src/Chapter01_Arrays_Strings/OneAway.java) — Check if two strings are one edit (insert, remove, or replace) away.
- [Palindrome_Permutation.java](src/Chapter01_Arrays_Strings/Palindrome_Permutation.java) — Check if a string is a permutation of a palindrome.
- [StringCompression.java](src/Chapter01_Arrays_Strings/StringCompression.java) — Basic string compression using counts of repeated characters.
- [URLify.java](src/Chapter01_Arrays_Strings/URLify.java) — Replace spaces in a character array with `%20` in-place.

### 2. Important Topics — Java Concurrency
- [Concurrent_Collection.java](src/Important_Topics/Concurrent_Collection.java) — Thread-safe collection usage (`CopyOnWriteArrayList`).
- [Non_Threadsafe.java](src/Important_Topics/Non_Threadsafe.java) — Demonstrating `ConcurrentModificationException` / non-thread-safe behavior vs thread-safe collections.

### 3. Interview Prep — Java 8 Stream API
- [Highest_Paid_Employee_Per_Department.java](Airtel_Payment_Bank_Prep/src/Java_8_Stream_API/Highest_Paid_Employee_Per_Department.java) — Finding the highest paid employee in each department using Java 8 Streams.
