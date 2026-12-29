# DSA Patterns in Java

A structured collection of Data Structures and Algorithms problems solved using **Java**, organized by problem-solving patterns rather than individual topics.

This repository documents my DSA learning journey, focusing on recognizing patterns, understanding optimal approaches, and analyzing time and space complexity.

## Goals

- Strengthen problem-solving and logical thinking.
- Understand commonly used DSA patterns.
- Improve time and space complexity analysis.
- Prepare for technical interviews and software developer placements.
- Maintain consistent coding practice.

## Technologies & Platforms

- **Language:** Java
- **Practice Platform:** LeetCode
- **IDE:** IntelliJ IDEA / VS Code
- **Organization:** Pattern-based learning

## Progress Tracker

| # | Pattern | Solved | Folder |
|---|---|---|---|
| 1 | Hashing | 0 / 6 | `01-hashing` |
| 2 | Two Pointers | 0 / 9 | `02-two-pointers` |
| 3 | Sliding Window | 0 / 6 | `03-sliding-window` |
| 4 | Prefix Sum | 0 / 4 | `04-prefix-sum` |
| 5 | Binary Search | 0 / 6 | `05-binary-search` |
| 6 | Stack | 0 / 6 | `06-stack` |
| 7 | Monotonic Stack | 0 / 4 | `07-monotonic-stack` |
| 8 | Linked List (Fast/Slow) | 0 / 6 | `08-linked-list` |
| 9 | Trees (DFS/BFS) | 0 / 10 | `09-trees` |
| 10 | Heap / Top-K | 0 / 5 | `10-heap` |
| 11 | Backtracking | 0 / 6 | `11-backtracking` |
| 12 | Graphs (BFS/DFS/Topo/DSU) | 0 / 9 | `12-graphs` |
| 13 | DP: 1D | 0 / 10 | `13-dp-1d` |
| 14 | DP: 2D, Knapsack, LCS | 0 / 10 | `14-dp-2d` |
| 15 | Greedy | 0 / 4 | `15-greedy` |
| 16 | Intervals | 0 / 4 | `16-intervals` |
| 17 | Trie | 0 / 3 | `17-trie` |
| 18 | Bit Manipulation / Cyclic Sort | 0 / 4 | `18-bit-cyclic-sort` |

**Total Progress: 0 / 112 problems (0%)**

*I update this tracker weekly based on my completed solutions.*

## Repository Structure

```text
DSA-Patterns-Java/
│
├── 01-hashing/
├── 02-two-pointers/
├── 03-sliding-window/
├── 04-prefix-sum/
├── 05-binary-search/
├── 06-stack/
├── 07-monotonic-stack/
├── 08-linked-list/
├── 09-trees/
├── 10-heap/
├── 11-backtracking/
├── 12-graphs/
├── 13-dp-1d/
├── 14-dp-2d/
├── 15-greedy/
├── 16-intervals/
├── 17-trie/
└── 18-bit-cyclic-sort/
```

Each folder contains individual Java files for problems belonging to that pattern.

## Coding Conventions

- One folder per DSA pattern.
- One Java file per problem.
- File naming convention: `P<number>_<ProblemName>.java`.
- Every solution includes a header comment explaining the problem, pattern recognition, and complexity.
- One problem per Git commit.

### Example

```java
/**
 * 217. Contains Duplicate (Easy)
 * Pattern: Hashing
 * Link: https://leetcode.com/problems/contains-duplicate/
 * Recognized by: Duplicate detection requires fast lookup,
 * so a HashSet is suitable.
 * Time: O(n)
 * Space: O(n)
 */

import java.util.HashSet;

public class P0217_ContainsDuplicate {

    // Solution
}
```

## Pattern Recognition Cheatsheet

| Problem Clue | Think About |
|---|---|
| Contiguous subarray or substring | Sliding Window / Prefix Sum |
| Sorted array | Binary Search / Two Pointers |
| Combinations, permutations, subsets | Backtracking |
| Minimum, maximum, or number of ways | Dynamic Programming / Greedy |
| Shortest path in an unweighted graph | BFS |
| Top K elements | Heap |
| Linked list cycle or middle | Fast and Slow Pointers |
| Prerequisites or dependencies | Topological Sort |
| Next greater or smaller element | Monotonic Stack |

## How to Run a Java File

Compile:

```bash
javac 01-hashing/P0217_ContainsDuplicate.java
```

Run:

```bash
java -cp 01-hashing P0217_ContainsDuplicate
```

Run these commands from the repository root directory. Each solution should have its own `main()` method for standalone execution.

## Git Commit Convention

Each problem gets its own commit.

**Adding a solution:**

```text
Add 217 Contains Duplicate (Hashing)
```

**Revising a solution:**

```text
Revise 217 Contains Duplicate
```

## Learning Approach

For every problem, I aim to:

1. Understand the problem statement.
2. Identify the suitable DSA pattern.
3. Develop a straightforward solution.
4. Optimize the approach.
5. Analyze time and space complexity.
6. Implement and test the solution in Java.

---

**Note:** This is my personal DSA learning repository. Solutions and approaches may be improved as I gain more problem-solving experience.

 Consistency, practice, and continuous improvement!
