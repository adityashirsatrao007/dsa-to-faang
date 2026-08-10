# 01 · The 12-Week Roadmap (Zero → FAANG-Ready)

> This is the **master schedule** for the whole repo. Each week = one new topic block + revision. You don't need anything outside this repo; every module it points to lives here.

**Time budget:** 1.5–2 hrs/day, 6 days/week. Day 7 = rest + light review.
**Daily formula:** `Read module (30 min) → S.H.A.R.P. on 2-3 problems (60 min) → Complexity + rejection log (15 min)`.

---

## The progression philosophy

FAANG interviews don't test *what algorithms you know* — they test **how you go from a blank screen to a correct, optimal, well-explained solution**. So the roadmap is ordered by **thinking-dependency**, not by data-structure taxonomy:

1. First teach you **how to count work** (Big-O) and **how to decompose** (recursion).
2. Then teach the **two workhorse patterns** (hash map, two pointers) that instantly solve ~40% of mediums.
3. Then the **shapes**: linear (lists, stacks), then non-linear (trees, graphs).
4. Then **exploration** (backtracking) and **optimization** (greedy, DP).
5. Then the **icing** (bit tricks, trie) and finally **the game** (mock interviews).

Each week ends with a **milestone check**. If you can't do the milestone blindfolded, repeat the week — that's normal, not failure.

---

## Week-by-Week

### 🟢 Week 1 — Foundations: Big-O, Arrays, Strings, Recursion
**Read:**
- [`_FOUNDATIONS/01-time-complexity.md`](../_FOUNDATIONS/01-time-complexity.md)
- [`_FOUNDATIONS/02-complexity-mastery.md`](../_FOUNDATIONS/02-complexity-mastery.md)
- [`_DATA-STRUCTURES/01-arrays.md`](../_DATA-STRUCTURES/01-arrays.md)
- [`_DATA-STRUCTURES/02-strings.md`](../_DATA-STRUCTURES/02-strings.md)
- [`_FOUNDATIONS/03-recursion.md`](../_FOUNDATIONS/03-recursion.md)

