

# Assessment Solutions

This repository contains solutions to a set of coding problems provided as part of an assessment. All solutions are implemented in **Java**. Each problem has its own folder containing a single `Solution.java` file.

---

## Folder Structure

```
assessment/
├── add-two-numbers/
│   └── Solution.java
├── jump-game/
│   └── Solution.java
├── last-stone-weight/
│   └── Solution.java
├── longest-substring-without-repeating-characters/
│   └── Solution.java
├── product-of-array-except-self/
│   └── Solution.java
├── search-in-rotated-sorted-array/
│   └── Solution.java
├── sort-characters-by-frequency/
│   └── Solution.java
└── two-sum/
    └── Solution.java
```

---

## Problems and Approaches

### 1. Product of Array Except Self

* **Problem:** Return an array where each element is the product of all other elements except itself, without using division.
* **Approach:** Compute prefix and suffix products in a single pass.
* **Complexity:** O(n) time, O(1) extra space.

---

### 2. Sort Characters by Frequency

* **Problem:** Return a string sorted in decreasing order of character frequency.
* **Approach:** Count character frequencies with a HashMap and sort characters by frequency.
* **Complexity:** O(n + k log k), where k = number of unique characters.

---

### 3. Two Sum

* **Problem:** Return indices of two numbers in an array that sum to a target.
* **Approach:** Use a HashMap to track previously seen numbers and their indices.
* **Complexity:** O(n) time, O(n) space.

---

### 4. Last Stone Weight

* **Problem:** Simulate repeatedly smashing the two heaviest stones.
* **Approach:** Use a max-heap (PriorityQueue) to always pick the two largest stones.
* **Complexity:** O(n log n) time, O(n) space.

---

### 5. Search in Rotated Sorted Array

* **Problem:** Find the index of a target in a rotated sorted array in O(log n) time.
* **Approach:** Modified binary search to determine which half is sorted.
* **Complexity:** O(log n) time, O(1) space.

---

### 6. Longest Substring Without Repeating Characters

* **Problem:** Find the length of the longest substring without repeating characters.
* **Approach:** Sliding window with a HashMap to track last occurrence of characters.
* **Complexity:** O(n) time, O(min(n, k)) space.

---

### 7. Jump Game

* **Problem:** Determine if you can reach the last index from the first index in an array of jumps.
* **Approach:** Greedy approach tracking the farthest reachable index.
* **Complexity:** O(n) time, O(1) space.

---

### 8. Add Two Numbers

* **Problem:** Add two numbers represented as linked lists and return the sum as a linked list.
* **Approach:** Traverse both linked lists, adding digits and carrying over.
* **Complexity:** O(max(m, n)) time, O(max(m, n)) space.

---

## How to Run

1. Navigate to the folder of the problem you want to run.
2. Compile the Java file:

```bash
javac Solution.java
```

3. Run the program:

```bash
java Solution
```

*(You may need to write a small main method to test the solution with sample inputs.)*

---

## Notes

* All solutions are implemented in **Java**.
* Each file is self-contained and can be run independently.
* Solutions are optimized for readability, efficiency, and adhere to the problem constraints.

