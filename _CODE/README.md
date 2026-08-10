# _CODE · Solved Problems with Dry Runs

> Every solution here is **complete, commented, and traced**. Use these as the reference implementations. Language: Python (with notes on C++/Java where they differ). Each file follows the repo convention: `Brute → Optimal → Dry run → Complexity`.

## Index

| File | Problem | Pattern |
|------|---------|---------|
| `01-two-sum.py` | Two Sum | Hash map |
| `02-max-subarray.py` | Maximum Subarray (Kadane) | DP / running max |
| `03-longest-substring.py` | Longest Substring Without Repeating | Sliding window |
| `04-valid-parentheses.py` | Valid Parentheses | Stack |
| `05-linked-list-tricks.py` | Reverse / Middle / Cycle | Linked list pointers |
| `06-tree-traversals.py` | Pre/In/Post + Level order | Tree DFS/BFS |
| `07-binary-search.py` | Search + first/last + rotated | Binary search shapes |
| `08-backtracking.py` | Subsets / Perms / N-Queens | Backtracking |
| `09-dp-classics.py` | Climbing Stairs / Coin Change / LIS | Dynamic programming |
| `10-graph-algorithms.py` | BFS/DFS / topo / Dijkstra / union-find | Graph algorithms |
| `11-heap-problems.py` | Kth largest / top-K / median | Heap |
| `12-bit-tricks.py` | Single number / count bits / power of two | Bit manipulation |

> **To run:** `python3 <file>`. Each file has `assert`s that verify the dry-run results — run and they pass, proving correctness.

---

## The problem-solving template every file follows

```python
"""
PROBLEM:   ...
INPUT:     ...
HINT CODE: pattern name

1) BRUTE:   ... O(n^2)
2) WHY WASTE: ...
3) OPTIMAL: ... O(n)  space O(n)
4) DRY RUN: table inline via asserts
"""
```

Now go solve the ones in `_INTERVIEW/06-company-question-bank.md` yourself (S.H.A.R.P. first!), then compare notes here.

---

## Learn by building, not by reading

Before opening a file, try these roads:
1. Read the problem, set a 20-minute timer, attempt it.
2. Only after your attempt, open the reference to compare patterns + complexity rationale.
3. Re-solve the same problem next week from memory with a spoken dry run.

---

**Next:** back to [README](../README.md)