**Practice targets (all in this repo's question bank):**
- 1D array manipulation, in-place rotation/reversal
- Prefix sums (`Subarray sum == k`)
- String basics: palindrome, anagram, char counting with array-of-26
- Recursion: factorial, Fibonacci, string reversal, `pow(x,n)`

**Milestone (blindfolded):** Derive Big-O of any 3-nested-loop function by inspection. Code `reverse array in place`, `fibonacci memoized`, and `count vowels` — each with a spoken complexity derivation.

---

### 🟢 Week 2 — Hash Maps, Two Pointers, Prefix Sums
**Read:**
- [`_DATA-STRUCTURES/03-hash-maps.md`](../_DATA-STRUCTURES/03-hash-maps.md)
- [`_ALGORITHMS/01-two-pointers.md`](../_ALGORITHMS/01-two-pointers.md)

**Practice targets:** Two Sum, Three Sum, Group Anagrams, Top K Frequent, Longest Consecutive Sequence, Remove Duplicates in-place, Container With Most Water.

**The insight to internalize:** *"When you can't do better by iteration order, ask: what do I already know? Store it. Hash map turns lookups from O(n) → O(1)."*

**Milestone:** Solve `Two Sum`, `3Sum`, `container with most water` with full S.H.A.R.P. + dry-run + complexity, each in < 20 min.

---

### 🟢 Week 3 — Sliding Window + Binary Search
**Read:**
- [`_ALGORITHMS/02-sliding-window.md`](../_ALGORITHMS/02-sliding-window.md)
- [`_ALGORITHMS/03-binary-search.md`](../_ALGORITHMS/03-binary-search.md)

**Practice targets:** Max Sum Subarray of Size K, Longest Substring Without Repeating, Minimum Window Substring, Permutation in String; Vanilla Binary Search, Search in Rotated Sorted Array, Find Peak Element, Kth Smallest.

**Milestone:** For any "contiguous subarray" problem, immediately say "window or prefix-sum"; for any "sorted/monotonic predicate" say "binary search." Code `minWindow` from a blank screen.

---

### 🟢 Week 4 — Linked Lists, Stacks, Queues
**Read:**
- [`_DATA-STRUCTURES/04-linked-lists.md`](../_DATA-STRUCTURES/04-linked-lists.md)
- [`_DATA-STRUCTURES/05-stacks-queues.md`](../_DATA-STRUCTURES/05-stacks-queues.md)

**Practice targets:** Reverse Linked List (iterative + recursive), Middle of LL (slow/fast), Merge Two Sorted Lists, Detect Cycle; Valid Parentheses, Min Stack, Monotonic Stack problems (Next Greater Element), Implement Queue with Stacks.

**Milestone:** Reverse a linked list blindfolded with both approaches + drawing. Explain *why* monotonic stack solves "next greater element" in O(n).

---

### 🟢 Week 5 — Recursion + Backtracking (The Exploration Family)
**Read:**
- [`_ALGORITHMS/04-backtracking.md`](../_ALGORITHMS/04-backtracking.md) (revisit recursion module)

**Practice targets:** Subsets, Permutations, Combinations, Combination Sum, N-Queens, Sudoku Solver, Word Search, Generate Parentheses, Letter Combinations of a Phone Number.

**Milestone:** For any "generate all …" problem: draw the **decision tree** before writing code. Keep the same skeleton for subsets/perms/combos (recursion → choices loop → recursive call → undo).

---

### 🟢 Week 6 — Trees & BST (Amazon's favourite)
**Read:**
- [`_DATA-STRUCTURES/07-trees.md`](../_DATA-STRUCTURES/07-trees.md)
- [`_DIAGRAMS/tree-traversals.excalidraw`](../_DIAGRAMS/tree-traversals.excalidraw)

**Practice targets:** All 3 traversals (rec + iter), Max Depth, Invert Tree, Validate BST, Lowest Common Ancestor, Level Order, Diameter, Path Sum III, Serialize/Deserialize.

**Milestone:** Every traversal both recursive AND iterative, while drawing the execution. Validate BST in O(n) — and explain why comparing `min/max` bounds works.

---

### 🟢 Week 7 — Heaps, Greedy, Intervals
**Read:**
- [`_DATA-STRUCTURES/06-heaps.md`](../_DATA-STRUCTURES/06-heaps.md)
- [`_ALGORITHMS/05-greedy.md`](../_ALGORITHMS/05-greedy.md)

**Practice targets:** Kth Largest Element, Top K Frequent, Merge K Sorted Lists, Find Median from Data Stream, Meeting Rooms II, Non-overlapping Intervals, Jump Game I/II, Gas Station.

**Milestone:** Recognize the "*Top-K / Kth / smallest-largest combos*" → heap reflex, and the "*locally optimal is provably global*" greed reflex with an exchange-argument sketch.

---

### 🟢 Week 8 — Graphs (Google's favourite)
**Read:**
- [`_DATA-STRUCTURES/08-graphs.md`](../_DATA-STRUCTURES/08-graphs.md)
- [`_ALGORITHMS/07-graph-algorithms.md`](../_ALGORITHMS/07-graph-algorithms.md)
- [`_DATA-STRUCTURES/10-union-find.md`](../_DATA-STRUCTURES/10-union-find.md)

**Practice targets:** Number of Islands, Clone Graph, Course Schedule (topo), Rotting Oranges, Pacific Atlantic, Network Delay (Dijkstra), Accounts Merge (union-find), Word Ladder.

**Milestone:** For any problem, ask "is this *reachability* (BFS/DFS), *ordering* (topo), *shortest path* (BFS/Dijkstra), or *connectivity* (union-find)?" — and draw the graph from the English.

---

### 🟢 Week 9 — Dynamic Programming I (1D)
**Read:**
- [`_ALGORITHMS/06-dynamic-programming.md`](../_ALGORITHMS/06-dynamic-programming.md) (first half)

**Practice targets:** Climbing Stairs, House Robber, Coin Change, Decode Ways, Longest Palindromic Substring, Word Break, Unique Paths.

**The three passes (this is the whole game):**
1. **Recursive** (brute :top): draw the recursion tree, count redundant nodes → that's why memoization helps.
2. **Memoized DFS** (top-down O(n) space-aware).
3. **Tabulation** (bottom-up, possibly space-optimized to O(1)).

**Milestone:** Go from brute → memo → tab → space-optimized for `Coin Change` on paper in 20 min, with justification for each step.

---

### 🟢 Week 10 — Dynamic Programming II (2D + classics)
**Read:**
- [`_ALGORITHMS/06-dynamic-programming.md`](../_ALGORITHMS/06-dynamic-programming.md) (second half)

**Practice targets:** Longest Common Subsequence, Edit Distance, Longest Increasing Subsequence (patience), 0/1 Knapsack (subset sum), Maximal Square, Burst Balloons, Matrix Chain.

**Milestone:** For any 2D recurrence: label rows & columns, write `dp[i][j] = ...`, then derive the direction of fill, then optimize space by reducing to 2 rows or 1 row. Draw the table for LCS by hand.

---

### 🟢 Week 11 — Bit Manipulation, Trie, Math Tricks
**Read:**
- [`_ALGORITHMS/09-bit-manipulation.md`](../_ALGORITHMS/09-bit-manipulation.md)
- [`_DATA-STRUCTURES/09-trie.md`](../_DATA-STRUCTURES/09-trie.md)
- [`_ALGORITHMS/10-math-tricks.md`](../_ALGORITHMS/10-math-tricks.md)

**Practice targets:** Single Number (XOR), Counting Bits, Bitmask Subsets, Power of Two; Implement Trie, Word Search II, Maximum XOR of Two Numbers; GCD, Prime sieve, Modular exponentiation.

**Milestone:** The 5 bit tricks (AND=1, XOR=1, MSB, lowbit, mask) nailed, reverse binary/etc. Trie `insert/search/startsWith` + a trie-based problem.

---

### 🟢 Week 12 — Mock Interview Gauntlet
**Read:**
- [`_THINKING/01-problem-solving-framework.md`](../_THINKING/01-problem-solving-framework.md)
- [`_INTERVIEW/01-how-to-answer.md`](../_INTERVIEW/01-how-to-answer.md)
- [`_INTERVIEW/02-dry-run-technique.md`](../_INTERVIEW/02-dry-run-technique.md)
- [`_INTERVIEW/04-interviewer-psychology.md`](../_INTERVIEW/04-interviewer-psychology.md)
- [`_INTERVIEW/03-company-breakdown.md`](../_INTERVIEW/03-company-breakdown.md)
- [`_INTERVIEW/06-company-question-bank.md`](../_INTERVIEW/06-company-question-bank.md)

**The drill (do 2/day, timed 45min, talking out loud full S.H.A.R.P.):**
1. Pick a `[EASY]`/`[MED]` from the bank. Do it cold, no notes, voice-recording your talk-track.
2. After each: self-grade with the interview rubric (link in `04-interviewer-psychology.md`).
3. Rotate companies weekly: Google-mode one week, Amazon-mode next, etc.

**Milestone:** Husband + correct + optimal + dry-run + complexity, with zero hints, for a random `[MED]` and a known `[HARD]`.

---

## Right before the interview (last 3 days)
1. Re-read only: S.H.A.R.P., Complexity cheat-sheet, dry-run technique, company breakdown.
2. For your target company, re-solve its **top 20 tagged questions** (bank `_INTERVIEW/06`).
3. Sleep properly. Seriously — sleep is a leetcode multiplier.

---

Next → [`_FOUNDATIONS/01-time-complexity.md`](../_FOUNDATIONS/01-time-complexity.md) · Back to [README](../README.md)