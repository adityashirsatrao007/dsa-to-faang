# 🗺️ DSA to FAANG — One File, Full Course

<a id="dsa-to-faang-course"></a>

**From zero to FAANG interview readiness in a single self-contained document.** Foundations → thinking → data structures → algorithms → interview craft → question bank → 12 verified reference solutions. Every diagram is rendered inline as hand-*drawn*-style SVG; every cross-reference jumps to an anchor *in this file*; every code solution runs via `bash _CODE/selftest.sh`.

> **Reading order is the order of this document.** Modules mentioned by the roadmap below are physically present below in the same order. The `_FOUNDATIONS/`, `_THINKING/`, `_DATA-STRUCTURES/`, `_ALGORITHMS/`, `_INTERVIEW/`, `_CODE/` folders remain as mirrors for diffing and tooling.
>
> **How to use:** read top-to-bottom, twice. First pass: get the shape. Second pass: implement each data structure and algorithm yourself in a scratch file before looking at the reference solution at the bottom.

---

## Table of Contents

1. [Phase 1 · Foundations](#phase-1--foundations)
   - [01 · Time & Space Complexity](#sec-time-complexity) · [02 · Complexity Mastery](#sec-complexity-mastery) · [03 · Recursion](#sec-recursion)
2. [Phase 2 · How to Think](#phase-2--how-to-think)
   - [01 · Problem-Solving Framework](#sec-problem-solving-framework) · [02 · Pattern Recognition](#sec-pattern-recognition)
3. [Phase 3 · Data Structures](#phase-3--data-structures)
   - [Arrays](#sec-arrays) · [Strings](#sec-strings) · [Hash Maps](#sec-hash-maps) · [Linked Lists](#sec-linked-lists) · [Stacks & Queues](#sec-stacks-queues) · [Heaps](#sec-heaps) · [Trees](#sec-trees) · [Graphs](#sec-graphs) · [Trie](#sec-trie) · [Union-Find](#sec-union-find)
4. [Phase 4 · Algorithms](#phase-4--algorithms)
   - [Two Pointers](#sec-two-pointers) · [Sliding Window](#sec-sliding-window) · [Binary Search](#sec-binary-search) · [Backtracking](#sec-backtracking) · [Greedy](#sec-greedy) · [Dynamic Programming](#sec-dynamic-programming) · [Graph Algorithms](#sec-graph-algorithms) · [Sorting & Searching](#sec-sorting-searching) · [Bit Manipulation](#sec-bit-manipulation) · [Math Tricks](#sec-math-tricks)
5. [Phase 5 · The Interview](#phase-5--the-interview)
   - [How to Answer](#sec-how-to-answer) · [Dry-Run Technique](#sec-dry-run-technique) · [Company Breakdown](#sec-company-breakdown) · [Interviewer Psychology](#sec-interviewer-psychology) · [Behavioral](#sec-behavioral) · [2024-26 Question Bank](#sec-company-question-bank)
6. [Roadmap · Build Sequence](#roadmap--build-sequence)
7. [Reference Solutions (12 verified)](#reference-solutions-12-verified)

---

## Roadmap · Build Sequence

<a id="roadmap--build-sequence"></a>
## 01 · The 12-Week Roadmap (Zero → FAANG-Ready)

> This is the **master schedule** for the whole repo. Each week = one new topic block + revision. You don't need anything outside this repo; every module it points to lives here.

**Time budget:** 1.5–2 hrs/day, 6 days/week. Day 7 = rest + light review.
**Daily formula:** `Read module (30 min) → S.H.A.R.P. on 2-3 problems (60 min) → Complexity + rejection log (15 min)`.

---

### The progression philosophy

FAANG interviews don't test *what algorithms you know* — they test **how you go from a blank screen to a correct, optimal, well-explained solution**. So the roadmap is ordered by **thinking-dependency**, not by data-structure taxonomy:

1. First teach you **how to count work** (Big-O) and **how to decompose** (recursion).
2. Then teach the **two workhorse patterns** (hash map, two pointers) that instantly solve ~40% of mediums.
3. Then the **shapes**: linear (lists, stacks), then non-linear (trees, graphs).
4. Then **exploration** (backtracking) and **optimization** (greedy, DP).
5. Then the **icing** (bit tricks, trie) and finally **the game** (mock interviews).

Each week ends with a **milestone check**. If you can't do the milestone blindfolded, repeat the week — that's normal, not failure.

---

### Week-by-Week

#### 🟢 Week 1 — Foundations: Big-O, Arrays, Strings, Recursion
**Read:**
- [Time & Space Complexity — from scratch, with derivations](#sec-time-complexity)
- [Complexity Mastery — proofs, amortized analysis, tighter bounds](#sec-complexity-mastery)
- [Arrays — the canvas for ~60% of problems](#sec-arrays)
- [Strings — char-level mechanics that win rounds](#sec-strings)
- [Recursion — the gateway to trees, backtracking, and DP](#sec-recursion)

**Practice targets (all in this repo's question bank):**
- 1D array manipulation, in-place rotation/reversal
- Prefix sums (`Subarray sum == k`)
- String basics: palindrome, anagram, char counting with array-of-26
- Recursion: factorial, Fibonacci, string reversal, `pow(x,n)`

**Milestone (blindfolded):** Derive Big-O of any 3-nested-loop function by inspection. Code `reverse array in place`, `fibonacci memoized`, and `count vowels` — each with a spoken complexity derivation.

---

#### 🟢 Week 2 — Hash Maps, Two Pointers, Prefix Sums
**Read:**
- [Hash Maps & Sets — the #1 interview weapon](#sec-hash-maps)
- [Two Pointers — pairing, searching, and in-place in sorted space](#sec-two-pointers)

**Practice targets:** Two Sum, Three Sum, Group Anagrams, Top K Frequent, Longest Consecutive Sequence, Remove Duplicates in-place, Container With Most Water.

**The insight to internalize:** *"When you can't do better by iteration order, ask: what do I already know? Store it. Hash map turns lookups from O(n) → O(1)."*

**Milestone:** Solve `Two Sum`, `3Sum`, `container with most water` with full S.H.A.R.P. + dry-run + complexity, each in < 20 min.

---

#### 🟢 Week 3 — Sliding Window + Binary Search
**Read:**
- [Sliding Window — contiguous subarray/substring solved in O(n)](#sec-sliding-window)
- [Binary Search — the 1-in-1000 classic](#sec-binary-search)

**Practice targets:** Max Sum Subarray of Size K, Longest Substring Without Repeating, Minimum Window Substring, Permutation in String; Vanilla Binary Search, Search in Rotated Sorted Array, Find Peak Element, Kth Smallest.

**Milestone:** For any "contiguous subarray" problem, immediately say "window or prefix-sum"; for any "sorted/monotonic predicate" say "binary search." Code `minWindow` from a blank screen.

---

#### 🟢 Week 4 — Linked Lists, Stacks, Queues
**Read:**
- [Linked Lists — pointer chess, slow-fast, references](#sec-linked-lists)
- [Stacks & Queues — LIFO/FIFO and the monotonic-stack superpower](#sec-stacks-queues)

**Practice targets:** Reverse Linked List (iterative + recursive), Middle of LL (slow/fast), Merge Two Sorted Lists, Detect Cycle; Valid Parentheses, Min Stack, Monotonic Stack problems (Next Greater Element), Implement Queue with Stacks.

**Milestone:** Reverse a linked list blindfolded with both approaches + drawing. Explain *why* monotonic stack solves "next greater element" in O(n).

---

#### 🟢 Week 5 — Recursion + Backtracking (The Exploration Family)
**Read:**
- [Backtracking — explore every possibility, with pruning](#sec-backtracking) (revisit recursion module)

**Practice targets:** Subsets, Permutations, Combinations, Combination Sum, N-Queens, Sudoku Solver, Word Search, Generate Parentheses, Letter Combinations of a Phone Number.

**Milestone:** For any "generate all …" problem: draw the **decision tree** before writing code. Keep the same skeleton for subsets/perms/combos (recursion → choices loop → recursive call → undo).

---

#### 🟢 Week 6 — Trees & BST (Amazon's favourite)
**Read:**
- [Trees & BST — the most-asked structure, period](#sec-trees)
- [`_DIAGRAMS/tree-traversals.excalidraw`](_DIAGRAMS/svg/tree-traversals.svg)

**Practice targets:** All 3 traversals (rec + iter), Max Depth, Invert Tree, Validate BST, Lowest Common Ancestor, Level Order, Diameter, Path Sum III, Serialize/Deserialize.

**Milestone:** Every traversal both recursive AND iterative, while drawing the execution. Validate BST in O(n) — and explain why comparing `min/max` bounds works.

---

#### 🟢 Week 7 — Heaps, Greedy, Intervals
**Read:**
- [Heaps & Priority Queues — Top-K, median, scheduling](#sec-heaps)
- [Greedy Algorithms — local choice, global optimum](#sec-greedy)

**Practice targets:** Kth Largest Element, Top K Frequent, Merge K Sorted Lists, Find Median from Data Stream, Meeting Rooms II, Non-overlapping Intervals, Jump Game I/II, Gas Station.

**Milestone:** Recognize the "*Top-K / Kth / smallest-largest combos*" → heap reflex, and the "*locally optimal is provably global*" greed reflex with an exchange-argument sketch.

---

#### 🟢 Week 8 — Graphs (Google's favourite)
**Read:**
- [Graphs — model ANY problem as a graph (Google's love)](#sec-graphs)
- [Graph Algorithms — BFS/DFS, Dijkstra, Topological Sort, MST](#sec-graph-algorithms)
- [Union-Find (Disjoint Set) — connectivity in near-O(1)](#sec-union-find)

**Practice targets:** Number of Islands, Clone Graph, Course Schedule (topo), Rotting Oranges, Pacific Atlantic, Network Delay (Dijkstra), Accounts Merge (union-find), Word Ladder.

**Milestone:** For any problem, ask "is this *reachability* (BFS/DFS), *ordering* (topo), *shortest path* (BFS/Dijkstra), or *connectivity* (union-find)?" — and draw the graph from the English.

---

#### 🟢 Week 9 — Dynamic Programming I (1D)
**Read:**
- [Dynamic Programming — the hard one, made mechanical](#sec-dynamic-programming) (first half)

**Practice targets:** Climbing Stairs, House Robber, Coin Change, Decode Ways, Longest Palindromic Substring, Word Break, Unique Paths.

**The three passes (this is the whole game):**
1. **Recursive** (brute :top): draw the recursion tree, count redundant nodes → that's why memoization helps.
2. **Memoized DFS** (top-down O(n) space-aware).
3. **Tabulation** (bottom-up, possibly space-optimized to O(1)).

**Milestone:** Go from brute → memo → tab → space-optimized for `Coin Change` on paper in 20 min, with justification for each step.

---

#### 🟢 Week 10 — Dynamic Programming II (2D + classics)
**Read:**
- [Dynamic Programming — the hard one, made mechanical](#sec-dynamic-programming) (second half)

**Practice targets:** Longest Common Subsequence, Edit Distance, Longest Increasing Subsequence (patience), 0/1 Knapsack (subset sum), Maximal Square, Burst Balloons, Matrix Chain.

**Milestone:** For any 2D recurrence: label rows & columns, write `dp[i][j] = ...`, then derive the direction of fill, then optimize space by reducing to 2 rows or 1 row. Draw the table for LCS by hand.

---

#### 🟢 Week 11 — Bit Manipulation, Trie, Math Tricks
**Read:**
- [Bit Manipulation — the elegant ~15 problems](#sec-bit-manipulation)
- [Trie (Prefix Tree) — prefix matching in O(length)](#sec-trie)
- [Math Tricks — GCD, primes, modular arithmetic for interviews](#sec-math-tricks)

**Practice targets:** Single Number (XOR), Counting Bits, Bitmask Subsets, Power of Two; Implement Trie, Word Search II, Maximum XOR of Two Numbers; GCD, Prime sieve, Modular exponentiation.

**Milestone:** The 5 bit tricks (AND=1, XOR=1, MSB, lowbit, mask) nailed, reverse binary/etc. Trie `insert/search/startsWith` + a trie-based problem.

---

#### 🟢 Week 12 — Mock Interview Gauntlet
**Read:**
- [Problem-Solving Framework (S.H.A.R.P.) — never go blank again](#sec-problem-solving-framework)
- [How to Answer — talk-track, structure, STAR, and the closing pitch](#sec-how-to-answer)
- [The Dry-Run Technique — trace tables that score points](#sec-dry-run-technique)
- [Interviewer Psychology — how you're scored, hints, silence](#sec-interviewer-psychology)
- [Company Breakdown — Google, Amazon, Meta, Microsoft, Apple(+more)](#sec-company-breakdown)
- [Company Question Bank — 100+ tagged, with approaches & dry-run hints](#sec-company-question-bank)

**The drill (do 2/day, timed 45min, talking out loud full S.H.A.R.P.):**
1. Pick a `[EASY]`/`[MED]` from the bank. Do it cold, no notes, voice-recording your talk-track.
2. After each: self-grade with the interview rubric (link in `04-interviewer-psychology.md`).
3. Rotate companies weekly: Google-mode one week, Amazon-mode next, etc.

**Milestone:** Husband + correct + optimal + dry-run + complexity, with zero hints, for a random `[MED]` and a known `[HARD]`.

---

### Right before the interview (last 3 days)
1. Re-read only: S.H.A.R.P., Complexity cheat-sheet, dry-run technique, company breakdown.
2. For your target company, re-solve its **top 20 tagged questions** (bank `_INTERVIEW/06`).
3. Sleep properly. Seriously — sleep is a leetcode multiplier.

---

Next → [Time & Space Complexity — from scratch, with derivations](#sec-time-complexity) · Back to [README](#dsa-to-faang-course)

---

## Phase 1 · Foundations

<a id="phase-1--foundations"></a>
<a id="sec-time-complexity"></a>
### 01 · Time & Space Complexity — from scratch, with derivations

> The single most important page in this repo. Every FAANG loop asks some version of: **"What's the time complexity of your solution? Why?"** If you can derive it, you never memorize it.

---

#### 1. INTUITION — what are we doing?

Complexity answers one question: **how does my runtime grow when the input grows?** We don't want an exact second-count (depends on machine). We want a *growth rate*.

- Input size `n = 1,000` → maybe 0.001s.
- `n = 10,000,000` → is it 0.01s (good) or 10,000s hours (bad)?
- Complexity predicts the *second* number from the *first*, independent of hardware.

**Why interviewers obsess over it:** a candidate who says "it's O(n²) because each of the two loops runs n times" proves they understand *where the work comes from*. A candidate who can't explain it can't optimize, and can't reason about production load.

---

#### 2. DEFINITION — what is Big-O, exactly?

**Big-O (asymptotic upper bound):** we drop constant factors and lower-order terms, keeping only the dominant growth term as `n → ∞`.

Formal: `f(n) = O(g(n))` means there exist constants `c, n₀` such that `f(n) ≤ c·g(n)` for all `n ≥ n₀`.

```
Actual work:  3n² + 7n + 5
Dominant term:                         n²   (quadratic wins for large n)
Constant factor (3) and lower terms:   dropped
Result:                                O(n²)
```

Rule of thumb: **`n²` outgrows `n` outgrows `log n` outgrows `1`.**

---

#### 3. DERIVATION — the 6 ways complexity is born (this is the gold)

You can derive almost every algorithm's complexity from these six generators:

##### 3.1 Consecutive blocks → add
```java
for(...) {...}        // O(n)
for(...) {...}        // O(n)
// Total: O(n) + O(n) = O(2n) = O(n)
```

##### 3.2 Nested loops (independent) → multiply
```java
for (i = 0; i < n; i++)          // n iterations
  for (j = 0; j < n; j++)        // n iterations each
    work;                        // n*n = n²
// O(n²)
```

##### 3.3 Nested loops (dependent ranges) → sum, not product
```java
for (i = 0; i < n; i++)
  for (j = i; j < n; j++)    // j runs n-i times
    work;
// Total iterations = n + (n-1) + ... + 1 = n(n+1)/2 = O(n²)
```
> Derived by **arithmetic series**: `Σ_{i=1..n} i = n(n+1)/2` ≈ `n²/2` → `O(n²)`.

##### 3.4 Halving → logarithm
```java
while (n > 1) { n = n / 2; }
// each step halves n; steps = log₂(n) → O(log n)
```
Binary search, popping from heaps, balanced-tree height. **Whenever the search space divides in half each step, it's `log`.**

##### 3.5 Doubling loop counter → logarithm
```java
for (i = 1; i < n; i *= 2) work;   // 1, 2, 4, 8, ... → O(log n)
```

##### 3.6 Recursion → count nodes in the **recursion tree**
- One recursive call per frame, work `O(1)` per frame, depth `d` → `O(d)`.
- Two recursive calls per frame, binary tree of depth `n` → `O(2ⁿ)`.
- Fibonacci: `T(n) = T(n-1) + T(n-2) + O(1)` → tree has ~`2ⁿ` nodes → exponential.
- Merge sort: `T(n) = 2T(n/2) + O(n)` → **Master Theorem** gives `O(n log n)`.

```
Fibonacci recursion tree (n=4):
                f(4)
              /      \
           f(3)      f(2)
          /    \     /   \
       f(2)   f(1) f(1)  f(0)
       /  \
    f(1) f(0)
Nodes ≈ 2ⁿ  → O(2ⁿ)   ← the "why" behind memoization = cut the shared subtrees
```

> **Master Theorem (quick version):** `T(n) = aT(n/b) + O(n^d)`.
> - if `a < b^d` → `O(n^d)`
> - if `a = b^d` → `O(n^d log n)`
> - if `a > b^d` → `O(n^(log_b a))`
> Example merge sort: `a=2, b=2, d=1` → `2 = 2¹` → `O(n¹ log n) = O(n log n)`. ✅

---

#### 4. The Growth Chart (memorize this shape)

```
### ops
 n!      ▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓   unreachable for n>15
 2ⁿ      ▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓       unreachable for n>25
 n²      ▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓             fine for n<10⁴
 nlog n  ▓▓▓▓▓▓▓▓▓▓▓                   fine for n<10⁶
 n       ▓▓▓▓▓▓                         fine for n<10⁸
 log n   ▓▓                             always fine
 1       ▓                             always fine
----------------- "acceptable" per second, roughly:
```

> Practical guideline (~10⁸ simple ops/sec in Java/C++, ~5×10⁷ in Python/JS):
> - `n ≤ 10⁸` → `O(n)` ok
> - `n ≤ 10⁶` → `O(n log n)` ok
> - `n ≤ 10⁴` → `O(n²)` ok
> - `n ≤ 20–30` → `O(2ⁿ)` / `O(n!)` reachable (this is why backtracking works on small n)

---

#### 5. SPACE COMPLEXITY — same rules, for memory

Runtime is time; **space complexity** is extra memory (usually ignoring the input itself).

```
int[] copy = new int[n];        → O(n) space
int[][] grid = new int[n][n];   → O(n²) space
int[] memo = new int[n+1];      → DP table → O(n) space
int left = 0, right = n-1;      → O(1) space
```

- Recursion also uses **stack space**: depth `d` → `O(d)` space. `fib(n)` recursive → O(n) stack; iterative versions → O(1) (be ready to state this trade).

**Ask interviewer:** "Should I count input size in space?" Usually no; say "excluding the input, my extra space is O(k)". Most FAANG interviewers want the *extra* space figure.

---

#### 6. Common pitfalls (what interviewers catch)

| Mistake | Correct |
|---------|---------|
| "Two nested loops = **always** O(n²)" | Only if both ranges scale with n. Inner `while(j<n && cond) j++` amortizes to O(n) total. |
| "`s.substring(a,b)` is O(1)" | It's O(length) — copying. State it. |
| "Sorting is O(n log n)" but using `Arrays.sort()` on objects | TimSort could be O(n) on nearly-sorted; mention average case. |
| Forgetting recursion stack in space | Add "plus O(h) call-stack for recursion". |
| Saying "O(2n)" | Formal: 2n = O(n). Keep it O(n). |
| Confusing big-O (upper bound), big-Ω (lower), big-Θ (tight) | Interviewer usually asks "runtime"; giving Θ where possible is a flex. |

---

#### 7. INTERVIEW TALK-TRACK (exact words)

> *"This is a single pass — left advances n times and right advances n times, total 2n operations, so **O(n) time**. We use only two integer pointers, so **O(1) extra space**."*

> *"The merge step is O(n) per level; there are log₂(n) levels because we keep halving the array, so the total is **n·log(n)**. Master theorem with a=2, b=2, d=1 confirms it."*

> *"Naively the recursion tree has 2ⁿ nodes, but with memoization each subproblem is solved once — Fibonacci becomes **O(n)** time and **O(n)** space for the memo array."*

---



<div align="center"><img src="_DIAGRAMS/svg/complexity-growth.svg" alt="Growth of operations vs input size n" width="840"/><br/><em>Growth of operations vs input size n</em></div>

<a id="sec-complexity-mastery"></a>
### 02 · Complexity Mastery — proofs, amortized analysis, tighter bounds

> Level 2 of complexity. This is what separates "runs fast" from "can *prove* it's fast." FAANG loops love one question: *"But why is it O(n) if there's a loop inside a loop?"* Here's the math to answer it with confidence.

---

#### 1. Amortized Analysis — "the inner loop is bounded, trust me"

Several classic O(n)-looking problems have an inner `while` that still total O(n):

##### Array list append (dynamic array)
```
push(1) size 1→2  (cost 1)
push(2) size 2→4  (cost 1 + copy 2)
push(3) size 4    (cost 1)
push(4)           (cost 1)
push(5) size 4→8  (cost 1 + copy 4)
```
Each doubling copies the existing elements. Copied elements count: `1 + 2 + 4 + ... + n/2 = n-1` = **O(n) total for n pushes**, so **amortized O(1) per push**, even though one push costs O(n).

**Proof by charging argument:** charge each copy operation 2 coins (one when pushed, one "saved"). Every element is copied at most log₂(n) times but with the geometric discount the sum is exactly n−1. → O(1) amortized.

> Talk-track: *"The resize step is O(n), but resizing happens only log₂(n) times, and the total copied work sums to n−1 — so the amortized append is O(1)."*

##### The classic "two pointers, inner while" pattern
```java
int left = 0;
for (int right = 0; right < n; right++) {
    while (left < right && bad()) left++;   // left only ever moves FORWARD
    ...
}
```
`left` can increment at most **n** times total across the whole loop, because it never resets. So `O(n)` time, not O(n²). This is the hidden backbone of **sliding window**.

> Talk-track: *"The inner while looks scary but left only moves right, at most n times across the entire run, so the whole thing is amortized O(n) per pass."*

---

#### 2. Tighter bounds: Ω, Θ, and "average vs worst"

| Notation | Meaning | Example |
|----------|---------|---------|
| `O(f)` | at most (worst case, up to const) | quicksort worst O(n²) |
| `Ω(f)` | at least (best/lower bound) | any comparison sort has Ω(n log n) |
| `Θ(f)` | exactly (both) | merge sort Θ(n log n) every run |

- **Quicksort:** average Θ(n log n), worst O(n²) when pivot is always min/max. Interviewers love this gap.
  - *"Worst happens if the pivot is always the smallest — the partitions degenerate into O(n²)."*
- **Hash map:** average O(1), worst O(n) with pathological collisions (mitigated by balanced buckets).
- **Binary search tree:** average O(log n), worst O(n) if inserted sorted (→ that's why balanced trees exist).

**Why this matters in interviews:** you can sound precise — *"worst-case O(n²) but expected O(n log n) for quicksort because the pivot is random"* — instead of fuzzy.

---

#### 3. Complexity of the standard library (know these cold)

| Operation | Python | Java (non-primitive) | Notes |
|-----------|--------|----------------------|-------|
| `list.sort() / Arrays.sort()` | O(n log n) | Merge/TimSort O(n log n) | Nearly-sorted → faster in TimSort |
| `hash lookup` `dict[x]`/`map.get` | O(1) avg | O(1) avg | worst O(n) collisions |
| `set insert/delete` | O(1) avg | O(1) avg | worst O(n) |
| `s + t` / `sb.append` | O(len) | StringBuilder amortized O(1)/char | **String concat in a loop = O(n²)** |
| `s.substring(l,r)` | O(r-l) | copies | needs copying |
| `stack push/pop` | O(1) | O(1) | — |
| `heap push/pop` (`heapq`, `PriorityQueue`) | O(log n) | O(log n) | peeking is O(1) |
| `sort` on primitive arrays (Java) | — | DualPivotQuickSort O(n log n) | in-place |
| `Collections.reverse` | O(n) | O(n) | — |

**The one that gets people:** concatenating strings inside a loop is O(n²) because each concat copies the whole prefix. Use StringBuilder/join.

---

#### 4. Space-time trade-offs (a top-scoring conversational topic)

The classic interview follow-up: *"Can you trade space for speed?"* Practice these:

| Problem | Time | Space | The trade |
|---------|------|-------|-----------|
| Subarray sum = k | O(n) time, O(1) space brute O(n²) | hash map O(n) | Store prefix sums in a map → O(n) time at O(n) cost |
| Two Sum | brute O(n²) | map O(n) | store seen values |
| Find duplicates | HashSet O(n) | O(n) | vs sort O(n log n) O(1) |
| Longest substring w/o repeats | sliding window O(n) | char array O(26/128) | O(1) bounded |

> Talk-track: *"If we add a hash set we use O(n) extra memory, but that lets us drop from O(n²) to O(n) time. That's the standard space–time trade. I'll take the hash set unless you'd prefer in-place."*

---

#### 5. Recursion stack depth — the hidden space cost

Any recursion uses the call stack. Depth of recursion = space.

- `factorial(n)` recursive: depth n → **O(n)** space (plus the frame each). Iterative: O(1).
- Balanced BST operations: depth log n → O(log n) space.
- **Choosing iterative vs recursive can be *the* deciding follow-up.** If they ask "can you do it iteratively?", the hidden question is often "do you know the recursion costs O(h) stack?".

---

#### 6. How to make complexity discussions sound senior

1. **Always separate "time" and "extra space"** in your answer. *"Time O(n log n). Extra space O(n) for the merge buffers."*
2. **Name worst vs average** when they differ. *"Worst-case O(n²) if pivot is sorted input; average O(n log n)."*
3. **Re-derive the multiplier** — don't just state it. *"Sorting first costs n log n, then the two-pointer scan is n, so total n log n."*
4. **Offer the trade-off forward**: *"If memory is a concern I can sort in place with O(1) space, but that makes it O(n log n) instead of O(n)."*

---

#### 7. Self-test (rank these)

1. Sum of `1 + 2 + ... + n` → **Θ(n)** (n(n+1)/2 has n² term? NO — it's n(n+1)/2 ≈ n²/2 → Θ(n²)! Careful: the *loop* is O(n); the *sum of that series* is O(n²). Classic trap.)
2. `for(i=0;i<n;i+=5)`  → **O(n)** (5 is constant)
3. `while(x>0){x/=2}` → **O(log n)**
4. Binary value raised to a power with fast exponentiation → **O(log n)**
5. Two-pass over array of size n → **O(n)**
6. `for i in n: for j in n: if cond: break` → still **O(n²)** worst

---



<a id="sec-recursion"></a>
### 03 · Recursion — the gateway to trees, backtracking, and DP

> Almost every "hard" FAANG problem is recursion wearing a disguise. If you can draw a recursion tree and trust the stack, trees/backtracking/DP become *mechanical*.

---

#### 1. INTUITION — what is recursion really?

Recursion = **a function that calls itself** to solve a *smaller version of the same problem*. The key mental shift:

> You **don't** think about *how* the smaller call is computed. You **assume** it returns the correct answer, then define the current step in terms of it. That leap of trust is the whole trick.

Two mandatory parts:
1. **Base case** — the smallest input where you return directly (no recursion). *Without it: infinite loop / stack overflow.*
2. **Recursive case** — make the problem smaller + trust the answer.

---

#### 2. THE THREE-STEP RECURSION TEMPLATE (usable on everything)

```
Step 1: What's the SMALLEST input? → answer it directly (base case)
Step 2: Assume f(n-1) / f(left+1) / f(child) is already correct.
Step 3: Build f(current) from the smaller answer(s).
```

**Example — factorial:**
```python
def fact(n):
    if n <= 1: return 1        # base case
    return n * fact(n-1)       # trust fact(n-1), multiply by n
```
`fact(4) = 4 * fact(3) = 4 * 3 * 2 * 1 * 1`

**Example — reverse a string:**
```python
def rev(s, l, r):
    if l >= r: return
    s[l], s[r] = s[r], s[l]    # swap ends
    rev(s, l+1, r-1)           # trust the inner call reverses the middle
```

**Example — the run-up (linear, tail-ish):**
```python
def fib(n):
    if n <= 1: return n             # base
    return fib(n-1) + fib(n-2)      # 2 smaller calls
```

---

#### 3. HOW to draw the recursion tree (the interview superpower)

For `fib(4)`:

```
             fib(4)
            /      \
      fib(3)        fib(2)
      /    \        /    \
  fib(2)  fib(1)  fib(1) fib(0)
  /    \
fib(1) fib(0)
```
- Each *node* = one call (one stack frame).
- Two calls per node → full **binary tree** of height 4 → **~15 nodes**, or ~`2⁴`.
- General formula: with `b` branches and depth `h`, nodes ≈ `b^h`. `fib` depth ~`n` → `~2ⁿ` → **O(2ⁿ)** time. (That's *why* it's exponential, shown, not asserted.)

> For **distance/step** recursion (`fact`, `rev`) — one branch, depth n → O(n) calls, recursion stack height n → **O(n) space**.

---

#### 4. The call-stack dry run (this is what "trust the stack" means)

Dry-run `fact(3)`:

| Call | pending work | stack (top→bottom) | returns |
|------|--------------|--------------------|---------|
| fact(3) | `3 * ?` | fact(3) | — |
| fact(2) | `2 * ?` | fact(2) → fact(3) | — |
| fact(1) | base! 1 | fact(1) → fact(2) → fact(3) | **1** |
| back in fact(2) | 2 * 1 | fact(2) → fact(3) | **2** |
| back in fact(3) | 3 * 2 | fact(3) | **6** |

Read columns left-to-right: each frame waits for its child, then "post-processes" (the `* n`). That post-processing on the way back OUT is what makes **post-order tree traversal** and **divide-and-conquer** work.

---

#### 5. Recursion patterns you'll meet constantly

| Pattern | Shape | Example |
|---------|-------|---------|
| **Linear (1 branch)** | depth n, O(n) calls | factorial, string reversal, `pow` |
| **Divide & conquer (2 branches, halves input)** | depth log n, n·log n total | merge sort, binary search tree ops |
| **Exponential (2 branches, decrement input)** | 2ⁿ nodes | naive fibonacci |
| **Backtracking (tree with undo)** | choices per node | permutations, subsets, N-Queens |
| **Tree/graph recursion** | one call per node | max depth, DFS, pre/in/post |

---

#### 6. WHEN to reach for recursion (decision signals)

**Use recursion when:**
- The problem is defined on a **recursive structure** — tree, linked list, graph. ("smaller version inside")
- You must **generate/explore all possibilities** (recursion tree = decision tree). → backtracking.
- The problem **self-divides** (merge-sort style, quicksort, binary search).
- The recurrence is natural: `f(n) = combine(f(smaller))`.

**Prefer iteration when:**
- Depth could be huge (`n = 10⁵+`) → call stack overflow (depends on language limit; Python ~1000 default). Consider explicit stack, or tail-recursion → loop.
- The iterative version is clearly simpler (e.g. simple linear scans).

**When interviewer asks "iterative or recursive?":** pick recursion for trees/DFS clarity, but *always* be able to name the stack-depth cost: *"recursive DFS uses O(h) stack space; iterative with an explicit stack also uses O(h)."*

---

#### 7. The BIG mistakes (rot here)

| Mistake | Fix |
|---------|-----|
| Missing/weak base case | Always write `if (small justification) return X` first |
| Infinite recursion | Every recursive call must *strictly reduce* input size (stride toward base) |
| Not using the returned value | `fact(n): fact(n-1)` without the `* n` throws away the answer |
| Assuming fibonacci is O(n) without memo | Recursion tree shows 2ⁿ — that's the motivation for DP (Week 9) |
| Forgetting stack space | State "plus O(h) call stack" whenever working a tree |

---

#### 8. Interview talk-track (recursion questions)

> *"This is naturally recursive because a tree is `[root + left-subtree + right-subtree]` — each subtree is the same problem, just smaller. My base case is a null node returning 0. For the general case I trust `maxDepth(left)` and `maxDepth(right)`, and the answer is 1 + the max of the two. For complexity: each node is visited once, so O(n) time and O(h) call-stack space, where h is the tree height."*

---

#### 9. Practice ladder (all from the question bank)

1. `factorial`, `pow(a,b)` (both approaches), `sum of array`
2. Reverse a string / linked list, recursively
3. Tree: `maxDepth`, `invertTree`
4. Divide-conquer: `merge sort`, `quick sort`
5. `Generate Parentheses` (recursion + pruning)
6. Fibonacci with memo → DP preview

---


<div align="center"><img src="_DIAGRAMS/svg/recursion-tree.svg" alt="Fibonacci recursion tree and the memoization win" width="840"/><br/><em>Fibonacci recursion tree and the memoization win</em></div>


## Phase 2 · How to Think

<a id="phase-2--how-to-think"></a>
<a id="sec-problem-solving-framework"></a>
### 01 · Problem-Solving Framework (S.H.A.R.P.) — never go blank again

> This is THE most important skill in the repo. Not "how to code" — **how to start thinking** when you see a problem. Interviewers judge the journey as much as the answer. Run S.H.A.R.P. out loud and you will look like a stronger candidate than the person who silently mumbles "let me try something."

---

#### The framework — six moves in fixed order

```
S  State the problem back + clarify constraints
H  Hash out examples (normal, edge, empty)
A  Articulate a brute force first (with its complexity)
R  Reason where the waste is (the bottleneck)
P  Produce the optimized approach (an "aha" that removes the waste)
T  Test with a dry run → derive final complexity → code cleanly
```

Run them **in order, out loud**, every single problem. Speed isn't the goal in the first 10 minutes — the framework is the speed.

---

#### 1. S — STATE + CLARIFY (first 2 minutes)

You earn your first marks by *proving you understood the problem*. Say:

> "Let me restate: I need to find the longest contiguous subarray whose sum ≤ K, and return its length. Is that right?"

**Clarification checklist (ask these before writing anything):**
- Input sizes? `n` up to how many? (`10³` vs `10⁶` changes the allowed complexity — say *"10 above 10⁵ rules out O(n²)"*.)
- Sorted? Duplicates? Negative numbers? Zero? Unicode/ASCII?
- Return value: index vs value vs count? Any format requirement?
- Edge cases: empty input, single element, all-equal?

**What NOT to ask:** things trivially answered by examples, yes/no wars, or anything the interviewer already stated. Asking 3 quality clarifying questions is ideal.

---

#### 2. H — HASH OUT EXAMPLES (draw them)

Write 3+ examples on the whiteboard before coding:

```
Example 1 (happy path): [2,1,5,2,3,2], K=7  →  window [2,1,5]=8 no, [1,5,2]=8... let me find max valid.
Example 2 (edge):       [] → 0
Example 3 (edge):       [7,7,7], K=7 → 1
Example 4 (trap):       [1,2,3], K=1 → 1     (window of one element)
```

**The trap example** is the one that exposes off-by-one bugs. Mention to the interviewer: *"I want to test the case where a single element is the whole answer, and the empty case."*

---

#### 3. A — ARTICULATE THE BRUTE FORCE (this is expected, not shameful)

> "The naive solution is to check every subarray: there are n(n+1)/2 of them; for each I sum its elements, giving O(n²) — or O(n³) if I recompute each sum. So **O(n²) time, O(1) space**."

**Why mention brute first:** it sets a baseline, proves you can measure work, and makes the optimization *visible* (interviewers grade the delta). *Never* jump straight to optimal without naming brute force — an impulse that reads as "memorized solution."

---

#### 4. R — REASON ABOUT THE BOTTLENECK

> "The waste is re-summing subarrays from scratch. After moving from window [2,1,5] to [1,5,2], I re-add three elements that I already summed before."

Name the pain in one crisp line — this is the "R" that separates framework-followers from problem-solvers.

---

#### 5. P — PRODUCE THE OPTIMAL APPROACH

Tie the fix to a known pattern:

> "Instead of re-summing, I'll keep a sliding window: extend right, and while the sum exceeds K, shrink from left. Each element is added once and removed at most once, so it's **O(n)** time, **O(1)** space, replacing the O(n²) brute."

**Pattern cues** (full table in `02-pattern-recognition.md`):
- Contiguous subarray + constraint → window / prefix-sum.
- Pair sums / sorted → two pointers / hash.
- "Minimum X such that…" → binary search on answer.
- Generate all → backtracking.
- Count/optimize with overlap → DP.

**Offer alternatives honestly:** *"A prefix-sum array with binary search also works — O(n log n). But the window is O(n), so I prefer it."* — shows breadth.

---

#### 6. T — TEST + DRY RUN + COMPLEXITY

1. **Dry run** with the trace table (see `_INTERVIEW/02-dry-run-technique.md`): a column per variable, one row per state change, from the happy path through the trap.
2. **State complexity with derivation**: *"O(n) time — right visits n, left visits at most n. O(1) space — two pointers."*
3. **Test edge cases** explicitly: empty, single, all-equal, max-value.

**Final talk-track for the whole problem (a full 45-second answer):**
> "Restating: max length subarray with sum ≤ K. Naive is O(n²). But since it's contiguous, a sliding window keeps a running sum — extend right, shrink left while invalid. Amortized: each index enters and leaves once, O(n) time O(1) space. Dry run: … so the answer is 5. Edge case single element gives 1 — correct."

---

#### 7. The 5 minutes that decide your score

Interviewers internally grade like this (see `04-interviewer-psychology.md`):
- **Communication:** did they frame the approach out loud, or code silently?
- **Approach quality:** did they reason from brute → optimal with complexity at each step?
- **Correctness:** does the dry run cover edge cases?
- **Code quality / testing:** clean names, no magic values, handled the trap case.

**The trap you must avoid:** falling silent. Silence looks like a blank. Fill it with the framework — *"Let me think about what the brute force cost is while I gather examples."* Even a slow-but-talking candidate beats a silent-fast one on communication points.

---

#### 8. Full worked S.H.A.R.P. — "Two Sum"

1. **S:** "Return indices of two numbers that sum to target. Can the same element be used twice? (No.) Sorted? Up to 10⁴ numbers." 
2. **H:** Examples: `[2,7,11,15],9 → [0,1]`; empty `[]`; `[3,3],6 → [0,1]` (distinct indices).
3. **A:** "Brute: for each i, scan j>i — n(n-1)/2 pairs → O(n²) time, O(1) space."
4. **R:** "For each element, finding its complement is the repeated O(n) scan."
5. **P:** "Store visited values in a hash map (value→index). For each x, check `target - x` in the map in O(1): one pass → O(n) time, O(n) space."
6. **T:** Dry run `[2,7,11,15]` — at x=7, complement 2 found. Complexity: O(n) + O(n). Edge: empty → loop exits.

---

#### Practice protocol

For every problem you solve from the bank, *type out* the six S.H.A.R.P. steps (30 seconds) before coding. Do it even when solo — it becomes automatic, and automatic is what you want in the interview chair.

---



<a id="sec-pattern-recognition"></a>
### 02 · Pattern Recognition Map — "which tool do I reach for?"

> This is the **decision tree** version of the whole repo. Study both the tree and the signal-word tables. In an interview, you should be able to point at which branch your problem falls under within 30 seconds.

---

#### THE MASTER DECISION TREE

```
I read the problem. Ask, in order:

1) Is it about CONTINUOUS CONTIGUOUS range?      -> Sliding window / Prefix sums
   ( "subarray", "substring", "window", "segment", "contiguous", "at most K" )
2) Is it about PAIRS/TRIPLETS SUMMING or ORDER?  -> Hash map or Two pointers
   ( "two sum", "3 sum", "closest", "duplicate", "pair", "sorted" )
3) Is there a "minimum X such that f(X)"?        -> Binary search on answer
   ( "capacity", "days", "speed", "split into", "smallest one with" )
4) Is it "find FIRST/LAST position" on sorted?   -> Binary search (bounds)
5) Is it "generate ALL ..."?                     -> Backtracking
   ( "all subsets", "permutations", "arrangements", "N-Queens", "possible" )
6) Is it a LINKED structure (list, tree, graph)? -> dedicated algorithm
7) Is it "k-th / top-k / smallest-largest"?      -> Heap (or quickselect)
8) Is it "overlapping subproblems + optimize"?   -> DP
   ( "min/max cost/ways", "choose/not choose", "subsequence" )
9) Does it need REFLEX on small count?           -> Bit manipulation / math
```

```mermaid
flowchart TD
    A[Read the problem] --> Q1{Range is CONTIGUOUS?}
    Q1 -- yes --> W[Sliding Window / Prefix Sum]
    Q1 -- no --> Q2{Pair or triplet sums + order?}
    Q2 -- yes --> T[Two Pointers or Hash Map]
    Q2 -- no --> Q3{Minimum X such that f(X)?}
    Q3 -- yes --> B[Binary Search on Answer]
    Q3 -- no --> Q4{Generate ALL possibilities?}
    Q4 -- yes --> BT[Backtracking]
    Q4 -- no --> Q5{Linked structure?}
    Q5 -- yes --> L[LinkedList / Tree / Graph algorithm]
    Q5 -- no --> Q6{Top-K or k-th smallest?}
    Q6 -- yes --> H[Heap]
    Q6 -- no --> Q7{Subproblems overlap + optimize}
    Q7 -- yes --> DP[Dynamic Programming]
    Q7 -- no --> M[Bit tricks / Math / Misc]
```

---

#### Signal-word tables (quick-reference)

##### Hash map
| You see | Reach for |
|---------|-----------|
| "complement", "seen before", "frequency", "anagram", "duplicate", "distinct", "group by" | dict / set / counter |

##### Two pointers
| You see | Reach for |
|---------|-----------|
| "sorted", "pairs", "triplets", "nearest", "container", "in-place", "remove duplicates", "palindrome" | opposite or same-direction pointers |

##### Sliding window
| You see | Reach for |
|---------|-----------|
| "subarray", "substring", "contiguous", "window", "longest with at most K", "minimum window", "anagram in string" | fixed or variable window |

##### Binary search
| You see | Reach for |
|---------|-----------|
| "sorted", "first/last occurrence", "rotated", "peak", "minimum X so that", "capacity/within days", "k-th" | classic / bounds / answer search |

##### Backtracking
| You see | Reach for |
|---------|-----------|
| "generate all", "all combinations/permutations", "board", "N-Queens", "word search", "subsets" | decision-tree recursion + undo |

##### DP
| You see | Reach for |
|---------|-----------|
| "min/max cost, ways, profit", "choose/not choose", "subsequence", "knapsack", "grid paths", "longest common" | 4-step DP machine |

##### Heap
| You see | Reach for |
|---------|-----------|
| "top K", "k-th largest/smallest", "median of stream", "merge K sorted", "frequent", "closest" | min/max heap of size k |

##### Graph
| You see | Reach for |
|---------|-----------|
| "connected", "prerequisites/order", "shortest path", "islands", "reachable", "dependency", "courses", "transformation (word ladder)" | BFS / DFS / topo / Dijkstra / union-find |

---

#### The trio of "upgrades" interviews love (memorize each)

1. **O(n²) → O(n):** sliding window or two pointers (the "amortized: each element touched ≤ twice" argument).
2. **O(n) time + O(n) space → O(n) + O(1):** overwrite in place / two vars / pointer juggling.
3. **Exponential → polynomial:** DP via "overlapping subproblems canceled by memoization."

---

#### Anti-patterns (when NOT to use the tool)

| Tempting tool | Why it's wrong | Correct tool |
|---------------|----------------|--------------|
| Binary search on random/shuffled | no monotonic property | hash / isO(n) scan |
| Greedy for coin change [1,3,4] | greedy fails (6 → 3+3 beats 4+1+1) | DP |
| Two pointers on unsorted pairs | no direction | hash map |
| Backtracking for "shortest" only | exponential; better BFS/DP | BFS / DP |
| DP when no overlap | plain recursion is enough | — |
| Sorting when indices matter | O(n log n) loses original order | hash map keeps indices |

---

#### How to practice the map

1. For each problem in the bank: **read only the first sentence**, bet on the pattern, then verify.
2. Log every bet — after solving, review: did I predict the pattern? If not, what word should have tipped me? Add it to the table.
3. Drill the reverse direction too: *given a pattern name, list its 5 canonical problems* (recall without internet).

---

**Excalidraw:** [`../_DIAGRAMS/pattern-decision.excalidraw`](_DIAGRAMS/svg/pattern-decision.svg) · **Next:** [How to Answer — talk-track, structure, STAR, and the closing pitch](#sec-how-to-answer)
<div align="center"><img src="_DIAGRAMS/svg/pattern-decision.svg" alt="Pattern decision tree — which tool do I reach for?" width="840"/><br/><em>Pattern decision tree — which tool do I reach for?</em></div>


## Phase 3 · Data Structures

<a id="phase-3--data-structures"></a>
<a id="sec-arrays"></a>
### 01 · Arrays — the canvas for ~60% of problems

> Arrays are the #1 data structure in interviews. Two reasons: nearly every problem is given as an array, and arrays teach the *manipulation instincts* (in-place, prefix sums, two pointers, sorting-based) that power everything else.

---

#### 1. INTUITION — why are arrays everywhere?

- **Contiguous memory**: index `i` is at `base + i*sizeof(T)` → **O(1) random access**. `arr[5000]` is one arithmetic jump.
- **Cache-friendliness**: reading `arr[i], arr[i+1]...` hits the same cache lines, so real-world speed is far better than O(n)-lookups of linked structures.
- **The catch:** *insert/delete in the middle* is O(n) — shifting. Interviews exploit this constantly ("in-place", "O(1) space" — i.e. no `new array`).

**Operations:**

| Op | Time | Why |
|----|------|-----|
| Read/write index | O(1) | base+offset |
| Append (amortized) | O(1) | dynamic resizing doubles (see complexity mastery) |
| Insert middle | O(n) | shift right all after |
| Delete middle | O(n) | shift left all after |
| Search unsorted | O(n) | scan |
| Search sorted | O(log n) | binary search |

---

#### 2. DEFINITION — the mental model

```
Position:      0    1    2    3    4    5    6
Value:         3   -1   10   22    7    0    9
Index vs value: never confuse "the index i" with "the element arr[i]".
Subarray       = contiguous block [i..j]
Subsequence    = non-contiguous (keep order)
Prefix sum[i]  = arr[0]+...+arr[i]
```

**Prefix sums** are the first superpower: any `sum(i..j) = prefix[j] − prefix[i−1]` in O(1).

---

#### 3. TIME COMPLEXITY DERIVATIONS (the ones they actually ask)

##### 3.1 "Trapping / max water / sliding" patterns
Scan left-to-right with an accumulating variable — **single pass → O(n)**, O(1) space if in-place.

##### 3.2 Sort-then-scan
```java
Arrays.sort(arr);            // O(n log n)
for (int i...) { ... }       // O(n)
// total = max(O(n log n), O(n)) = O(n log n)
```
Justification talk: *"sorting dominates; the linear scan after is cheaper, so n log n."*

##### 3.3 Brute-force all pairs
```java
for (i) for (j=i+1)  →  n(n-1)/2 pairs  →  O(n²)   (arithmetic series)
```

##### 3.4 Every subarray
```java
for (i) for (j=i;i..n)  →  n(n+1)/2  →  O(n²)
```
Then "reduce to O(n)" is *the* interview moment — via sliding window, prefix sums, or two pointers.

**Why "O(n)" is nearly always achievable with a hint:** because each element gets *touched twice at most* in the optimal patterns (window add/remove, left/right pointers). Quantify it in interviews: *"right touches each element once; left also touches each at most once → 2n → O(n)."* That's the amortized argument from the complexity-mastery module.

---

#### 4. WHEN to use what (decision table for array problems)

| Signal in question | Tool | Read in repo |
|--------------------|------|-------------|
| "contiguous subarray + property" | Sliding window / prefix sum | `_ALGORITHMS/02-sliding-window` |
| "pair/triplet sums to target" | Sort + two pointers / hash set | `_ALGORITHMS/01-two-pointers` |
| "sorted array" | Binary search / two pointers | `_ALGORITHMS/03-binary-search` |
| "find most/least frequent" | Hash map + counting | `_DATA-STRUCTURES/03-hash-maps` |
| "in-place, O(1) space" | Two pointers, overwrite | `_ALGORITHMS/01-two-pointers` |
| "rotated / shifted / peak / search" | Modified binary search | `_ALGORITHMS/03-binary-search` |
| "subarray sum / cumulative" | Prefix sums | below |
| "smallest/largest k" | Heap / quickselect | `_DATA-STRUCTURES/06-heaps` |
| "duplicates" | Set / dict / sort | `_DATA-STRUCTURES/03-hash-maps` |

---

#### 5. 0 → OPTIMAL: show the evolution for "Maximum Subarray (Kadane)"

**Problem:** Max sum of a contiguous subarray.

**v0 Brute:** try every subarray. `Σ all subarray sums` → **O(n²)** (or O(n³) if recomputing). *Debug point to state: "n(n+1)/2 subarrays → n²."*

**v1 Inefficient but observable:** we don't need to rescan; keep a running window.

**v2 Optimal (Kadane):**
```python
def maxSubArray(nums):
    best = nums[0]
    cur = 0
    for x in nums:
        cur = max(x, cur + x)   # either restart at x, or extend
        best = max(best, cur)
    return best
```
- **Why the `max(x, cur+x)` is correct:** a subarray either (a) starts fresh here, or (b) keeps going. If `cur` went negative, restarting at `x` dominates.
- **Dry run** `[-2, 1, -3, 4, -1, 2, 1, -5, 4]`:

| x | cur = max(x, cur+x) | best |
|---|------|------|
| -2 | max(-2, -2) = -2 | -2 |
| 1 | max(1, -1) = **1** | 1 |
| -3 | max(-3, -2) = -2 | 1 |
| 4 | max(4, 2) = **4** | 4 |
| -1 | max(-1, 3) = **3** | 4 |
| 2 | max(2, 5) = **5** | 5 |
| 1 | max(1, 6) = **6** | 6 |
| -5 | max(-5, 1) = 1 | 6 |
| 4 | max(4, 5) = **5** | 6 |

Answer **6** — the subarray `[4,-1,2,1]`.
- **Time:** one pass **O(n)**. **Space:** O(1).

> Talk-track: *"I can do O(n²) by enumerating all subarrays. But notice the optimal at index i only depends on the best ending at i−1. If running sum is negative, extending hurts, so restart. That's an O(n) single pass with O(1) space."*

---

#### 6. Classic array problems with "aha" (from the bank)

1. **Two Sum** — hash map to remember seen. (Brute O(n²) → hash O(n))
2. **Best Time to Buy & Sell Stock** — track min-so-far; max profit as you iterate.
3. **Product of Array Except Self** — two passes: running prefix product then suffix. O(n) time, O(1) *extra* space (reuse answer array).
4. **Contains Duplicate** — set/sort.
5. **Move Zeroes** — two-pointer overwrite, keep order.
6. **Merge Intervals** — sort then merge adjacency.
7. **Rotate Array** — reverse whole, reverse parts (O(n), O(1)).

---

#### 7. Interview talk-track (general array problem)

> "Naively I'd look at every subarray — there are n(n+1)/2 of them, so O(n²). But because we only care about a *running* property, I can keep a window/prefix and move in one pass. Each element is touched at most twice, so O(n) time, O(1) space. Let me dry-run: start cur=0, at index 2 ..."

---

**Practice:** [Company Question Bank — 100+ tagged, with approaches & dry-run hints](#sec-company-question-bank) · **Next:** [Strings — char-level mechanics that win rounds](#sec-strings)

<a id="sec-strings"></a>
### 02 · Strings — char-level mechanics that win rounds

> Strings are arrays in disguise, with three twists: characters, dictionary-based pattern matching, and the **immutability cost** (concat = copy!). Every FAANG cycle has at least one string problem — often with hidden amortization traps.

---

#### 1. INTUITION — the three real differences from arrays

1. **Each element is a char** (so 26 lowercase / 256 ASCII / Unicode — decide with the interviewer).
2. **Strings are immutable in Java/Python** — modifying = building a new string. `s + ch` in a loop is **O(n²)**. *This is the #1 string bug.* Use StringBuilder/`list(str)`.
3. **Substring = copy** — `s.subString(i, j)` copies `j-i` chars → O(length). So repeated substring extraction can silently inflate complexity.

**The three string superpowers used in interviews:**
- Char frequency counting with an **array of size 26** (is it an anagram?)
- Sliding window over characters (longest substring with property)
- String building / toggling / run-length compression

---

#### 2. THE CHAR-COUNTING ARRAY (most-used trick)

```python
def isAnagram(s, t):
    if len(s) != len(t): return False
    cnt = [0]*26
    for c in s: cnt[ord(c) - ord('a')] += 1
    for c in t:
        cnt[ord(c) - ord('a')] -= 1
        if cnt[ord(c) - ord('a')] < 0: return False
    return True
```
- O(n) time, **O(1)** space (the array is fixed at 26 → constant). *Say it: "O(1) space because 26 is a constant no matter how long s is."*

**Signal words:** "anagram", "same characters", "frequency", "permutation of", "can be same letter counts".

---

#### 3. String algorithm families (with complexity derivations)

| Family | Question signal | Go-to | Complexity |
|--------|-----------------|-------|-----------|
| **Palindromes** | "palindrome", "palindromic substring" | Two pointers expand outward / DP | O(n) / O(n²) |
| **Anagrams/permutations** | "anagram", "permutation in" | freq array + sliding window | O(n), O(1) |
| **Longest substring w/o repeats** | "without repeating chars" | sliding window + last-seen map | O(n) |
| **Subsequence (order, gaps ok)** | "subsequence", LCS | DP | O(n·m) |
| **Substring (contiguous)** | "substring in" | window / string algorithms | varies |
| **Pattern/prefix matching** | "startsWith", "word break" | Trie | O(len) |
| **Compression/encoding** | "compress", "encode", "run-length" | single pass | O(n) |
| **Edit distance** | "min edits", "one edit away" | DP | O(n·m) |

---

#### 4. 0 → OPTIMAL: "Longest Substring Without Repeating Characters"

**Problem:** longest substring with all unique chars.

**v0 Brute:** try all substrings, check uniqueness with a set. `n² substrings × O(n) check` → **O(n³)**. *Derivation: triple work — positions i, j, and scanning — so n³.*

**v1 Better (still O(n²)):** for each start i, extend j while no repeat, tracking max. Still quadratic.

**v2 Optimal — sliding window + last-seen:**
```python
def lengthOfLongestSubstring(s):
    seen = {}              # char -> its last index
    left = 0
    ans = 0
    for right, ch in enumerate(s):
        if ch in seen and seen[ch] >= left:
            left = seen[ch] + 1        # jump window past the repeat
        seen[ch] = right
        ans = max(ans, right - left + 1)
    return ans
```
**Why correct:** window `s[left..right]` always unique; when `ch` repeats inside the window, shift `left` just past its old occurrence so uniqueness is restored.

**Dry run** `"abcabcbb"`:

| right | ch | seen before + within window? | left | window | ans |
|-------|----|------------------------------|------|--------|-----|
| 0 | a | no | 0 | a | 1 |
| 1 | b | no | 0 | ab | 2 |
| 2 | c | no | 0 | abc | 3 |
| 3 | a | yes @0 ≥ left(0) → left=1 | 1 | bca | 3 |
| 4 | b | yes @1 ≥ left(1) → left=2 | 2 | cab | 3 |
| 5 | c | yes @2 ≥ left(2) → left=3 | 3 | abc | 3 |
| 6 | b | yes @4 ≥ left(3) → left=5 | 5 | b | 3 |
| 7 | b | yes @6 ≥ left(5) → left=7 | 7 | b | 3 |

Answer **3** ("abc"). **Time O(n)**, space O(min(n, alphabet)).

---

#### 5. The immutable-string trap (you WILL be asked)

> "Why is building a string with `+` in a loop slow?"
> *"In Java/Python strings are immutable; every `+` allocates a new string copying the whole previous content. Doing that n times is 1+2+⋯+n = O(n²) total. StringBuilder amortizes by using a mutable buffer — O(n)."*

**Classic follow-up:** "Implement it in place (on a char array)" — that's why interviewers give you `char[]` or ask "can you avoid the copy?"

---

#### 6. String problems from the bank (signal → approach table)

| Problem | Signal | Approach |
|---------|--------|----------|
| Valid Palindrome | "alphanumeric, ignore case" | two pointers, skip non-alnum |
| Reverse String | "in-place" | swap with two pointers |
| Longest Palindromic Substring | "palindromic substring" | expand center (O(n²), O(1)) |
| Group Anagrams | "anagram groups" | sort each word → key |
| Longest Common Prefix | "common prefix" | vertical scan / binary search |
| Valid Parentheses | "brackets" | stack (see stack module) |
| Decode String | "n[string]" | stack (build nested) |
| Implement strStr / indexOf | "find needle" | KMP O(n+m) (rarely required; sliding ok) |

---

#### 7. Interview talk-track (string question)

> "I'll treat it as an array of characters and use a sliding window. The window invariant is 'all chars unique.' When right meets a repeated char, I shrink from the left. Time is O(n) — right advances n and left advances at most n. Space O(k) where k is the number of distinct characters, effectively constant for lowercase. Dry run: 'abcabcbb' — at index 3 we get 'a' again, so I jump left from 0 to 1 ..."

---

**Practice:** question bank strings section · **Next:** [Hash Maps & Sets — the #1 interview weapon](#sec-hash-maps)

<a id="sec-hash-maps"></a>
### 03 · Hash Maps & Sets — the #1 interview weapon

> If you learn one thing from this repo before everything else: **hash maps are why "O(n log n)" problems become "O(n)"**. Google/Meta/Microsoft all lean on "use a dictionary to avoid re-scanning."

---

#### 1. INTUITION — what problem does a hash map solve?

**The re-scan problem.** Arrays only know *value at an index*. When you need *"is X present?"* or *"what value did I see for key K?"*, scanning is O(n). A hash map answers both in **O(1) average** by *indexing on the key*.

> Mental model: *hash map = array whose "index" is computed from the value itself via a hash function.*

```
key ──hash()──▶ index in bucket array ──▶ slot holds (key, value)
"apple" ──▶ 12 ──▶ ["apple": 3]
"banana" ─▶ 5  ──▶ ["banana": 7]
```

**Collisions** (two keys → same index) are handled by chaining (linked list per bucket) or open addressing. That's why it's O(1) *average*, O(n) *worst*.

---

#### 2. Complexities — and the derivation behind each

| Operation | Average | Worst | Why |
|-----------|---------|-------|-----|
| Insert | O(1) | O(n) | hash + store; worst = massive collision |
| Lookup | O(1) | O(n) | same |
| Delete | O(1) | O(n) | same |
| Iterate all | O(n) | O(n) | must visit buckets |

**Derivation talk:** *"The hash function runs in O(k) where k is key length — usually treated as constant. The average bucket has ~1 element (load factor), so the lookup is O(1). Worst case, adversarial keys all collide, degrading to O(n) — that's why production maps re-balance or use binary buckets."*

**Memory:** O(n) for the hash table (n entries × overhead), plus key/value sizes.

---

#### 3. THE BIG THREE interview dict patterns

##### Pattern A — "store what you've seen" (Two Sum, duplicates)
```python
def twoSum(nums, target):
    seen = {}
    for i, x in enumerate(nums):
        if target - x in seen:
            return [seen[target - x], i]
        seen[x] = i
```
- O(n) time (one pass), O(n) space.
- **Dry run** `nums=[2,7,11,15], target=9`:
  | i | x | complement 9-x | in seen? | store |
  |---|----|---------------|----------|-------|
  | 0 | 2 | 7 | no | {2:0} |
  | 1 | 7 | 2 | yes {2:0} | return [0,1] |

##### Pattern B — "counting frequencies" (Top-K, anagrams, majority)
```python
cnt = {}
for x in arr: cnt[x] = cnt.get(x, 0) + 1
### then: sort by count, or heap for top-k, or check count > n/2
```

##### Pattern C — "group by a key" (Group Anagrams, group by remainder, indices)
```python
groups = {}
for s in strs:
    key = ''.join(sorted(s))   # anagrams share sorted form
    groups.setdefault(key, []).append(s)
```

---

#### 4. WHEN to reach for hash vs alternatives

| Need | Choice | Why |
|------|--------|-----|
| "Seen before / complement / duplicate" | `set`/`dict` | O(1) membership |
| "Count of each element" | `dict` | O(1) increment |
| "Fastest raw iteration + O(1) space" | sort + pointers | n log n but no extra memory |
| "Top K" | dict count → heap | counting needs the map anyway |
| "Anagram grouping" | dict keyed by sorted/ count signature | canonical form |
| Very few possible values | **array** index (e.g. 26 lowercase, 0..255) | O(1), smaller constant |

> **Smart trade-off to verbalize:** *"For two sum I could sort and use two pointers, which uses O(1) space but O(n log n) time. With a hash map we get O(n) time at the cost of O(n) memory. For interview purposes, hash map."* This is the space-time trade-off discussion they love.

---

#### 5. 0 → OPTIMAL: "Longest Consecutive Sequence"

**Problem:** length of the longest run of consecutive numbers (order in array irrelevant).

- **v0 Brute:** for each element, extend both directions counting. Worst O(n²). *Derivation: for each of n starts, look up to n.next steps.*

- **v1 Sort:** sort → scan for consecutive runs. **O(n log n)** time, O(1)/O(n) space.

- **v2 Optimal — set + only start of runs:**
```python
def longestConsecutive(nums):
    s = set(nums); best = 0
    for x in s:
        if x - 1 not in s:                 # x starts a run
            length = 0
            while x + length in s:
                length += 1
            best = max(best, length)
    return best
```
**Why O(n) despite the inner while:** we only start the while from the *beginning of a run* (`x-1 not in set`). Each element is visited once as a start; the total work across all runs is exactly n. *Amortized argument again — the inner scans total O(n).*

**Dry run** `[100,4,200,1,3,2]`:
| x | x-1 in set? | while walk | length | best |
|---|-------------|------------|--------|------|
| 100 | no (99∉) | 100 →100 | 1 | 1 |
| 4 | yes(3∈) skip | — | — | 1 |
| 200 | no (199∉) | 200 | 1 | 1 |
| 1 | no (0∉) | 1→2→3→4 | **4** | **4** |
| 3 | yes(2∈) skip | — | — | 4 |
| 2 | yes(1∈) skip | — | — | 4 |
Answer **4**.

**Complexity talk:** *"Inserting all into a set is O(n). Then for each element that starts a run I extend; the total extensions can't exceed n because runs are disjoint. So O(n) time, O(n) space."*

---

#### 6. Common hash pitfalls (interview-real)

| Mistake | Reality |
|---------|---------|
| "O(1) forever" | It's average; collisions → O(n). Say "expected O(1)". |
| Mutating a dict while iterating | iterator errors — iterate over `list(d.items())` |
| Using hash to hold duplicate values | keys must be unique; store lists/indices |
| `String` as key = hashing the whole string | mention: hashing is amortized by caching (Java caches hash). |
| Forgetting negative/zero in count maps | initialize with `.get(x,0)` pattern |

---

#### 7. Interview talk-track

> "I need to check complements without rescanning, so I'll store each visited value in a hash map keyed by value with its index. Lookup and insert are expected O(1), so this is a single O(n) pass using O(n) space. The trade-off vs sorting is time vs memory — for this size I'll take the hash map. Dry run: ..."

---

**Practice:** question bank hash section · **Next:** [Linked Lists — pointer chess, slow-fast, references](#sec-linked-lists)

<a id="sec-linked-lists"></a>
### 04 · Linked Lists — pointer chess, slow-fast, references

> Linked lists test three things: **pointer hygiene** (never lose the next pointer), **slow-fast traversal**, and **recursive thinking** (a list is `head + rest`). Amazon/Microsoft love them because they are fiddly and easy to fumble.

---

#### 1. INTUITION — why do they exist?

A linked list trades away O(1) random access to gain **O(1) insert/delete at a known position**.

```
Array:      [0][1][2][3]   arr[2] = O(1)  ·  insert@0 = O(n)  (shift)
Linked:     head->[1]->[2]->[3]->null      walk to node = O(n)  ·  splice = O(1)
```

**Interview meta-point:** linked lists are rarely the *best* production structure — but interviewers use them because they are 80% about careful pointer manipulation and drawing, which you cannot fake.

---

#### 2. Complexities (derived, not memorized)

| Op | Complexity | Why |
|----|-----------|-----|
| Access i-th | O(n) | must walk from head |
| Search | O(n) | walk until found |
| Insert at head | O(1) | just re-point head |
| Insert at tail (no tail pointer) | O(n) | walk to end |
| Delete node (given pointer) | O(1) | re-point prev -> next |
| Find middle | O(n) | slow/fast: fast 2, slow 1 |
| Reverse | O(n) | single pass re-pointing |
| Detect cycle | O(n) | Floyd's: fast 2, slow 1 |

**Space:** O(n) total, O(1) extra for most operations (recursion adds O(n) stack).

---

#### 3. THE THREE SUPER-TRICKS

##### Trick 1 — Dummy / sentinel head
```python
dummy = Node(0); dummy.next = head
### operate on dummy.next ... never special-case "removing the head"
```

##### Trick 2 — Slow & Fast pointer
```
head:  1 -> 2 -> 3 -> 4 -> 5 -> null
step0: s=1 f=1
step1: s=2 f=3
step2: s=3 f=5   <- fast.next is None -> slow=3 = MIDDLE  (correct)
```
- **Middle element:** fast moves 2, slow moves 1. When fast exhausts, slow is at mid. O(n), no length needed.
- **Cycle detection (Floyd's):** *"If a cycle exists, fast loops and slowly closes the gap; each iteration the distance between them shrinks by 1, so they must meet. O(n) time, O(1) space."*

##### Trick 3 — Reverse in place (the rite of passage)
```python
def reverse(head):
    prev, cur = None, head
    while cur:
        nxt = cur.next     # save next BEFORE breaking the link
        cur.next = prev
        prev = cur; cur = nxt
    return prev
```
> **Golden rule: always save `nxt` first.** Losing it is the #1 linked-list bug.

---

#### 4. 0 -> OPTIMAL: "Reverse Linked List" (iterative vs recursive)

**v0 Iterative (O(1) space).** Dry run `1 -> 2 -> 3 -> null`:

| step | cur | prev | after flip                              |
|------|-----|------|-----------------------------------------|
| start| 1   | None | 1 -> None                               |
| 1    | 2   | 1    | 1 -> null, 2 -> 1                       |
| 2    | 3   | 2    | 2 -> 1, 3 -> 2                          |
| 3    | None| 3    | 3 -> 2 -> 1 -> null  (return prev = 3)  |

**v1 Recursive (O(n) stack) — the "head + rest" view:**
```python
def reverse(head):
    if not head or not head.next:
        return head
    new_head = reverse(head.next)   # reverse the rest
    head.next.next = head           # make the old next point back
    head.next = None                # detach
    return new_head
```
**Why correct:** trust `reverse(head.next)` returns the reversed *rest*. Then the node that used to follow `head` (`head.next`) is now the *tail* of the reversed rest, so `head.next.next = head` reattaches head at its tail. **The drawing is the proof.**

**Complexity talk:** iterative O(n) time O(1) space; recursive O(n) time but O(n) stack. *"If the interviewer cares about space, I'll do iterative."*

---

#### 5. The linked-list problem families (from the bank)

| Family | Examples | Core move |
|--------|----------|-----------|
| Node manipulation | Reverse, Remove Nth from End, Delete Node | dummy + re-pointing |
| Partition/merge | Merge Two Sorted Lists, Merge K Sorted (heap) | two-pointer walk / comparisons |
| Cycles | Detect cycle, Cycle entry point, Reorder List | Floyd's slow/fast |
| Pattern distance | Middle of LL, Find intersection | slow/fast spacing |
| Copying | Copy List with Random Pointer | interleave original/copy, O(1) extra space |
| Recursively-defined | Reverse in k-groups, Reverse sublist | recursive definition |

##### "Remove Nth Node From End" — the one-pass trick
```python
def removeNthFromEnd(head, n):
    dummy = Node(0); dummy.next = head
    fast = slow = dummy
    for _ in range(n + 1): fast = fast.next        # fast is n+1 ahead
    while fast:
        fast = fast.next; slow = slow.next         # walk together
    slow.next = slow.next.next                     # skip target
    return dummy.next
```
Dry run `1->2->3->4->5, n=2`:
| phase | fast | slow |
|-------|------|------|
| advance n+1=3 | 3 | 0(dummy) |
| walk together | 5 | 2 |
| stop (fast=None) | None | 3 -> skip 4 amnd now 3->5 |

Answer: `1 -> 2 -> 3 -> 5`. Complexity: O(n) "one pass", O(1) space.

---

#### 6. Interview talk-track (linked list)

> "I'll use a dummy head so removing the first node is uniform. Then to find the node n from the end without a second pass, I run fast n+1 steps ahead; slow and fast then move together so slow stops exactly before the target. That's one pass, O(n) time, O(1) space. Let me draw it."

---

**Practice:** question-bank linked-list section · **Next:** [Stacks & Queues — LIFO/FIFO and the monotonic-stack superpower](#sec-stacks-queues)
<div align="center"><img src="_DIAGRAMS/svg/linked-list-reverse.svg" alt="Reversing a linked list in one pass" width="840"/><br/><em>Reversing a linked list in one pass</em></div>

<a id="sec-stacks-queues"></a>
### 05 · Stacks & Queues — LIFO/FIFO and the monotonic-stack superpower

> Stacks answer "most recent first" questions (parsing, recursion, undo). Queues answer "in order" questions (BFS). The **monotonic stack** is the hardest-but-most-asked trick here — it converts many O(n²) "next greater element" problems into O(n).

---

#### 1. INTUITION — the two mental models

- **Stack = a pile of plates.** You only see the top. Last In, First Out (**LIFO**).
- **Queue = a checkout line.** First In, First Out (**FIFO**).

**When interviewers give you one, they want you to spot the ordering metaphor.**
- "balanced parentheses", "reverse polish", "most recent", "backtrack", "min so far in a sequence" → **stack**.
- "level order", "shortest path in unweighted graph", "first come first served", "schedule order" → **queue**.

**Interview axiom:** if a problem's state is nested/recursive and you think "I need to remember what I was doing before", that's a stack.

---

#### 2. Complexities (derived)

| Op | Stack | Queue | Derivation |
|----|-------|-------|-----------|
| push/enqueue | O(1) | O(1) | add to top/back of array or pointer |
| pop/dequeue | O(1) | O(1) | remove top / advance front pointer |
| peek | O(1) | O(1) | look at top/front |
| search | O(n) | O(n) | must dig |
| size | O(1) | O(1) | track counter |

**Under the hood:** using a dynamic array → amortized O(1) push (see complexity-mastery). Using a linked implementation → O(1) constant but node overhead. Interesting follow-up: *"A stack over an array is O(1); over a linked list it is also O(1)."*

---

#### 3. The core stack problems (the ones that repeat forever)

##### 3.1 Balanced parentheses (parity + nesting)
```python
def isValid(s):
    st, pair = [], {')':'(', ']':'[', '}':'{'}
    for c in s:
        if c in pair:
            if not st or st.pop() != pair[c]:
                return False
        else:
            st.append(c)
    return not st
```
Dry run `"({[]})"`: push `(` `{` `[`; on `]` pop `[`✓; on `}` pop `{`✓; on `)` pop `(`✓; stack empty → **True**. Complexity: O(n), O(n).

##### 3.2 Min Stack (the "track an extra state" trick)
Keep a **parallel stack of current minimums**:
```python
stack, min_stack = [], []
push(x):  stack.append(x)
          if not min_stack or x <= min_stack[-1]: min_stack.append(x)
pop():    if stack.pop() == min_stack[-1]: min_stack.pop()
getMin(): return min_stack[-1]
```
All ops O(1) time, O(n) space. The trick = **"state at each moment carried alongside"** — a pattern reused in many problems.

##### 3.3 Implement Queue using Stacks (the "two-stack" trick)
Stack A holds "push" order; on pop, if stack B empty, pour all of A into B (reverses), then pop from B top = oldest.
- **Amortized cost:** each element moves between stacks once → O(1) amortized per op, O(n) space.
- *Talk: "Each element is inserted once, moved at most once, popped once — 3 O(1) ops, so amortized O(1)."* This is the amortized-analysis conversation rehearsed.

---

#### 4. THE MONOTONIC STACK — the algorithm people actually struggle with

**Problem class:** "next greater / next smaller element to the right/left" for every index.

```
arr:   [4, 6, 3, 2, 8, 1]
NGE:   [6, 8, 8, 8, -1, -1]
```
Brute: for each index scan right = **O(n²)**.

**O(n) with a decreasing stack:**
```python
def nextGreater(arr):
    res = [-1]*len(arr)
    st = []                      # indices, values decreasing bottom→top
    for i, x in enumerate(arr):
        while st and arr[st[-1]] < x:
            res[st.pop()] = x    # x is the next greater for all below
        st.append(i)
    return res
```
**WHY it's O(n):** each index pushed once and popped once → total ≤ 2n.

**Dry run** `[4, 6, 3, 2, 8, 1]`:

| i | x | while (top < x) pops → assign | stack after |
|---|----|-------------------------------|-------------|
| 0 | 4 | none | [0] |
| 1 | 6 | pop 0 → res[0]=6 | [1] |
| 2 | 3 | none | [1,2] |
| 3 | 2 | none | [1,2,3] |
| 4 | 8 | pop 3→res[3]=8; pop2→res[2]=8; pop1→res[1]=8 | [4] |
| 5 | 1 | none | [4,5] |

**res = [6,8,8,8,-1,-1]** ✓

**Intuition for the stack:** the stack keeps indices of elements *waiting* for their next greater, ordered so the smallest candidates are on top. When a bigger `x` arrives, it answers *everyone* smaller than it, popping them. Elements that survive to the end get -1.

**Related variants (all O(n) with a tweak):**
- Next smaller element → flip `<` to `>`.
- Previous greater / previous smaller → iterate right-to-left (or check left neighbor).
- Largest Rectangle in Histogram → monotonic increasing stack, pop computes area `height[pop] * (i - stack_top - 1)`.
- Daily Temperatures → same as NGE but store **distance**.

---

#### 5. Queue depth-first: where queues appear in interviews

- **BFS on trees/graphs** — the single biggest use (see tree and graph modules).
- **Level-order traversal** — pops level by level.
- **Implement Stack using Queues** — rotate queue so the back is front.
- **Sliding window maximum (deque)** — see sliding-window module: a **deque** keeping candidate maxima with indices; amortized O(n).

---

#### 6. Interview talk-track (monotonic stack)

> "A naive solution scans right for each element — that's O(n²). But I notice each element only cares about the *nearest* greater element on a correct side, and unmet candidates form a monotonic sequence. If I keep a stack of indices whose values are decreasing, then when a bigger value arrives it resolves all smaller tops it can see. Each index enters and leaves the stack once, so the total is O(n), O(n) space. Let me walk through [4,6,3,2,8,1]..."

---

**Practice:** question-bank stacks & queues · **Next:** [Heaps & Priority Queues — Top-K, median, scheduling](#sec-heaps)

<a id="sec-heaps"></a>
### 06 · Heaps & Priority Queues — Top-K, median, scheduling

> Heap questions are about two things: **"what's the k-th smallest/largest"** and **"continually pick the best item"**. Once you see those signals you should reach for a heap — and you must be able to say *why* its ops are O(log n).

---

#### 1. INTUITION — what does a heap buy you?

A heap is a **partially ordered complete binary tree** packed in an array.

```
             Min-Heap (parent <= children)
               3
             /   \
            5      8
           / \    /
          9   7  11
    array form: [3, 5, 8, 9, 7, 11]
```

- `peek()` (min or max) = **O(1)** — it's just `arr[0]`.
- `poll()` (remove min) = **O(log n)** — swap root with last, sift down.
- `offer()` (insert) = **O(log n)** — append, sift up.
- Because it is an array-backed **complete** tree, height = log₂(n) → every bubble is log n.

**Why not a sorted array?** Inserting into a sorted array is O(n) (shift). The heap gives *O(log n) insert AND O(1) min* — that's the middle ground interviews want you to name.

---

#### 2. Complexity table (with derivations)

| Op | Heap | Why |
|----|------|-----|
| peek min/max | O(1) | array[0] |
| insert | O(log n) | sift up at most height=h=log n levels |
| delete-min | O(log n) | swap root with last node, sift down h levels |
| build heap | O(n) | bottom-up sifting: Σ n/2^h * h = O(n) |
| heapify an array of n | O(n) | *derivation: `Σ_{h=0..log n} n/2^{h+1} · h = O(n)`* |
| heap sort | O(n log n) | n heappops × log n |
| space | O(n) | array of n nodes |

> **The O(n) build derivation is a flex.** *"Building bottom-up: the lowest layer (~n/2 nodes) each sift ≤1 step, next ~n/4 each ≤2... geometric sum converges to a constant times n."*

---

#### 3. WHEN to use a heap — the signal table

| Signal | Example | Use heap |
|--------|---------|----------|
| "top K / k-th largest-smallest" | Kth Largest Element, Top K Frequent | min-heap keeps the k largest |
| "find median of a stream" | Find Median from Data Stream | two heaps (max + min) |
| "merge K sorted lists/arrays" | Merge K Sorted Lists | put heads into heap |
| "repeatedly pick the optimal next" | Task Scheduler, Huffman, Prim/Kruskal | heap = priority queue |
| "schedule / interval conflicts" | Meeting Rooms II | sort + heap (end times) |
| "running best value" | K closest to origin | max-heap of size k |
| Amazon's "Amazon Loves Trees... but heaps everywhere" | — | see company module |

**Anti-signal:** if the problem needs *random access by position*, a heap is wrong (arrays/binary search win). If you need *all elements sorted*, arrays.sort is simpler and O(n log n) total anyway.

---

#### 4. 0 → OPTIMAL: "Kth Largest Element in an Array"

**Problem:** k-th largest in unsorted array.

- **v0 Sort:** sort desc, return `arr[k-1]`. **O(n log n)**, O(1) extra (in-place sort).
- **v1 **Heap of size k** (the "keep the k best" pattern):**

```python
import heapq
def findKthLargest(nums, k):
    heap = []
    for x in nums:
        heapq.heappush(heap, x)          # O(log k)
        if len(heap) > k:
            heapq.heappop(heap)          # evict smallest -> heap holds k LARGEST
    return heap[0]                       # min of the k largest = k-th largest
```
  - Every step at most O(log k). Total **O(n log k)** time, **O(k)** space. *Talk: "I keep a min-heap of size k: I push then pop the smallest if I exceed k, so the heap always holds the k largest seen; its root (minimum) is exactly the k-th largest."*

- **v2 Quickselect (average O(n))** — the *gold* answer:
  - Pick a pivot, partition like quicksort. If pivot index == target → answer. Else recurse only into one side.
  - **Average O(n)** (subproblem halves-ish each round: n + n/2 + n/4 + ... = 2n).
  - **Worst O(n²)** with bad pivots → mitigate with random pivot.

> **Why interviews grade v1 vs v2:** v1 (heap) is the expected solid answer — clear, correct, easy to dry-run. v2 (quickselect) is the differentiator showing you know order-statistics. Say: *"A heap of size k gives O(n log k) and is my safe answer. If you want better average time, quickselect is O(n) average because each partition eliminates a constant fraction of the array; let me outline it."*

**Dry run (heap)** `nums=[3,2,1,5,6,4], k=2`:
| x | heap after push/pop (cap 2) |
|---|----------------------------|
| 3 | [3] |
| 2 | [2,3] |
| 1 | [1,3] then pop 1 -> [3]  (wait: push 1→ [1,2,3] len3 → pop1 → [2,3]) |
| 5 | push5→[2,3,5]→pop2→[3,5] |
| 6 | push6→[3,5,6]→pop3→[5,6] |
| 4 | push4→[4,5,6]→pop4→[5,6] |
root=5 = 2nd largest ✓

---

#### 5. The two-heap "Find Median" pattern (classic FAANG)

```python
import heapq
lo, hi, med, even = [], [], [], True
def add(n):
    nonlocal even
    heapq.heappush(lo, -heapq.heappushpop(hi, n))      # balance into max/gql heap
    if len(lo) < len(hi):
        heapq.heappush(lo, -heapq.heappop(hi))
    med.append((-lo[0] + hi[0]) / 2 if len(lo)==len(hi) else -lo[0])
```
- max-heap `lo` for lower half, min-heap `hi` for upper half. Each add O(log n), so all-stream O(n log n).
- *Explain: "The largest of the bottom half and smallest of the top half sandwich the median. Insert O(log n), median O(1)."*

---

#### 6. Common heap pitfalls

| Pitfall | Reality |
|---------|---------|
| Python `heapq` is **min-heap only** | negate values for a max-heap |
| Heap of tuples compares first element | use `(key, item)` or custom comparator |
| Forgetting to `pop` when over k | heap grows unbounded → must pop each insert |
| Saying "build is O(n log n)" | `heapify` is O(n); building by n inserts is O(n log n) |
| Object keys need comparator in some languages | pass key= or comparator, know it for Java `PriorityQueue` |

---

#### 7. Heap problem ladder (question bank)

1. Kth Largest / Smallest Element
2. Top K Frequent Elements (count dict + heap)
3. K Closest Points to Origin (max-heap size k)
4. Kth Largest in a Stream (min-heap size k)
5. Find Median from Data Stream (two heaps)
6. Merge K Sorted Lists (heap of heads)
7. Task Scheduler / Meeting Rooms II (greedy + heap)
8. Reorganize String (heap by frequency)

---

#### 8. Interview talk-track

> "I need the k largest, updated incrementally, so I'll keep a min-heap capped at size k. Every insert costs O(log k), evicting the smallest keeps only candidates that matter, and the root is my answer: O(n log k) time, O(k) space. If memory is the concern I can say quickselect gives O(n) average with O(1) extra space; the heap is simpler to reason about, though."

---

**Practice:** question-bank heaps section · **Next:** [Trees & BST — the most-asked structure, period](#sec-trees)

<a id="sec-trees"></a>
### 07 · Trees & BST — the most-asked structure, period

> Trees dominate FAANG question banks (Amazon especially). Master the **3 traversals**, the **recursive view** (`root + left + right`), and **BST properties**. Almost every "hard-looking" tree problem is a traversal with a running value.

---

#### 1. INTUITION — a tree as a recursive definition

A binary tree is: **`root` + a left subtree + a right subtree** (each subtree *is a tree*). This recursive self-definition is why recursion is the natural tool.

```
        1
       / \
      2   3
     / \
    4   5
Height      = longest root-to-leaf path (3 here: 1→2→4)
Number of nodes n, height h, balanced → h = log n; skewed → h = n
```

**Two classic questions always asked:**
- "What is the height?" → `1 + max(height(left), height(right))`, O(n) time.
- "What's the time to traverse all nodes?" → each node visited once → **O(n)**. (Say it for *every* traversal family — very easy credit.)

---

#### 2. THE 3 TRAVERSALS — order and dry runs

For `1(2(4,5),3(,6))`:
```
        1
       / \
      2   3
     / \   \
    4   5   6
```

| Traversal | Rule | Result |
|-----------|------|--------|
| **Inorder** | left → node → right | 4, 2, 5, 1, 3, 6   *(BST: sorted!)* |
| **Preorder** | node → left → right | 1, 2, 4, 5, 3, 6   *(copy/serialize)* |
| **Postorder** | left → right → node | 4, 5, 2, 6, 3, 1   *(delete tree)* |

**Recursive template (inorder example):**
```python
def inorder(root):
    if not root: return []
    return inorder(root.left) + [root.val] + inorder(root.right)
```
**Iterative with explicit stack (inorder) — the dry-run that scores:**
```python
def inorder(self, root):
    res, st, cur = [], [], root
    while st or cur:
        while cur:
            st.append(cur); cur = cur.left     # go far left
        cur = st.pop()
        res.append(cur.val)                    # visit
        cur = cur.right                        # then right subtree
    return res
```
Dry run on `1(2(4,5))`:
| op | stack | cur | res |
|----|-------|-----|-----|
| push chain | [1,2,4] | None | [] |
| pop | [1,2] | 4 | [4] |
| (4.right None) | [1,2] | None | — |
| pop | [1] | 2 | [4,2] |
| push 5 | [1,5] | None | [4,2] |
| pop | [1] | 5 | [4,2,5] |
| pop | [] | 1 | [4,2,5,1] |

Result `4,2,5,1` ✓

**Complexity:** every traversal O(n) time, O(h) stack space (h = height, worst n).

---

#### 3. BFS / Level-Order — the "queue" traversal

```python
def levelOrder(root):
    res, q = [], deque([root] if root else [])
    while q:
        level = []
        for _ in range(len(q)):              # all nodes of current level
            node = q.popleft()
            level.append(node.val)
            if node.left: q.append(node.left)
            if node.right: q.append(node.right)
        res.append(level)
    return res
```
Result for tree above: `[[1],[2,3],[4,5,6]]`.
- **Time O(n)** (each node queued once), **space O(w)** where w = max level width (worst n/2).
- *Talk: "BFS visits level by level — that's a queue: dequeue all of one level, enqueue all their children."*

**When BFS over DFS?** Shortest-path-in-levels, zig-zag, right-side-view, min depth. When "longest/depth/combination", DFS is simpler.

---

#### 4. BST — the sorted view

A **Binary Search Tree**: left subtree values < node < right subtree values, recursively. Superpower: **inorder = sorted array**.

| Op | Balanced | Worst (skewed) |
|----|----------|----------------|
| Search / Insert / Delete | O(log n) | O(n) |
| Min / Max | O(log n) (go left / right) | O(n) |

**Validate BST** — the bounds trick:
```python
def isValidBST(root):
    def go(node, lo, hi):
        if not node: return True
        if not (lo < node.val < hi): return False
        return go(node.left, lo, node.val) and go(node.right, node.val, hi)
    return go(root, -inf, inf)
```
*Why bounds work:* each node narrows the allowed corridor for its children — left must stay `(lo, node.val)`, right `(node.val, hi)`. The trick that trips people: **comparing only to parent is wrong** (a far-right node of a left subtree might exceed root).

**Lowest Common Ancestor (BST):**
```python
def lowestCommonAncestorBST(root, p, q):
    while root:
        if p.val < root.val and q.val < root.val: root = root.left
        elif p.val > root.val and q.val > root.val: root = root.right
        else: return root
```
O(log n) — LCA is the first node where p and q diverge ("one left one right, or equal").

---

#### 5. Classic non-trivial tree problems (0 → optimal instincts)

1. **Invert Binary Tree** — swap children recursively. **O(n)**, O(h).
2. **Max Depth** — `1 + max(depth(L), depth(R))`.
3. **Diameter of Binary Tree** — longest *path* (not necessarily through root). Track `depth`; answer = max over nodes of `depth(L)+depth(R)`. Single post-order pass **O(n)**.
4. **Path Sum III** — count paths summing to `target`; prefix-sum-on-tree with hash map during DFS (like arrays!).
5. **Serialize / Deserialize** — preorder with null markers; rebuild recursively.
6. **Lowest Common Ancestor (binary tree)** — recursive: if both children return non-null, root is LCA; else pass up the non-null one. O(n).
7. **Kth Smallest in BST** — inorder counter, stop at k. O(h+k).
8. **Balanced / isBinaryTree** — compute height and balance in one pass, return -1 on imbalance.

---

#### 6. WHEN to use which tree algorithm (signal table)

| Signal | Tool |
|--------|------|
| "longest/greatest/deepest" | DFS (post-order accumulate) |
| "level / depth order / shortest" | BFS with queue |
| "all paths / all combinations" | DFS with path tracking + backtracking |
| "sorted order" (BST) | inorder |
| "insert / search worst O(log n)" | balanced BST demand |
| "validate / property on every node" | recursive check carrying bounds/state |
| "parent info needed" | store parent map (hash) / threaded |

---

#### 7. Interview talk-track (tree)

> "A tree is naturally recursive — it's a root plus two subtrees. My base case is a null node. I'll compute a value for each node from its children with a post-order DFS. Every node is visited once and does constant work, so **O(n)** time; space is **O(h)** for the call stack, which is worst-case O(n) for a skewed tree, O(log n) if balanced."

---

**Excalidraw diagram:** [`../_DIAGRAMS/tree-traversals.excalidraw`](_DIAGRAMS/svg/tree-traversals.svg)

<div align="center"><img src="_DIAGRAMS/svg/tree-traversals.svg" alt="Tree traversal orders on one small tree" width="840"/><br/><em>Tree traversal orders on one small tree</em></div>

<a id="sec-graphs"></a>
### 08 · Graphs — model ANY problem as a graph (Google's love)

> Google interviews are famous for graph problems. The single most valuable skill: **translating an English problem into nodes + edges**, then choosing BFS/DFS/topological-sort/union-find/Dijkstra. Once modeled, solutions become mechanical.

---

#### 1. INTUITION — what IS a graph?

Nodes (vertices) + edges connecting them. Problems disguised as graphs:

| English problem | Node | Edge |
|-----------------|------|------|
| "island of 1s in a grid" | each cell | 4-neighbor adjacency |
| "courses, prerequisites" | course | dependent-on |
| "friend connections" | person | friendship |
| "city roads / flight costs" | city | road with weight |
| "word transformation rules" | word | one-letter-differ |
| "state of a puzzle (LC 773)" | board config | one-move |

```
Graph (undirected):         Directed graph (cyclic→acyclic):
  A ── B ── D                  A → B → D
  │    │                      ↓    ↑     (A→C→B→D, no cycle here? D has no out)
  C ── E                      C ──→
```

---

#### 2. Representations — space & choice

| Rep | Space | Lookup | Notes |
|-----|-------|--------|-------|
| Adjacency matrix `n×n` | O(n²) | O(1) | good for dense/small; bad for big |
| Adjacency list `{u:[v,...]}` | O(V+E) | O(deg) | **default choice** |
| Edge list | O(E) | slow | used then sorted/kruskal |

**Say it out loud:** *"I'll use an adjacency list — O(V+E) space, each node stores its neighbors — because it matches how I traverse."*

---

#### 3. BFS vs DFS — WHEN and COMPLEXITY (the two big questions)

| | BFS | DFS |
|--|-----|-----|
| Tool | **queue (FIFO)** | **stack / recursion** |
| Discovery order | level by level | go deep, then backtrack |
| Best for | shortest path in unweighted, level info, "minimum steps" | reachability, all paths, cycles, topological, components |
| Space | O(width) queue | O(depth) stack/recursion |
| Time both | **O(V + E)** | **O(V + E)** |

> **The O(V+E) derivation (say this!):** *"Each node is visited once — that's V visits. For each visit we scan its neighbors once — total work over all nodes equals the sum of degrees = 2E for undirected, E for directed. So O(V + E)."*

##### BFS for shortest path (unweighted) — level counting
```python
from collections import deque
def bfs(start, target):
    q = deque([(start, 0)]); seen = {start}
    while q:
        node, d = q.popleft()
        if node == target: return d
        for nxt in graph[node]:
            if nxt not in seen:
                seen.add(nxt); q.append((nxt, d+1))
    return -1
```
**Why BFS finds shortest:** when you first reach a node you take the fewest edges possible — nodes are discovered in non-decreasing distance order. Level = distance.

##### DFS (recursive) for reachability / counting components
```python
def dfs(node):
    seen.add(node)
    for nxt in graph[node]:
        if nxt not in seen: dfs(nxt)
```

##### Grid → implicit graph (Number of Islands pattern)
```python
def numIslands(grid):
    def dfs(i, j):
        if i < 0 or j < 0 or i >= len(grid) or j >= len(grid[0]) or grid[i][j] != '1':
            return
        grid[i][j] = '0'                       # sink the island (mark visited)
        for di, dj in ((1,0),(-1,0),(0,1),(0,-1)):
            dfs(i+di, j+dj)
    count = 0
    for i in range(len(grid)):
        for j in range(len(grid[0])):
            if grid[i][j] == '1':
                count += 1; dfs(i, j)
    return count
```
Time O(rows×cols) (each cell touched once), space O(rows×cols) worst for recursion. **Module pattern:** every unvisited land cell starts a DFS that claims the whole island.

---

#### 4. Topological Sort (ordering dependencies)

**Use when:** problem says "order", "dependencies", "prerequisites", "schedule courses".

##### Kahn's algorithm (BFS + in-degree)
```
1. compute in-degree of every node
2. queue all in-degree 0 nodes
3. repeatedly pop u; decrease in-degree of each v in adj[u]; push v if reaches 0
4. result length == V ? order : there was a cycle
```
**Dry run** `courses: [0:1, 0:2, 1:3, 2:3]`:
| step | queue | in-degrees | popped |
|------|-------|------------|--------|
| init | [0] | 0:0,1:1,2:1,3:2 | — |
| pop 0 | [1? no; 2:1→0 → push 2] | 1:1,2:0,3:2 | 0 |
| pop 2 | push 3 (2→0) | 1:1,3:1 | 0,2 |
| pop 1 | 3:0 push 3 | 3:0 | 0,2,1 |
| pop 3 | [] | — | 0,2,1,3 |

Valid order `[0,2,1,3]`. **O(V+E)** time, O(V) space.
- *Detect cycle:* if result has fewer nodes than V → cycle. Also used for "can finish all courses".

---

#### 5. Shortest path in weighted graph → Dijkstra

```python
import heapq
def dijkstra(graph, src):
    dist = {v: float('inf') for v in graph}; dist[src] = 0
    pq = [(0, src)]
    while pq:
        d, u = heapq.heappop(pq)
        if d > dist[u]: continue                  # stale entry
        for v, w in graph[u]:
            if dist[u] + w < dist[v]:
                dist[v] = dist[u] + w
                heapq.heappush(pq, (dist[v], v))
    return dist
```
- **WHY O(E log V):** each edge relaxes at most once → E pushes; heap ops O(log V); plus settle. So O(E log V).
- **The greedy argument:** once popped, distance is *final* because all weights non-negative — any other route is longer.
- *Never use Dijkstra with negative weights (Bellman-Ford instead).*

---

#### 6. Union-Find (Disjoint Set) — for connectivity

Detailed module [Union-Find (Disjoint Set) — connectivity in near-O(1)](#sec-union-find). Quick ref:
```python
parent = list(range(n))
def find(x):
    while parent[x] != x:
        parent[x] = parent[parent[x]]   # path compression
        x = parent[x]
    return x
def union(a, b):
    ra, rb = find(a), find(b)
    if ra != rb: parent[ra] = rb
```
Nearly **O(α(n)) ≈ O(1)** amortized. Great for: Number of Provinces, Accounts Merge, Redundant Connection, "same group" problems.

---

#### 7. WHICH graph algorithm? — decision flow (interview gold)

```
Is it a graph problem?  (dependencies / adjacency / grid-map / transformations?)
│
├─ Shortest path, unweighted ......... BFS (level count)
├─ Shortest path, weighted ............ Dijkstra (or Bellman-Ford if negatives)
├─ Ordering / prerequisites ........... Topological sort (Kahn)
├─ Reachability / components / cycles . DFS (recursion) or iterative
├─ "Minimum steps to transform" ....... BFS on states
├─ Connectivity / same-set groups ..... Union-Find
└─ All paths / permutations on graph .. DFS + backtracking
```

---

#### 8. Interview talk-track (graph)

> "Let me model this as a graph: each course is a node, and a prerequisite is a directed edge. I need an order where every edge points forward — that's a topological sort. I'll compute in-degrees, start from all zero-in-degree nodes, and process with a queue; if I can't visit all V nodes there's a cycle, so it's impossible. Complexity: each edge and vertex handled once — O(V + E) time, O(V) space for the adjacency list and in-degree array."

---

**Diagrams:** [`../_DIAGRAMS/bfs-dfs.excalidraw`](_DIAGRAMS/svg/bfs-dfs.svg) · **Next:** [Trie (Prefix Tree) — prefix matching in O(length)](#sec-trie)
<div align="center"><img src="_DIAGRAMS/svg/bfs-dfs.svg" alt="BFS vs DFS on the same graph" width="840"/><br/><em>BFS vs DFS on the same graph</em></div>

<a id="sec-trie"></a>
### 09 · Trie (Prefix Tree) — prefix matching in O(length)

> Tries are niche but appear at Google/Microsoft once you hit enough problems. They make **prefix queries** O(L) instead of scanning every word. Autocomplete, spell-check, word-search games, IP routing.

---

#### 1. INTUITION — what problem does a trie solve?

You have n words, each length L. "How many words start with a prefix P?"

- Brute: scan all n words checking each prefix → **O(n × L)**.
- Trie: walk the prefix path once → **O(L)**.

Cost: **space** — one node per character in the union of words (worst O(total chars)).

```
            (root)
         /   |   \
        a    b    c
       /     |     \
      p      a      a
      |      |      |
      p      t     t
      |      |      |
      le*   ter*   (cp) → "cat" ends here (leaf marks a word end)
"apple"*  "batter"*
```

Each node = one character + children map + `is_word` flag (and optionally a count).

---

#### 2. The three core ops (complexity derived)

| Op | Complexity | Derivation |
|----|-----------|-----------|
| insert(word) | O(L) | traverse/create L nodes |
| search(word) | O(L) | walk L nodes, end at word marker |
| startsWith(prefix) | O(L) | walk L nodes; existence of path |
| space | O(total chars) | each distinct char position = node |

**Implementation (the classic):**
```python
class Trie:
    def __init__(self):
        self.child = {}
        self.end = False
    def insert(self, w):
        node = self
        for ch in w:
            node = node.child.setdefault(ch, Trie())
        node.end = True
    def search(self, w):
        node = self._walk(w)
        return node is not None and node.end
    def startsWith(self, p):
        return self._walk(p) is not None
    def _walk(self, s):
        node = self
        for ch in s:
            if ch not in node.child: return None
            node = node.child[ch]
        return node
```
Dry run `insert("cat")`: root→c(new)→a(new)→t(new,end). `insert("car")`: root→c(exists)→a(exists)→r(new,end). Stored: `{c:{a:{t:end, r:end}}}`.

**Time:** O(L) per op; building trie of n words = O(total chars). **Space:** O(total distinct chars across nodes).

---

#### 3. WHEN vs alternatives

| Need | Trie | Alternative |
|------|------|-------------|
| Prefix has/query | trie O(L) | hash set can't do prefixes |
| All words with prefix | trie DFS from node | sort + binary search lower_bound |
| Anagrams/word count | hash map (easier) | trie for autocomplete |
| Levenshtein/is an edit away | trie + DFS | DP on each word (O(n·L·L)) |
| Word search on board | **trie + backtracking** = Word Search II | check each word separately (slow) |

**The Word Search II pattern (the classic trie interview):** build trie of dictionary words, then DFS the board; at each cell walk the trie. When a word-end node is reached, add to result. Trie prunes dead branches from the search — that's the payoff.

---

#### 4. 0 → OPTIMAL: "Auto-complete / K words with prefix"

Thinking ladder:
1. **v0 Linear:** for each word, check `word.startswith(prefix)` → O(n·L), and sort results.
2. **v1 Trie + DFS collect:** walk to prefix node O(L), then DFS collect all word-end descendants, sort by count. O(L + |results| · L).
3. **v2 Trie collecting during insert** — store ranked top-k at each node (heavy)… usually overkill; mention the trade: *"I can store the top answers in each node but that multiplies insert cost; better to collect on demand."*

**Interview answer to give:** *"Insert all words in a trie, O(total chars). To autocomplete, walk the prefix O(L), then DFS the subtree to gather words O(k·L) where k is the number of matches. Total O(L + k·L), much better than re-scanning n words."*

---

#### 5. Interview talk-track

> "I'll use a trie because we need shared-prefix queries, not exact lookups. Insert is O(word length) per word. A prefix query walks to the node for the prefix in O(prefix length), then a DFS gathers all completions. Space is the total characters across all words, shared where prefixes overlap."

---



<a id="sec-union-find"></a>
### 10 · Union-Find (Disjoint Set) — connectivity in near-O(1)

> Union-Find answers one question fast: **"are two items in the same connected group?"** Used for graph connectivity, accounts merge, redundant connections, Kruskal's MST. Amazingly, with two optimizations it becomes effectively constant time.

---

#### 1. INTUITION — the "disjoint sets" model

Think of *groups*. Each element points (directly or eventually) to a **root/representative**.

```
Group of {1,2,3}:  parent[1]=1  parent[2]=1  parent[3]=1
Group of {4,5}:    parent[4]=4  parent[5]=4

find(3) → 1        find(5) → 4        groups are different → not connected
union(1,4) merges → new root for all
```

Two operations:
- `find(x)` — which group does x belong to? (walk parent pointers to root)
- `union(a,b)` — merge a's group with b's group.

---

#### 2. Implementation and the two magic optimizations

```python
parent = list(range(n))
rank = [0]*n

def find(x):
    if parent[x] != x:
        parent[x] = find(parent[x])     # PATH COMPRESSION: flatten tree
    return parent[x]

def union(a, b):
    ra, rb = find(a), find(b)
    if ra == rb: return False            # already same group
    if rank[ra] < rank[rb]:
        parent[ra] = rb
    elif rank[ra] > rank[rb]:
        parent[rb] = ra
    else:
        parent[rb] = ra; rank[ra] += 1   # UNION BY RANK: keep trees short
    return True
```

| Optimization | Effect | Complexity |
|--------------|--------|-----------|
| (none) pure parent-walk | worst O(n) per find | O(n) |
| union by rank only | tree height ≤ log n | O(log n) per op |
| path compression only | amortized nearly O(1) | O(α(n)) |
| **both** | **inverse Ackermann α(n) ≈ ≤ 4 for any practical n** | **O(α(n)) ≈ O(1)** |

**Derivation talk:** *"Path compression flattens the tree as we walk, and union-by-rank keeps height logarithmic; together, the sum of work over m operations is near-linear, giving the inverse-Ackermann bound — effectively constant."*

---

#### 3. DRY RUN — `union(1,2), union(2,3), union(4,5), union(3,4)` on n=6

| op | parent after | roots |
|----|--------------|-------|
| init | [0,1,2,3,4,5] | each own |
| u(1,2) | [0,1,1,3,4,5] | 1 |
| u(2,3) | [0,1,1,1,4,5] | 1 (find(2)=1→union 1&3) |
| u(4,5) | [0,1,1,1,4,4] | 4 |
| u(3,4) | [0,1,1,1,4,4]? find(3)=1, find(4)=4 → parent[4]=1 or parent[1]=4 depending on rank | all merge → root e.g. 1 |

**find(5):** 5→4→(compression)→1. All six now connected.

---

#### 4. WHEN to use Union-Find (decision signals)

| Signal | Example | Why Union-Find |
|--------|---------|----------------|
| "same group / connected / province" | Number of Provinces | connectivity query |
| "merge accounts by shared email" | Accounts Merge | group emails |
| "add edge, detect cycle" | Redundant Connection, Course Schedule II | cycle = union that fails |
| "minimum spanning tree" | Kruskal's | sort edges, union until connected |
| "number of islands after floods" | dynamic grids | count distinct roots + decrement on merge |

**Alternative:** BFS/DFS gives components in O(V+E) but rebuilds everything for dynamic updates. Union-Find handles incremental unions cheaply.

---

#### 5. 0 → OPTIMAL: "Accounts Merge"

**Problem:** list of `[name, email1, email2...]`; merge accounts sharing any email.

- **v0 naive:** compare every pair's email sets → O(n² × L).
- **v1 graph/DFS:** build email → account edges, find connected components. O(n·L).
- **v2 Union-Find:** index each email to an account; union accounts sharing emails.
```
email_map: email -> account_id
for each account, for each email:
    if email already seen: union(account_id, seen[email])
    else: seen[email] = account_id
then group accounts by root, collect emails, sort.
```
**Complexity:** O(total emails × α) ≈ O(total emails), plus sorting per group. Space O(total emails).

---

#### 6. Interview talk-track

> "I need to merge groups of accounts that share emails, so I'll use a disjoint set. Each account is a node; emails map to an account. If an email was already mapped to a different account, I union those accounts. Find with path compression is effectively O(1); building all unions is linear in the total number of emails. Then I collect each root's emails and sort."

---




## Phase 4 · Algorithms

<a id="phase-4--algorithms"></a>
<a id="sec-two-pointers"></a>
### 01 · Two Pointers — pairing, searching, and in-place in sorted space

> Two pointers is the **most frequently used linear-time trick in interviews**. It converts many O(n²) pair-searches into O(n). If a problem mentions a **sorted array**, pairs/triplets, or in-place operations — reach for two pointers first.

---

#### 1. INTUITION — the power of exploiting order

When the array is sorted, you have *direction*. Two pointers let you **bracket the answer space**: a `left` pointer walks up, a `right` pointer walks down, and **the decision at each step eliminates a whole region** — not just one element.

```
Sorted:   [ -4, -1, 0, 2, 3, 9 ]    target sum = 2
             l                    r
step: -4 + 9 = 5 > 2  →  too big → move r left
       -4 + 3 = -1 < 2 →  too small → move l right
        -1 + 3 = 2   →  FOUND!
```
At each rejected step we **remove one element's future**, so we only examine O(n) pairs in total.

---

#### 2. WHY it's O(n) — the correctness/derivation story

For **Two Sum on a sorted array**:
```
while (l < r) {
  s = a[l] + a[r];
  if (s == target) return;
  else if (s < target) l++;   // any pair with CURRENT l is too small → l can never pair with anyone
  else r--;                   // any pair with CURRENT r too big → r can never pair
}
```
- Every loop iteration is O(1) and **either l advances or r retreats** — at most n steps total.
- **Invariant proof:** candidate pair set shrinks monotonically; because the array is sorted, moving the wrong-direction pointer is provably safe (the complement can't exist). 

**The "why you can skip" argument they want to hear:**
> *"If the sum is too big, then `a[r]` is too large for `a[l]`; and since everything to the right of `l` is even larger, no element can pair with `a[r]` to reach target. So I can discard `r`. That's why each step is safe and the total is O(n)."*

---

#### 3. THE BIG THREE two-pointer problems

##### 3.1 Two Sum (sorted) → above. O(n), O(1).
##### 3.2 Container With Most Water
```python
def maxArea(height):
    l, r, best = 0, len(height)-1, 0
    while l < r:
        area = min(height[l], height[r]) * (r - l)
        best = max(best, area)
        if height[l] < height[r]:
            l += 1
        else:
            r -= 1
    return best
```
**Why move the shorter side:** area bounded by the shorter line; keeping it can't beat a future (wider but taller) container — so discard the *shorter* side. O(n), O(1).

##### 3.3 Three Sum (find all triplets = 0)
```python
def threeSum(nums):
    nums.sort(); res = []
    for i in range(len(nums)-2):
        if i > 0 and nums[i] == nums[i-1]: continue      # skip dup first
        l, r = i+1, len(nums)-1
        while l < r:
            s = nums[i] + nums[l] + nums[r]
            if s < 0: l += 1
            elif s > 0: r -= 1
            else:
                res.append([nums[i], nums[l], nums[r]])
                l += 1
                while l < r and nums[l] == nums[l-1]: l += 1   # skip dups
    return res
```
- Sort O(n log n), then for each i the two-pointer scan O(n) → **O(n²)** total, **O(1)** extra space.
- Derivation: *"Nested loop over i and the l/r window — the window scan is O(n) per i, so O(n²) dominates the sort."*

---

#### 4. When sorted-ness is NOT given

If the array is **unsorted**:
- Two pointers won't help directly (no direction). Use **hash map** (Two Sum classic O(n) time O(n) space).
- Or **sort first** (loses original indices — note it: "if I need indices I'll store them before sorting, or use a hash map").

```
Decision:
  need pair/triplet of values        → sort + two pointers (space)  OR  hash map (time)
  in-place overwrite (e.g. remove dup) → two pointers on same direction
  already sorted                      → two pointers absolutely
```

---

#### 5. The "same-direction pointers" variant (in-place / subarray)

Two pointers can also move in **the same direction** (slow/fast, or write/read):

**Remove Duplicates in-place (sorted):**
```python
def removeDuplicates(nums):
    w = 1
    for r in range(1, len(nums)):
        if nums[r] != nums[w-1]:
            nums[w] = nums[r]; w += 1
    return w
```
Dry run `[0,0,1,1,1,2,2,3]`:
| r | nums[r] | nums[w-1] | action | array |
|---|---------|-----------|--------|-------|
| 1 | 0 | 0 | dup, skip | [0,0,1,...] |
| 2 | 1 | 0 | write → w=2 | [0,1,1,...] |
| 3 | 1 | 1 | dup | — |
| 4 | 1 | 1 | dup | — |
| 5 | 2 | 1 | write → w=3 | [0,1,2,...] |
| 6 | 2 | 2 | dup | — |
| 7 | 3 | 2 | write → w=4 | [0,1,2,3] |
Returned length **4**. `w` = next write position, `r` = reader. **O(n), O(1).**

Other same-direction uses: Move Zeroes, partition by pivot, Merge Sorted Arrays (from the back).

---

#### 6. Signal table — when to say "two pointers"

| Phrase in the problem | Tool | Why |
|----------------------|------|-----|
| "sorted array" + "sum/target" | opposite-direction 2-p | direction gives skip-safety |
| "pairs/triplets that sum to..." | sort + 2-p | O(n²) beats O(n³) |
| "in-place" + "O(1) space" | same-direction 2-p | overwrite pattern |
| "remove/duplicates in sorted" | same-direction 2-p | write-pointer |
| "container/trap water" | opposite-direction 2-p | discard smaller side |
| "reverse in place" | 2-p swapping | swap ends |
| "linked list middle/cycle" | fast & slow | 2 nodes apart |
| "palindrome" | 2-p from ends | compare to center |

---

#### 7. Interview talk-track (full)

> "Sorted array + two-sum → I'll run two pointers from both ends. At each step the sum tells me whether the left is too small or the right is too big, so I can safely discard one. That eliminates one element per iteration, making it O(n) with O(1) space. Let me trace `[-4,-1,0,2,3,9]`: -4+9=5, too big, move right..."

---

**Excalidraw:** [`../_DIAGRAMS/sliding-window.excalidraw`](_DIAGRAMS/svg/sliding-window.svg) · **Next:** [Sliding Window — contiguous subarray/substring solved in O(n)](#sec-sliding-window)

<a id="sec-sliding-window"></a>
### 02 · Sliding Window — contiguous subarray/substring solved in O(n)

> If you see **"contiguous subarray"** or **"longest substring"** with some property, sliding window is almost always the answer. After hash maps, it is the single most tested pattern — Meta, Google, and Amazon all lean on it.

---

#### 1. INTUITION — why the window is so powerful

A brute force over every subarray is O(n^2) — there are `n(n+1)/2` subarrays. Sliding window realizes: *"I don't need to re-examine a subarray from scratch; I only need to know what changed at its two ends."*

```
Fixed window (k=3):            Variable window (property-based):
[1,2,3] -> [2,3,4] -> [3,4,5]   expand right as long as valid;
 old window + new end - old start   if invalid, shrink from left
```

**Two flavors:**
1. **Fixed size k**: sum/check each window. First window O(k), then each slide O(1) -> **O(n)**.
2. **Variable size**: expand right; *while* the window violates the constraint, shrink left. **Amortized O(n)** — every index is added once and removed at most once.

---

#### 2. THE ANATOMY (the template to know cold)

```python
def sliding_window(nums):          # variable-window, longest-valid
    left = 0
    state = <initial>
    best = 0
    for right in range(len(nums)):
        state += nums[right]                 # 1) extend window
        while not <valid(state)>:            # 2) shrink while invalid
            state -= nums[left]
            left += 1
        best = max(best, right - left + 1)   # 3) update answer
    return best
```

For **fixed-size k** it's even simpler:
```python
def fixed_window(nums, k):
    cur = sum(nums[:k]); best = cur
    for i in range(k, len(nums)):
        cur += nums[i] - nums[i - k]         # slide: add new, drop old
        best = max(best, cur)
    return best
```
**O(n)** because each slide is O(1). *Derivation: "The first window costs k; each of the remaining n-k steps costs O(1) — total O(n)."*

---

#### 3. WHY variable-window is O(n) — the amortized argument (memorize this phrase)

> *"The right pointer advances n times. The left pointer only ever moves right, and at most n total — every element enters once and leaves once. So even though there's a `while` inside, total work is O(n), not O(n^2)."*

That's the exact reasoning that converts an "O(n^2)-looking" solution into the O(n) answer interviewers reward.

---

#### 4. 0 -> OPTIMAL with dry run: "Longest Substring Without Repeating Characters"

(Full module: `_DATA-STRUCTURES/02-strings.md`; here the window anatomy.)

```python
def lengthOfLongestSubstring(s):
    seen, left, best = {}, 0, 0
    for right, ch in enumerate(s):
        if ch in seen and seen[ch] >= left:
            left = seen[ch] + 1
        seen[ch] = right
        best = max(best, right - left + 1)
    return best
```
Dry run `s = "abcabcbb"`:

| right | ch | left before | window      | best |
|-------|----|-------------|-------------|------|
| 0     | a  | 0           | a           | 1    |
| 1     | b  | 0           | ab          | 2    |
| 2     | c  | 0           | abc         | 3    |
| 3     | a  | 1 (repeat)  | bca         | 3    |
| 4     | b  | 2           | cab         | 3    |
| 5     | c  | 3           | abc         | 3    |
| 6     | b  | 5           | b           | 3    |
| 7     | b  | 7           | b           | 3    |

Answer **3**. Time O(n), space O(alphabet).

---

#### 5. THE FAMILY — signals and variants

| Variant | Signal | Difference |
|---------|--------|-----------|
| Fixed window sum/max | "subarray of size k" | slide O(1) |
| Smallest window satisfying X | "shortest substring with ..." | update `best` inside the while |
| Longest window with at most K diffs | "at most k distinct/chars" | shrink to at-most-k |
| Count windows for a criteria (219/930) | "number of subarrays with" | at end count then shrink |
| Frequency/permutation match | "permutation", "anagram in s" | maintain 26-array and match counts |
| Deque-based (Max in window) | "maximum in each sliding window" | monotonic deque, amortized O(n) |

**The count-all-windows trick:** when asked *"how many subarrays with sum <= k"*, you can count `right - left + 1` windows per step — the windows ending at `right` all become valid.

---

#### 6. Common mistakes (interview-real)

| Mistake | Fix |
|---------|-----|
| Resetting window from scratch each time | that's O(n^2) again — you lose the point |
| Shrinking more than needed (breaking the counter) | shrink with a `while` until valid again |
| Using `for` while not knowing left can move back | left never moves back — an invariant to state |
| Array vs map for char counts | use array[26] when char alphabet known |
| Forgetting amortized justification | say "left moves n times total" |
| Recomputing window sum | keep running `state`; update O(1) per step |

---

#### 7. Interview talk-track

> "This is a variable sliding window over contiguous substrings. Naively all substrings is O(n^2). Instead I extend right, and if the window becomes invalid I shrink left until valid, which is safe because the left pointer never goes backward — amortized O(n). I keep a running count and a last-seen map. Dry run: ..."

---

**Excalidraw:** [`../_DIAGRAMS/sliding-window.excalidraw`](_DIAGRAMS/svg/sliding-window.svg) · **Next:** [Binary Search — the 1-in-1000 classic](#sec-binary-search)
<div align="center"><img src="_DIAGRAMS/svg/sliding-window.svg" alt="Sliding-window anatomy — extend right, shrink left" width="840"/><br/><em>Sliding-window anatomy — extend right, shrink left</em></div>

<a id="sec-binary-search"></a>
### 03 · Binary Search — the 1-in-1000 classic

> The #1 "trick" algorithm. It appears in pure form ("search in sorted array"), disguised form ("rotated array"), and as *binary search on the answer* ("find the minimum X such that predicate(X) is true"). Master both the mechanics AND the generality.

---

#### 1. INTUITION — what makes binary search O(log n)

Every step **halves the search space**. From n items:
```
search in [0..n)          size n
step 1 (mid)  ->          size n/2
step 2                     size n/4
...
step k                     size n/2^k = 1  ->  k = log2(n)  steps
```
**The single reason it's O(log n): the space halves each iteration.** That's not memorized, that's counted: `2^k = n`.

---

#### 2. The canonical implementation (avoid the classic bugs)

```python
def binarySearch(nums, target):
    lo, hi = 0, len(nums) - 1
    while lo <= hi:
        mid = lo + (hi - lo) // 2        # avoid overflow (lo+hi)/2
        if nums[mid] == target:
            return mid
        elif nums[mid] < target:
            lo = mid + 1                 # target in right half
        else:
            hi = mid - 1                 # target in left half
    return -1
```

| Pitfall | Fix |
|---------|-----|
| `(lo+hi)//2` integer overflow | `lo + (hi-lo)//2` |
| `while lo < hi` vs `<=` | use `<=` when mid can equal target and you return early |
| Infinite loop when `lo=hi` | always adjust by ±1 on both sides, or keep `lo=mid+1` |
| Off-by-one choosing left/right | test on 3-element arrays mentally |

**Dry run** `nums=[1,3,5,7,9], target=7`:
| lo | hi | mid | nums[mid] | action |
|----|----|-----|-----------|--------|
| 0  | 4  | 2   | 5 < 7     | lo=3 |
| 3  | 4  | 3   | 7 == 7    | return 3 |

3 iterations for n=5 (~log2(5)=2.3). Correct.

---

#### 3. The 4 binary-search "shapes" — WHEN each applies

##### 3.1 Vanilla: exact target → return index. *(above)*

##### 3.2 Lower bound / first true transition
*"Find the first index where a monotonic predicate becomes true"* — e.g. first occurrence of target, or first bad version.
```python
def firstBad(nums, pred):
    lo, hi = 0, len(nums)
    while lo < hi:
        mid = (lo + hi) // 2
        if pred(mid): hi = mid      # mid might be the first true -> keep it
        else:        lo = mid + 1   # mid is false -> exclude
    return lo    # == first index where pred true
```
**Why `hi=mid` not `hi=mid-1`:** mid itself could be the answer, so we must keep it in range. This variant returns the *transition point*.
- Use for: first occurrence, first bad version, kth in sorted matrix.

##### 3.3 Upper bound / last true
Mirror of above: `if pred(mid): lo = mid else: hi = mid-1`; returns `lo`. *(last true)*

##### 3.4 Search in rotated sorted array — the famous one
```python
def searchRotated(nums, target):
    lo, hi = 0, len(nums)-1
    while lo <= hi:
        mid = (lo+hi)//2
        if nums[mid] == target: return mid
        if nums[lo] <= nums[mid]:                # left part is sorted
            if nums[lo] <= target < nums[mid]: hi = mid-1
            else: lo = mid+1
        else:                                    # right part sorted
            if nums[mid] < target <= nums[hi]: lo = mid+1
            else: hi = mid-1
    return -1
```
**Why it still works:** the rotation leaves *one* half always fully sorted; decide at each step which half could contain target. Each step still halves → **O(log n)**.

---

#### 4. The superpower: binary search on the ANSWER

Not all binary searches search an *array*. Many search a **monotonic numeric predicate**:
> *"What is the minimum value X such that f(X) is true?"*

Classic: **Koko Eating Bananas**, **Capacity To Ship Packages**, **Split Array Largest Sum**, **find sqrt**.

```python
def minEatingSpeed(piles, h):
    lo, hi = 1, max(piles)
    def feasible(k):
        return sum((p + k - 1) // k for p in piles) <= h
    while lo < hi:
        mid = (lo + hi) // 2
        if feasible(mid): hi = mid        # mid works; try smaller
        else: lo = mid + 1
    return lo
```
- Search space = speeds [1..max]; predicate "finish in h hours" is monotonic (faster speed => fewer hours).
- Time: O(n log(max)) — each feasibility check is O(piles), log(max) iterations.

**Signal words for answer-search:** "minimum/maximum X such that", "capacity", "split into k", "ship within days", "sqrt".

---

#### 5. WHEN binary search is the right tool — signal table

| Signal | Shape | Complexity |
|--------|-------|-----------|
| "sorted array", "find target" | vanilla / lower bound | O(log n) |
| "first/last occurrence", "first true" | lower/upper bound | O(log n) |
| "rotated", "peak element", "find in mountain" | shape-aware | O(log n) |
| "minimum X such that … capacity/within time" | on the answer | O(n log R) |
| "k-th smallest in sorted matrix" | on the value | O(n log(hi-lo)) |
| "closest element in sorted array" | lower bound | O(log n) |

**Anti-signal:** unsorted, or non-monotonic predicate (then binary search is unsafe).

---

#### 6. Interview talk-track

> "Sorted array and a target — I use binary search because each comparison halves the candidate range: after k steps the range is n/2^k, so k = log2(n). I'll keep lo/hi pointers and test the middle. To avoid overflow I compute `mid = lo + (hi-lo)//2`. Let me dry-run on ..."

> *(answer-search)*: "The answer is a monotonic cap size, so I binary-search the answer: for a candidate speed I run a single-pass feasibility check. That's O(n) per check times O(log max) candidate guesses."

---

**Excalidraw:** [`../_DIAGRAMS/binary-search.excalidraw`](_DIAGRAMS/svg/binary-search.svg) · **Next:** [Backtracking — explore every possibility, with pruning](#sec-backtracking)
<div align="center"><img src="_DIAGRAMS/svg/binary-search.svg" alt="Binary search halves the search space" width="840"/><br/><em>Binary search halves the search space</em></div>

<a id="sec-backtracking"></a>
### 04 · Backtracking — explore every possibility, with pruning

> **"Generate all …" / "find every …"** — subset, permutation, combination, valid boards, paths — is ALWAYS backtracking. It's recursion plus **undo**: try a choice, recurse, then *remove* the choice so the next branch starts clean.

---

#### 1. INTUITION — it's DFS over a decision tree

The recursion tree IS the search space. At every node you have **choices**; each choice spawns a subtree.

```
Generate all subsets of {1,2,3}:
                       []
              /        |        \
           [1]        [2]        [3]
          /   \       /   \       \
      [1,2] [1,3] [2,3]  ...    [3,...]
      /
   [1,2,3]
8 subsets = 2^3   (each element: in or out — binary tree per position)
```

**The whole craft is two things:**
1. **Drawing the decision tree** before writing code (the interviewer literally wants to see you think this way).
2. **The base case** — when do we record/return? (list exhausted / combination complete / board full).

---

#### 2. THE UNIVERSAL BACKTRACKING TEMPLATE

```python
def backtrack(path, choices):
    if is_goal(path):                       # base case -> record
        res.append(path[:])                 # COPY! (path mutates)
        return
    for choice in choices:
        if valid(choice):
            make_choice(path, choice)       # choose
            backtrack(path, next_choices)   # explore
            undo_choice(path, choice)       # UNCHOOSE (critical!)
```

**The undo line is the reason it's called *backtracking*.** Without it, branches bleed into each other.

---

#### 3. The 4 canonical problems — same skeleton, different pruning

##### 3.1 Subsets `[1,2,3] -> [[],[1],[2],[3],[1,2],[1,3],[2,3],[1,2,3]]`
```python
def subsets(nums):
    res = []
    def dfs(i, path):
        res.append(path[:])                 # every path is a subset
        for j in range(i, len(nums)):
            path.append(nums[j])
            dfs(j + 1, path)                # only elements AFTER j
            path.pop()
    dfs(0, [])
    return res
```
- **Order/combos rule:** `for j in range(i,...)` disallows re-use and repeated combos.
- Complexity: **2^n subsets** → O(n·2^n) total work (each subset copied). *Derivation: 2^n leaves × n to copy.*

##### 3.2 Permutations `[1,2,3] -> all 6 orderings`
```python
def permute(nums):
    res = []
    def dfs(path):
        if len(path) == len(nums):
            res.append(path[:]); return
        for x in nums:
            if x in path: continue           # no repeats (bitmask/O(1) during builds)
            path.append(x); dfs(path); path.pop()
    dfs([])
    return res
```
- **Order/combos rule:** we use *all* elements each time → n belonging to each of n positions → **n! leaves**.

##### 3.3 Combinations `[1..4] choose 2 -> [[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]`
```python
def combine(n, k):
    res = []
    def dfs(start, path):
        if len(path) == k:
            res.append(path[:]); return
        for i in range(start, n + 1):
            path.append(i)
            dfs(i + 1, path)
            path.pop()
    dfs(1, [])
    return res
```

##### 3.4 N-Queens (the full backtracking classic)
Place queens so none attack. One queen per row; try each column; check danger; recurse; unplace.
```python
def solveNQueens(n):
    res = []
    board = [-1]*n                 # board[row] = col
    cols, diag1, diag2 = set(), set(), set()
    def dfs(row):
        if row == n:
            res.append(make_board(board)); return
        for c in range(n):
            if c in cols or (row - c) in diag1 or (row + c) in diag2:
                continue
            cols.add(c); diag1.add(row - c); diag2.add(row + c)
            board[row] = c
            dfs(row + 1)
            cols.discard(c); diag1.discard(row - c); diag2.discard(row + c)
    dfs(0)
    return res
```
- `row-c` and `row+c` identify both diagonals O(1) — no board scan.
- **Dry-run** for n=4 (first 2 rows):
  row0 → c=0 placed (cols{0}, d1{0}, d2{0})
  row1 → c=0 bad(col), c=1 bad(d1:1-1=0∈d1), c=2 ok
  → c=3 ... recurses, unsets etc. → eventually 2 solutions.

---

#### 3B. DRY RUN — "N-Queens (n=4)" step-by-step

Trace of the actual execution (columns checked, first solution found):

| row | try c | blocked by | action | state (cols, d1, d2) |
|-----|-------|-----------|--------|----------------------|
| 0 | 0 | — | place (0,0) | cols{0} d1{0} d2{0} |
| 1 | 0 | col 0 | skip | — |
| 1 | 1 | d1 (1-1=0 in d1) | skip | — |
| 1 | 2 | — | place (1,2) | cols{0,2} d1{0,-1} d2{0,3} |
| 2 | 0 | col 0 | skip | — |
| 2 | 1 | col 1? no — d2 (3) ok, d1(1) ok | place (2,1) | cols{0,2,1} d1{0,-1,1} d2{0,3,3=dup? no row2+c1=3 in d2} → **3 already in d2 → skip** |
| 2 | 2 | col 2 | skip | — |
| 2 | 3 | — | place (2,3) | cols{0,2,3} d1{0,-1,-1?} → row2-c3=-1 in d1 → **skip** |
| 2 | (none) | — | **backtrack** | undo (1,2) → cols{0} |
| 1 | 3 | — | place (1,3) | cols{0,3} d1{0,-2} d2{0,4} |
| 2 | 1 | — | place (2,1) | cols{0,3,1} d1{0,-2,1} d2{0,4,3} |
| 3 | 0 | col0 | skip | — |
| 3 | 1 | col1 | skip | — |
| 3 | 2 | d2(3+2=5? no; 3-2=1 in d1) | skip | — |
| 3 | 3 | col3 | skip | — |
| 3 | (none) | — | **backtrack** to row2 c loop | — |
| 2 | 2?? ... | eventually row2 c=2 works | place | ... |
| 3 | 0/1/2/3 | scan finds 3 free | place (3,0?? no col) ... finds (3,2) | complete! |

Final: n=4 produces **2 boards** (verified by the reference implementation in `_CODE/08-backtracking.py`).

**The lesson the trace teaches:** backtracking *un-places* every move (the undo), so the shared state never leaks between branches — that's what makes the recursion search correct despite the exponential tree.

---

#### 4. Complexity derivations (say these out loud)

| Problem | Branches | Leaves | Total |
|---------|----------|--------|-------|
| Subsets | n choices | 2^n | O(n·2^n) |
| Permutations | n·(n-1)·… | n! | O(n·n!) |
| Combinations C(n,k) | n choose k | C(n,k) | O(k·C(n,k)) |
| N-Queens | n columns/row | ~n!/… | O(n!) worst, heavily pruned |

> *Talk: "The recursion tree has 2^n leaves for subsets; each leaf copies a path of length up to n, so O(n·2^n) time and O(n) for the recursion call stack. Backtracking prunes many branches, but the worst case is still exponential."*

---

#### 5. WHEN to use backtracking + pruning tricks

| Signal | Backtracking? | Pruning that matters |
|--------|---------------|---------------------|
| "generate/all/return every" | yes | choose valid next values |
| "count/distinct arrangements" | yes | dedupe sorted neighbors |
| "N-Queens, Sudoku" | yes | row/col/diag sets O(1) |
| n ≤ ~20 (else exponential too big) | yes | branch-and-bound (prune partial sums) |
| "shortest/optimal (not enumerate)" | NO → BFS/DP. | Use BFS/Dijkstra instead |

**Dedup trick (Combination Sum II, Permutations II):** after sorting, skip `i > start and nums[i]==nums[i-1]` at the choice loop → skips duplicate branches.

---

#### 6. Common mistakes

| Mistake | Fix |
|---------|-----|
| Appending `path` instead of `path[:]` | copy — path keeps mutating |
| Forgetting `path.pop()` | branches contaminate each other |
| Re-selecting the same index in permutations | track used / i+1 in combos |
| No backtrack (DFS without undo) for "all paths" | that's fine only if each node starts fresh data |
| Infinite recursion (no base case trigger) | always define the stop: index==n / len==k / board full |

---

#### 7. Interview talk-track (full routine)

> "I'll model this as a decision tree: at each level I pick the next element from the remaining choices. The two rules are (1) a base case that records a valid state, and (2) an 'undo' after recursion so the path is shared safely. Complexity is exponential in the worst case — for subsets, 2^n states, each captured with a copy, so O(n·2^n) time and O(n) memory for the recursion stack. Let me draw the tree for [1,2,3]."

---

**Practice ladder:** Subsets, Subsets II, Permutations, Permutations II, Combination Sum (I/II), Letter Combinations, Generate Parentheses, N-Queens, Word Search, Word Search II (trie+backtrack).

---



<a id="sec-greedy"></a>
### 05 · Greedy Algorithms — local choice, global optimum

> Greedy = at every step make the **best immediate choice**, and hope it composes into the global optimum. It only works when the problem has the **greedy-choice property** (a local best leads to a global best) — knowing *when* it applies is the real skill.

---

#### 1. INTUITION — the greedy bet

```
Don't be greedy: consider ALL futures, pick the combo (DP/shortest-path)
Be greedy: pick the locally-best NOW, and PROVE nothing better is lost
```

Classic example — **coin change with denominations [25, 10, 5, 1]** (US coins): to make 36 cents, always take the largest coin ≤ remaining: 25, 10, 1 → 3 coins. Greedy works here because larger denominations are multiples of smaller ones.

BUT the **same problem fails with [1, 3, 4]** for change of 6: greedy picks 4 + 1 + 1 = 3 coins, but the optimum is 3 + 3 = 2 coins. **This single example is the difference between greedy and DP** — if greedy picks a denomination that blocks a better two-coin combo, greedy was wrong.

> **When greedy works:** the local decision *cannot* be part of a worse outcome. Interviewers ask "why would greedy give the optimal answer?" — answer with the greedy-choice / exchange argument, or switch to DP.

---

#### 2. How to recognize a greedy problem (signals)

| Signal | Greedy? |
|--------|---------|
| "choose intervals that don't overlap" | sort by end → always pick earliest-ending | 
| "maximum number of sessions/jobs" | earliest-finishing-first |
| "minimum number of platforms/rooms" | timeline sweep with sorting |
| "jump to reach the end — min jumps" | interval jump reach extension |
| "can you reach / max profit each step" | pure tracking (no future needed) |
| "candy / replish gas station" | local net balance + global proof |
| "Huffman / task scheduler / meetings" | priority + frequency greedy |
| "partition with smallest remaining capacity" | sort + two pointers greedy fills |
| Non-multiple coin change | **NOT greedy** → DP |

---

#### 3. The two proof mindsets (sound senior during interviews)

1. **Greedy-choice property:** at each step, an optimal solution contains the greedy choice. (So choosing it never hurts.)
2. **Exchange argument:** take an optimal solution; swap in your greedy choice; show the result is *no worse*, therefore an optimal solution exists containing the greedy choice.

**Example spoken (interval scheduling):**
> "Sort by end time and always pick the interval that finishes earliest. Take any optimal schedule; the earliest-finishing interval can replace its first interval without causing overlap — because it ends no later. So there's an optimal schedule containing the greedy first pick, and I can recurse on the rest. Hence greedy is optimal."

That exact reasoning — *exchange argument* — impresses interviewers.

---

#### 4. The classic greedy set (0 → optimal)

##### 4.1 Interval scheduling (maximum non-overlap)
```python
intervals.sort(key=lambda x: x[1])       # sort by END
count, last_end = 0, float('-inf')
for s, e in intervals:
    if s >= last_end:
        count += 1; last_end = e
return count
```
**O(n log n)** (sort dominates) + O(n) scan → O(n log n), O(1) space.

##### 4.2 Jump Game I & II
**I (can you reach the end?):**
```python
reach = 0
for i in range(len(nums)):
    if i > reach: return False
    reach = max(reach, i + nums[i])
return True
```
**II (minimum jumps):** keep `end` of current jump and `farthest`:
```python
jumps = farthest = end = 0
for i in range(len(nums)-1):
    farthest = max(farthest, i + nums[i])
    if i == end:
        jumps += 1
        end = farthest
return jumps
```
Complexities O(n), O(1). **Why greedy:** the future of a chosen jump only improves with `farthest`; no future state matters → local coverage max is safe.

**Dry run Jump Game II** `[2,3,1,1,4]`:
| i | nums[i] | farthest | i==end? | jumps | end |
|---|---------|----------|---------|-------|-----|
| 0 | 2 | 2 | yes(0) | 1 | 2 |
| 1 | 3 | 4 | no | 1 | 2 |
| 2 | 1 | 4 | yes(2) | 2 | 4 |
| 3 | 1 | 4 | no | 2 | 4 |
Return **2**.

##### 4.3 Gas Station
```python
def canCompleteCircuit(gas, cost):
    total = cur = start = 0
    for i in range(len(gas)):
        total += gas[i] - cost[i]
        cur += gas[i] - cost[i]
        if cur < 0:
            start = i + 1; cur = 0
    return start if total >= 0 else -1
```
**Why the `cur<0 → restart` is valid:** a station can't be reached from an earlier start if the deficit accumulates; since total ≥ 0 guarantees a solution exists, the post-failure start is it. O(n), O(1).

##### 4.4 Assign Cookies / maximum profit by deadline
Both sort one/both arrays and greedily match the smallest feasible. O(n log n).

---

#### 5. Complexity summary (derived)

| Problem | Time | Space | Derivation |
|---------|------|-------|-----------|
| Interval scheduling | O(n log n) | O(1) | sort + linear scan |
| Jump Game I/II | O(n) | O(1) | single pass, two vars |
| Gas Station | O(n) | O(1) | single pass |
| Task Scheduler | O(n) | O(26) | frequency + idle math |
| Huffman / K-merge | O(n log n) | O(n) | heap per step |

**Common theme:** greedy scans are almost always O(n) or O(n log n) (if sorting first). Say the sort line: *"Sorting by the right key first, then a linear pass — total O(n log n)."*

---

#### 6. Interview talk-track (greedy)

> "I'll sort intervals by end time and greedily pick the earliest-finishing one that doesn't overlap — because any optimal solution can be shown (by exchange) to contain my first pick, and the problem then recurses on the rest. So greedy is optimal here. That's O(n log n) for the sort plus O(n) for the scan."

> *(if asked "is greedy correct?")*: "Yes, because the greedy-choice property holds: picking the earliest finish never blocks an optimal schedule — I can prove it by swapping. If that property didn't hold, I'd reformulate as DP."

---



<a id="sec-dynamic-programming"></a>
### 06 · Dynamic Programming — the hard one, made mechanical

> DP is the #1 fear, the #1 Microsoft/Google differentiator, and the #1 topic where candidates "freeze." This module gives you a **fixed 4-step machine** that turns any DP problem into filling a table. Once you can do brute-force recursion, DP is just *"stop recomputing."*

---

#### 1. INTUITION — DP is recursion minus the waste

Start with brute-force recursion. DP answers one question: **"Do I recompute the same subproblem again and again?"** If yes → memoize (top-down) or fill a table (bottom-up).

```
Fibonacci brute:
        f(5)
       /    \
    f(4)   f(3)
   /  \    /  \
 f(3) f(2) f(2) f(1)     <- f(3), f(2) computed MULTIPLE times!
 f(2) f(1) ...
nodes ≈ 2^5   ->  exponential
```
Memoized: each `f(k)` computed once → **O(n)**.

**The essential intuition: DP works when the problem has overlapping subproblems + optimal substructure.**
- *Overlapping subproblems:* same smaller question recurs many times.
- *Optimal substructure:* the optimal answer contains optimal answers to subproblems.

---

#### 2. THE 4-STEP DP MACHINE (works on ~every problem)

```
Step 1  DEFINE:  what does dp[i] (or dp[i][j]) MEAN?  (the state)
Step 2  RECURSE: the transition — dp[i] = f(dp[smaller])
Step 3  BASE:    the smallest states' values
Step 4  ORDER:   how to fill (top-down memo OR bottom-up loop) + answer location
```

**Everything else is decoration.** State on the board exactly these four sentences before coding — interviewers *love* this.

---

#### 3. WORKED EXAMPLE 1 — Climbing Stairs (1D)

**Step 1 (define):** `dp[i]` = number of ways to reach step i.
**Step 2 (recurse):** ways to reach i = ways from i-1 (one step) + ways from i-2 (two steps) → `dp[i] = dp[i-1] + dp[i-2]`.
**Step 3 (base):** `dp[0]=1, dp[1]=1`.
**Step 4 (order):** iterate i=2..n ascending.

```python
def climbStairs(n):
    a, b = 1, 1                # dp[0], dp[1]
    for _ in range(2, n + 1):
        a, b = b, a + b
    return b
```
Dry run `n=4`:
| i | dp[i] (a→old, b→new) |
|---|----------------------|
| 2 | a=1,b=2 |
| 3 | a=2,b=3 |
| 4 | a=3,b=5 |
Answer **5** (1+1+1+1, 1+1+2, 1+2+1, 2+1+1, 2+2). Time O(n), space **O(1)** (dropped the table).

> **Space trick the interviewer wants to hear:** *"I only need the last two values, so I use two variables instead of an array: O(n) time, O(1) space."*

---

#### 4. WORKED EXAMPLE 2 — House Robber (decision DP)

**Step 1:** `dp[i]` = max money robbing houses `0..i`.
**Step 2:** at house i, either rob it (`nums[i] + dp[i-2]`) or skip it (`dp[i-1]`) → `dp[i] = max(nums[i]+dp[i-2], dp[i-1])`.
**Step 3 (base):** `dp[0]=nums[0]`, `dp[1]=max(nums[0],nums[1])`.
**Step 4:** ascending, answer = dp[n-1].

```python
def rob(nums):
    prev2, prev1 = 0, 0
    for x in nums:
        cur = max(prev1, prev2 + x)
        prev2, prev1 = prev1, cur
    return prev1
```
Dry run `[2,7,9,3,1]`:
| x | prev2 | prev1 | cur = max(prev1, prev2+x) |
|---|-------|-------|---------------------------|
| 2 | 0 | 0 | 2 |
| 7 | 0 | 2 | max(2, 0+7)=7 |
| 9 | 2 | 7 | max(7, 2+9)=11 |
| 3 | 7 | 11 | max(11, 7+3)=11 |
| 1 | 11 | 11 | max(11, 11+1)=12 |
Answer **12** (houses 7+3+1? no — 2+9+1=12). O(n), O(1).

---

#### 5. THE BIG THREE FAMILIES (know the recurrence by heart — not the code)

##### 5.1 Knapsack (0/1)
- State: `dp[i][w]` = max value using first i items and capacity w.
- Recurse: `dp[i][w] = max(dp[i-1][w], dp[i-1][w - weight[i]] + value[i])` (skip or take).
- Answer: `dp[n][W]`. Time O(nW).
- **Subset Sum** is the same with values = weights and target value → boolean table.

##### 5.2 Longest Common Subsequence
- State: `dp[i][j]` = LCS length of `s[:i], t[:j]`.
- Recurse: if `s[i-1]==t[j-1]`: `1 + dp[i-1][j-1]`; else `max(dp[i-1][j], dp[i][j-1])`.
- Answer `dp[m][n]`. Time O(mn).

##### 5.3 Edit Distance
- State: `dp[i][j]` = min edits to convert `word1[:i]` to `word2[:j]`.
- Recurse: if equal chars → `dp[i-1][j-1]`; else `1 + min(insert(dp[i][j-1]), delete(dp[i-1][j]), replace(dp[i-1][j-1]))`.
- Answer `dp[m][n]`. Time O(mn).

##### 5.4 Longest Increasing Subsequence (two flavors)
- O(n²) DP: `dp[i] = 1 + max(dp[j]) for j<i with nums[j]<nums[i]`.
- O(n log n) greedy + binary search: patience sorting — keep `tails` array; binary search for insertion point. **(The upgrade they ask for.)**

---

#### 6. MEMOIZATION vs TABULATION — when to use which

| | Memoization (top-down) | Tabulation (bottom-up) |
|--|------------------------|------------------------|
| Code style | recursive + dict cache | loop + table/array |
| Reads like | the recurrence (natural) | may skip unreachable states |
| Space | call stack + cache | table (sometimes no stack) |
| Better when | unclear order, sparse states, complex recurrence | guaranteed full table, want O(1)-ish space |

**The 3-pass drill the recruiter loves to hear:**
> *"I'll go brute-force recursion → memoized (top-down) → tabulated (bottom-up, space-optimized). The memo version is O(n) after the exponential; the tabulated version avoids the call stack, and I can often drop the table to two rows or two variables."*

---

#### 7. 0 → OPTIMAL: Coin Change (complete proof ladder)

**Problem:** min coins to make amount `amount`, infinite coins.

- **v0 Greedy — WRONG** for [1,3,4] amount 6 (picks 4+1+1, optimum 3+3). *Say this explicitly — it's the moment you prove you know *when* DP is needed.*
- **v1 Brute recursion:** `minCoins(a) = 1 + min(minCoins(a - c))` for each coin c. *Derivation: recursion tree is exponential; branches = #coins, depth = amount/coin → O(#coins^amount).*
- **v2 Memoize:** cache per `a`. **O(amount × #coins)** states; each state O(#coins) → **O(amount·coins)** time, O(amount) space.
- **v3 Tabulated (bottom-up):**
```python
def coinChange(coins, amount):
    dp = [float('inf')] * (amount + 1)
    dp[0] = 0
    for a in range(1, amount + 1):
        for c in coins:
            if a >= c:
                dp[a] = min(dp[a], dp[a - c] + 1)
    return dp[amount] if dp[amount] != float('inf') else -1
```
Dry run `coins=[1,2,5], amount=11`:
| a | dp[a] (from smaller dp) |
|---|------------------------|
| 0 | 0 |
| 1 | dp[0]+1=1 |
| 2 | dp[1]+1=2, dp[0]+1=1 → 1 |
| 3 | dp[2]+1=2, dp[1]+1=2 → 2 |
| ... | ... |
| 11 | dp[10]+1=3, dp[9]+1=4? → **3** (5+5+1) |
Answer **3**. Time O(amount·coins), space O(amount).

---

#### 8. DP problem recognition cheat-sheet

| Problem words | Family |
|---------------|--------|
| "min/max cost/ways/profit to ..." | DP (optimization/count) |
| "number of ways" | combinatorics DP |
| "subsequence/subarray longest" | LIS / LCS / substring variants |
| "knapsack/budget/at most W" | knapsack family |
| "partition/paint/edit/coin" | DP with dimensions |
| "choose/not choose" | 0/1 decision DP (rob house, buy stock) |
| "grid/matrix path" | 2D DP on coordinates |
| "coin/denominations", "subsets sum" | bounded/unbounded knapsack |

**Anti-signal — skip DP unless:** there are overlapping subproblems. For pure "all paths count" BFS may be simpler. For "one optimal route," greedy may suffice.

---

#### 9. Interview talk-track (DP full)

> "I'll use DP. First define state: dp[i] is the minimum coins for amount i. Transition: to make amount i, pick a last coin c, so dp[i] = min over c of (dp[i-c]+1). Base: dp[0]=0. Order: ascending amount, because dp[i-c] references smaller amounts. That's O(amount·coins) time and O(amount) space. I could also memoize top-down — same complexity. Let me dry-run 9 with coins [2,5]: dp[9]=dp[7]+1=... 9=5+2+2 → 3."

---

**Excalidraw:** [`../_DIAGRAMS/dp-grid.excalidraw`](_DIAGRAMS/svg/dp-grid.svg) · **Next:** [Graph Algorithms — BFS/DFS, Dijkstra, Topological Sort, MST](#sec-graph-algorithms)
<div align="center"><img src="_DIAGRAMS/svg/dp-grid.svg" alt="Dynamic programming table for minimum path sum" width="840"/><br/><em>Dynamic programming table for minimum path sum</em></div>

<a id="sec-graph-algorithms"></a>
### 07 · Graph Algorithms — BFS/DFS, Dijkstra, Topological Sort, MST

> The algorithms you run **on** graphs. The data-structure module (`_DATA-STRUCTURES/08-graphs.md`) teaches modeling; this one teaches the four workhorses and their complexity derivations. Google's on-sites are basically "model it, then run the right algorithm."

---

#### 1. The four workhorses (when + complexity)

| Algorithm | Use | Time | Space |
|-----------|-----|------|-------|
| **BFS** | shortest path (unweighted), level order | O(V+E) | O(V) queue |
| **DFS** | reachability, components, cycles, all paths | O(V+E) | O(V) stack/recursion |
| **Topological Sort** (Kahn) | ordering dependencies | O(V+E) | O(V) |
| **Dijkstra** | shortest path (weighted, non-negative) | O(E log V) | O(V) |

> **The universal O(V+E) derivation (memorize the sentence):**
> *"Each vertex is visited once — V visits. Each visit touches its neighbors, and the sum of all degrees is 2E for undirected graphs — so total work is O(V+E)."*

---

#### 2. BFS — shortest path and its proof

```python
from collections import deque
def bfs(start, graph):
    dist = {start: 0}
    q = deque([start])
    while q:
        u = q.popleft()
        for v in graph.get(u, []):
            if v not in dist:
                dist[v] = dist[u] + 1
                q.append(v)
    return dist
```
**Why BFS gives shortest path in unweighted graphs:** nodes enter the queue in non-decreasing distance order. When we first *discover* a node it is at the minimum possible distance — because anything longer would already have been discovered via a shorter route. *(This is the invariant to state.)*

**Dry run** `graph={0:[1,2],1:[3],2:[3],3:[]}, start=0`:
| pop | neighbors | dist added |
|-----|-----------|-----------|
| 0   | 1→d1, 2→d1 | {0:0,1:1,2:1} |
| 1   | 3→d2 | {3:2} |
| 2   | 3 (already) | — |
| 3   | — | done |

---

#### 3. DFS — reachability, components, cycles

**Recursive (recursion = trust the tree):**
```python
def dfs(u, graph, seen):
    seen.add(u)
    for v in graph.get(u, []):
        if v not in seen:
            dfs(v, graph, seen)
```
- **For cycle detection in directed graph:** keep a `visiting` (gray) stack — if you hit a node that's currently on the recursion path → back edge → cycle. O(V+E).
- **Grid components (Number of Islands)** — DFS over cells with a "sink" trick. (See data-structure module.)

**Iterative DFS (avoid stack overflow for deep graphs):**
```python
def dfs_iter(start, graph):
    seen, st = set(), [start]
    while st:
        u = st.pop()
        if u in seen: continue
        seen.add(u)
        for v in graph.get(u, []):
            if v not in seen: st.append(v)
    return seen
```

---

#### 4. Topological Sort via Kahn (BFS on in-degrees)

**Use when:** "finish all courses / order of tasks / dependency chains."

```python
from collections import deque
def topoSort(numCourses, prerequisites):
    indeg = [0]*numCourses
    adj = [[] for _ in range(numCourses)]
    for a, b in prerequisites:
        adj[b].append(a); indeg[a] += 1
    q = deque([i for i in range(numCourses) if indeg[i] == 0])
    order = []
    while q:
        u = q.popleft(); order.append(u)
        for v in adj[u]:
            indeg[v] -= 1
            if indeg[v] == 0: q.append(v)
    if len(order) != numCourses: return []   # cycle!
    return order
```
**Complexity O(V+E):** each vertex enqueued once when its indegree hits 0, each edge processed once when relaxing neighbors.
**Cycle detection added:** if `len(order) < V`, a cycle exists (nodes never reach indegree 0).

---

#### 5. Dijkstra — the weighted shortest path (with the proof of greediness)

```python
import heapq
def dijkstra(adj, src):
    dist = [float('inf')]*len(adj); dist[src] = 0
    pq = [(0, src)]
    while pq:
        d, u = heapq.heappop(pq)
        if d > dist[u]: continue                 # stale entry
        for v, w in adj[u]:
            nd = d + w
            if nd < dist[v]:
                dist[v] = nd
                heapq.heappush(pq, (nd, v))
    return dist
```
**Dry run** on
```
0 --1-- 1
|       |
4       2
|       |
2 ---1-- 3
edges: 0-1:1, 0-2:4, 1-3:2, 2-3:1
```
| step | pq            | dist        |
|------|---------------|-------------|
| 0    | (0,0)         | 0:0,1:∞,2:∞,3:∞ |
| pop 0 | (1,1),(4,2) | dist[1]=1, dist[2]=4 |
| pop 1 | (3,3),(4,2) | dist[3]=3 |
| pop 3 | (4,2)        | skip (3>1 for 1? no fresh) |
| pop 2 | try 3 via 2: 4+1=5 >3 skip | final: 0,1,4,3 |

**Why we can finalize a popped node (the greedy proof):** when `(du, u)` is popped it's the smallest key in the heap, and all edge weights are non-negative, so any alternative path to `u` is ≥ `du`. Therefore dist[u] is final at pop time. **→ O(E log V)** (each edge may push once).

**When NOT Dijkstra:** negative weights (needs Bellman-Ford O(VE)), or all edges weight 1 (BFS is O(V+E) — faster).

---

#### 6. Minimum Spanning Tree (the rarer endpoint)

Two algorithms, one use-case ("connect everything with min total weight"):

1. **Prim:** start from a node, repeatedly add the cheapest edge into the tree from unvisited nodes. O(E log V) with heap.
2. **Kruskal:** sort all edges by weight; union-find to add only edges that don't create cycles, until V-1 edges. Complexity **O(E log E)** (dominated by the sort). The union-find ops are near-O(1).

**Interview note:** MST is asked less often; if they ask, name both and give the sort bound. *"Kruskal sorts edges — O(E log E) — then union-find keeps it near-linear for the rest."*

---

#### 7. The "which algorithm" final decision table

```
Line 1:  unweighted, shortest path?        -> BFS (O(V+E))
Line 2:  weighted non-negative, shortest?  -> Dijkstra (O(E log V))
Line 3:  ordering / prerequisites?         -> Topological sort (Kahn)
Line 4:  connectivity / components?        -> DFS / BFS / Union-Find
Line 5:  negative weights?                 -> Bellman-Ford (O(VE))
Line 6:  MST?                              -> Kruskal / Prim
Line 7:  all paths / permutations?         -> DFS + backtrack
```

---

#### 8. Interview talk-track (weighted shortest path)

> "I'll model cities as nodes and roads as weighted edges, then run Dijkstra from the source. The heap holds tentative distances; every pop is final because weights are non-negative, and each edge relaxes at most once — giving O(E log V). Let me dry-run on this small graph."

---



<a id="sec-sorting-searching"></a>
### 08 · Sorting & Searching — know the big six, and their derivations

> Sorting is the free power-up: *"sort first, then scan."* You must know Merge Sort and Quick Sort *by hand* (interviewers ask for both, recursively and iteratively), plus when counting sort applies. Searching = binary search (already covered) + hashing (covered).

---

#### 1. The sorting family — complexity and when each wins

| Sort | Best | Average | Worst | Space | Stable | When |
|------|------|---------|-------|-------|--------|------|
| Bubble/Insertion/Selection | O(n) | O(n²) | O(n²) | O(1) | In/Select: no/yes | tiny arrays, nearly-sorted (Insertion), teaching |
| **Merge sort** | O(n log n) | O(n log n) | O(n log n) | O(n) | yes | stable need, guaranteed n log n |
| **Quick sort** | O(n log n) | O(n log n) | O(n²) | O(log n) | no | average speed, in-place, order-statistics |
| **Heap sort** | O(n log n) | O(n log n) | O(n log n) | O(1) | no | guaranteed n log n without extra memory |
| Counting/Radix/Bucket | O(n+k) | O(n+k) | O(n+k) | O(k) | vary | **k small bounded values** (interview gold for strings/digits) |

**The rules of thumb:**
- Need stable? → Merge.
- Sorted nearly already? → Insertion (O(n)).
- Small fixed range? → Counting (O(n+k)).
- General purpose in standard lib → introsort/timsort (hybrid) — mention it.

---

#### 2. Merge Sort — full dry run + complexity proof

**Idea:** split in half, sort each half, merge. `T(n) = 2T(n/2) + O(n)`.

```
[5,2,4,6,1,3]
split -> [5,2,4] [6,1,3]
split -> [5][2,4] [6][1,3]
split -> [5][2][4][6][1][3]
merge -> [2,5] [4] ... -> [2,4,5] [1,3,6]
merge -> [1,2,3,4,5,6]
```

```python
def merge_sort(arr):
    if len(arr) <= 1: return arr
    mid = len(arr)//2
    L, R = merge_sort(arr[:mid]), merge_sort(arr[mid:])
    i = j = 0; out = []
    while i < len(L) and j < len(R):
        if L[i] <= R[j]: out.append(L[i]); i += 1
        else:            out.append(R[j]); j += 1
    out += L[i:] + R[j:]
    return out
```
**Dry run merge of `[2,5]` and `[1,3,6]`:**
| i | j | compare | out |
|---|----|---------|-----|
| 2 | 1 | 1 ≤? no → out=[1] | [1] |
| 2 | 3 | 2 ≤3 → [1,2] | [1,2] |
| 5 | 3 | 5≤3? no → [1,2,3] | [1,2,3] |
| 5 | 6 | 5≤6 → [1,2,3,5] | [1,2,3,5] |
| done | 6 | append → [1,2,3,5,6] | done |

**Complexity derivation (the interview moment):**
> *"Recurrence T(n) = 2T(n/2) + O(n). Each level of the recursion tree costs O(n) total across all merges, and there are log₂(n) levels because we keep halving — so total O(n log n). Space O(n) for the merge buffers, or O(n) for slicing."*

---

#### 3. Quick Sort — pivot, partition, and the worst case

```python
def quicksort(arr, lo, hi):
    if lo >= hi: return
    p = partition(arr, lo, hi)
    quicksort(arr, lo, p-1)
    quicksort(arr, p+1, hi)

def partition(arr, lo, hi):
    pivot = arr[hi]
    i = lo
    for j in range(lo, hi):
        if arr[j] <= pivot:
            arr[i], arr[j] = arr[j], arr[i]
            i += 1
    arr[i], arr[hi] = arr[hi], arr[i]
    return i
```
**Dry run partition** `[3,7,8,5,2,1,9,4]` pivot=4 (last):
| j | arr[j] | action (swap with i then i++) |
|---|--------|-------------------------------|
| 0 | 3 ≤4 | swap(3,3), i=1 |
| 1 | 7 >4 | skip |
| 2 | 8 >4 | skip |
| 3 | 5 >4 | skip |
| 4 | 2 ≤4 | swap(7,2) → [3,2,8,5,7,1,9,4], i=2 |
| 5 | 1 ≤4 | swap(8,1) → [3,2,1,5,7,8,9,4], i=3 |
| 6 | 9 >4 | skip |
| final | swap arr[3],arr[7] → [3,2,1,4,7,8,9,5], return 3 |

**Complexity:** *"Average O(n log n) — balanced partitions roughly halve each time. Worst O(n²) when the pivot is always the min or max — e.g., already-sorted input with the last element as pivot. Randomized pivot avoids that in expectation. Partition itself is O(n); in-place so O(log n) stack."*

**Linked same idea to interviews:** QuickSelect (see `_DATA-STRUCTURES/06-heaps` Kth) is quicksort's cousin.

---

#### 4. Count sort — the O(n+k) that surprises everyone

**Use when values are small integers (0..k-1) and you need linear sorting.**
```python
def counting_sort(arr, k):
    cnt = [0]*k
    for x in arr: cnt[x] += 1
    # prefix index positions, then place
    out = []
    for v in range(k):
        out += [v]*cnt[v]
    return out
```
**Complexity O(n+k)** — two passes over n and one pass over k. **Space O(k).**
*Talk: "Because the value range k is tiny, I can index arrays directly — linear time — instead of n log n comparisons."*

**Interview use case:** sort characters, by frequency, bucket problems, Top-K with small domains.

---

#### 5. Searching quick recap (link in)

| Search | Data | Complexity |
|--------|------|-----------|
| Linear | unsorted array | O(n) |
| Binary | sorted array | O(log n) |
| Hash lookup | hash map | O(1) avg |
| BST search | balanced tree | O(log n) |
| Interpolation | uniformly-distributed sorted | avg O(log log n) (rare) |

**The two-line principle:** *unsorted → hash or sort-then-scan; sorted → binary search; small domain → counting.*

---

#### 6. Interview talk-track (sorting question)

> *"Let me sort first: merge sort gives guaranteed O(n log n) with O(n) space; quick sort is average O(n log n), in-place, but worst-case O(n²) so I'd randomize the pivot. After sorting, the scan is linear — total O(n log n). If values fit a small range I can beat than with counting sort at O(n+k)."*

---



<a id="sec-bit-manipulation"></a>
### 09 · Bit Manipulation — the elegant ~15 problems

> Bit manipulation problems are small in number but high-impact. They are pure pattern-matching: XOR toggles, `&1` parity, `lowbit` to isolate the last set bit, shifts to multiply/divide. Once you internalize the 5 core tricks, the set of known problems becomes trivial.

---

#### 1. INTUITION — numbers are binaries

```
5  = 0b101        -5 = two's complement of 5
bit 	1  0  1
           ^  23 (2), 22 (4), 21 (2), 20 (1) weights
```

| Trick | Expression | Use |
|-------|-----------|-----|
| Check i-th bit | `(x >> i) & 1` | read bit |
| Set i-th bit | `x |= 1 << i` | set |
| Clear i-th bit | `x &= ~(1 << i)` | unset |
| Toggle i-th bit | `x ^= 1 << i` | flip |
| Last set bit (lowbit) | `x & -x` | isolate |
| XOR same values cancels | `x ^ x == 0` | find the odd one out |
| Parity | `x & 1` | odd/even |
| Is power of 2 | `x > 0 and (x & (x-1)) == 0` | only one bit set |
| Multiply/divide by 2 | `x << 1` / `x >> 1` | fast scaling |
| Count set bits | `bin(x).count('1')` or `x & (x-1)` loop | popcount |

---

#### 2. THE MAGIC PROPERTIES (with proofs)

##### XOR as cancellation
`a XOR a = 0`, `a XOR 0 = a`, commutative. So XOR-ing an array where every number appears **twice** except one cancels all pairs => result is the unique number.

**Single Number:**
```python
def singleNumber(nums):
    res = 0
    for x in nums: res ^= x
    return res
```
Dry run `[4,1,2,1,2]`: 
- start 0 ^4=4 ^1=5 ^2=7 ^1=6 ^2=4 → **4** ✓ (pairs canceled)
- **O(n)** time, **O(1)** space — the "beat the hash map" answer.

##### Power of two
A power of two has exactly one `1` bit; `x-1` flips all lower bits. So `x & (x-1)` clears the lowest set bit → zero means single bit → power of two.

##### lowbit `x & -x`
`-x = ~x + 1` (two's complement). This isolates the *lowest* set bit — used in Fenwick trees, subsets by bitmask, and "divide and conquer on bits" problems.

---

#### 3. THE FAMILY OF 15 CLASSIC PROBLEMS

| # | Problem | Trick |
|---|---------|-------|
| 1 | Single Number | XOR |
| 2 | Single Number II (appears 3x) | bit-by-bit count %3 |
| 3 | Counting Bits | `dp[i] = dp[i>>1] + (i&1)` |
| 4 | Power of Two | `x & (x-1)==0` |
| 5 | Reverse Bits | iterate 32 bits, shift-accumulate |
| 6 | Number of 1 Bits | `x &= x-1` loop count |
| 7 | Bitwise AND of Range | clear trailing bits until equal |
| 8 | Missing Number | XOR with indices (cancel pairs) |
| 9 | Sum of Two Integers (no +/-) | carry via `&`, sum via `^` loop |
| 10 | Maximum XOR of Two Numbers | trie over bits (also trie module) |
| 11 | Subsets via bitmask | `for mask in 0..2^n-1` build set |
| 12 | Hamming Distance | popcount of `x^y` |
| 13 | Divide Two Integers (no /) | doubling via shifts |
| 14 | Count Different Bits in Pairs | bit-pair frequency math |
| 15 | Gray code | `i ^ (i>>1)` |

---

#### 4. 0 → OPTIMAL: "Counting Bits" (bit-DP — bridge into DP)

**Problem:** for each i in 0..n, count 1-bits.

**v0 Per number popcount:** `bin(i).count('1')` → O(n log n) (each number has log n bits).

**v1 Optimal O(n):** integer i's bits = `i>>1` (all bits shifted down) plus the new last bit.
```python
def countBits(n):
    dp = [0]*(n+1)
    for i in range(1, n+1):
        dp[i] = dp[i >> 1] + (i & 1)
    return dp
```
Dry run `n=5`:
| i | i>>1 | dp[i>>1] | i&1 | dp[i] |
|---|------|----------|-----|-------|
| 1 | 0 | 0 | 1 | 1 |
| 2 | 1 | 1 | 0 | 1 |
| 3 | 1 | 1 | 1 | 2 |
| 4 | 2 | 1 | 0 | 1 |
| 5 | 2 | 1 | 1 | 2 |
Result `[0,1,1,2,1,2]` ✓. **O(n) time, O(n) space.** *Derivation: shifting right by 1 reduces the problem to a smaller already-computed index — this is top-down DP structure at the bit level.*

---

#### 5. WHEN bit manipulation is the "aha" — signals

| Signal | Bit move |
|--------|----------|
| "pair everything, one unpaired" | XOR |
| "only appear once/odd count" | XOR / bit counting |
| "power of 2 (no loop/rec)" | `x&(x-1)` |
| "flip/set/clear a specific bit" | masks |
| "subsets", "combinations small n" | bitmask iteration |
| "no division/multiplication" | shift-based doubling |
| "max XOR", "unique number among many" | trie over bits |
| "consecutive numbers 0..n missing one" | XOR with index |

**Anti-signal:** For strings/non-integers or when n big, bit masks blow up (2^n states) — use hashing/backtracking instead.

---

#### 6. Interview talk-track

> "Numbers are binary so I look for a bit-level invariant. Since XOR cancels pairs (a^a=0), XORing the whole array leaves the only unpaired element. That's O(n) time and O(1) extra space — better than the hash-map version."

---



<a id="sec-math-tricks"></a>
### 10 · Math Tricks — GCD, primes, modular arithmetic for interviews

> Most "math" coding questions are thin disguises for: GCD, prime sieving, modular exponentiation, factorials, and pigeonhole/counting. Learn the five tools below and the rest of the family becomes recognizable.

---

#### 1. GCD via Euclid — O(log min(a,b))

```python
def gcd(a, b):
    while b:
        a, b = b, a % b
    return a
```
**Complexity O(log(min(a,b)))** — each step shrinks one operand by at least ~half-like factor (Euclid's lemma). *Derivation talk: "Each iteration replaces (a,b) with (b, a mod b), which is strictly smaller; the number of steps is bounded by log of the smaller number."*

**Uses:** GCD of array, simplify fractions, "pairs whose sum divisible", water-jug problems.

---

#### 2. Primes — Sieve of Eratosthenes O(n log log n)

```python
def sieve(n):
    is_prime = [True]*(n+1)
    is_prime[0] = is_prime[1] = False
    for i in range(2, int(n**0.5)+1):
        if is_prime[i]:
            for j in range(i*i, n+1, i):
                is_prime[j] = False
    return [i for i in range(n+1) if is_prime[i]]
```
**Why O(n log log n):** for each prime p, we mark multiples starting at p² — work ≈ n/2 + n/3 + n/5 + … = n × (sum of reciprocals of primes) = n log log n. **Space O(n).**
*The classic interview ask — "count primes below n" — answer the sieve and its complexity correctly; it separates candidates.*

---

#### 3. Modular exponentiation — O(log n)

```python
def mypow(a, b, mod):
    res = 1
    while b:
        if b & 1: res = res * a % mod
        a = a * a % mod
        b >>= 1
    return res
```
**Why O(log n):** b halves each step (b >>= 1). Powers double each iteration (`a = a²`). **The dry run** `a=2,b=10,mod=1000`:
| b | a (squared) | res |
|---|-------------|-----|
| 10 (even, skip) | 4 | 1 |
| 5 (odd) res=4 | 16 | 4 |
| 2 (even) res=4 | 256 | 4 |
| 1 (odd) res=4*256=1024 mod 1000=24 | — | 24 |
Result **24** ✓ (2^10=1024). O(log n) time, O(1) space.

**Uses:** pow modulo for crypto-style, "k-th power last digit", p001-style math problems.

---

#### 4. Counting / combinatorics primitives

- **nCr** — Pascal's rule `C(n,k) = C(n-1,k-1) + C(n-1,k)` computed by DP table O(nk).
- **Factorials mod p** — precompute `fact[i] = fact[i-1]*i % p`, then inverse (Fermat) — advanced, rarely needed.
- **Pairs/triplets counting** — frequency arrays and products: e.g., "number of pairs summing to X" (hash). 
- **Pigeonhole** — if you have n+1 items in n boxes, one box has ≥2: used in "cycle detection" justification (Floyd's) and "contain duplicates" math.

---

#### 5. Other recurring math problems + quick instincts

| Problem | Tool | Why that tool |
|---------|------|--------------|
| Ugly Number, Nth Ugly | DP with pointers | counting sequence |
| Factorial trailing zeroes | count factors of 5 | each 5×2 → one trailing zero |
| Happy Number | hash set / Floyd | cycle detection on squared digits |
| Integer to Roman | greedy table | descending division |
| Reverse Integer | mod/div 10 with overflow guard | digit extraction |
| Missing Number | XOR / sum formula | n(n+1)/2 |
| Find Majority Element | Boyer-Moore O(n) O(1) | candidate + counter |
| Rectangle/area geometry | math formulas | coordinate geometry |

---

#### 6. Interview talk-track (math)

> *"Euclid's algorithm: repeatedly (a,b) → (b, a mod b); each step is log-shrinking, so O(log n). For primes I'll use the sieve — for each prime p, mark multiples from p², giving O(n log log n) total and O(n) memory. Modular exponentiation doubles the base and halves the power every step, so it's O(log n)."*

---

**Practice:** question-bank math section · **Next:** [Problem-Solving Framework (S.H.A.R.P.) — never go blank again](#sec-problem-solving-framework)


## Phase 5 · The Interview

<a id="phase-5--the-interview"></a>
<a id="sec-how-to-answer"></a>
### 01 · How to Answer — talk-track, structure, STAR, and the closing pitch

> This module is the "how to answer to the interviewer" deliverable. It gives the exact 5-minute routine for a coding round, the STAR formula for behavioral rounds, and the 2-minute closing pitch. Combine with the S.H.A.R.P. framework from `_THINKING/01`.

---

#### Part 1 · The interviewer is scoring 4 axes (memorize this)

| Axis | Weight | What they're watching |
|------|--------|-----------------------|
| **Approach** | high | Do you derive (brute → optimal), not recite? |
| **Communication** | high | Are you talking out loud, structuring the reasoning? |
| **Coding correctness** | high | Correct + clean + handled edge cases |
| **Complexity analysis** | medium-high | Can you derive time/space with a "why"? |

Speak to all four and you score all four.

---

#### Part 2 · The exact 45-minute coding interview routine

```
0:00-0:02  Clarify the problem (S.H.A.R.P. S)
0:02-0:05  Solve by hand on examples (H)
0:05-0:10  Propose brute force + complexity (A + R)
0:10-0:15  Propose optimal + WHY removes the waste (P)
0:15-0:30  Write clean code (name things, no magic numbers)
0:30-0:35  Dry run on your examples with a trace table (T)
0:35-0:40  Edge cases + iterate if they push you
0:40-0:45  Recap + clean complexity summary
```

**Golden rule: never start coding before the optimal approach is agreed with the interviewer.** Say *"Shall I code this up?"* — it signals collaboration, not lone-wolf behavior.

---

#### Part 3 · The talk-track formula (every coding answer)

Fill this template — it works for every problem:

```
1. RESTATE:    "Let me make sure I understand — I need to ... "
2. COMPLEXITY: "The naive brute force does X, so it's O(___)."
3. BOTTLENECK: "The waste is that it re-does ___."
4. OPTIMAL:    "If I ___ (pattern name), that ___, so it's O(___)."
5. DRY RUN:    "Let me trace [example] → ... it gives ___."
6. WRAP UP:    "So final complexity is O(___) time, O(___) space. 
                And I tested the empty case/all-equal case."
```

**A complete 30-second answer (Two Sum):**
> "Restating — return indices of two numbers summing to target. Naive is O(n²) over pairs. The waste is re-scanning for a complement each time; if I keep a hash map of seen values, complement lookup is O(1), so it's O(n) time, O(n) space. Dry run: with [2,7,11,15] and target 9 ... we find 2, answer [0,1]. Edge: empty array → loop exits, returns nothing."

---

#### Part 4 · When the interviewer gives a hint — respond like this

| They say | You say (structure) |
|----------|---------------------|
| "Is there a way to avoid the inner loop?" | "Right — the inner scan is redundant. What if we keep a running window…" |
| "What if the data were sorted?" | "Then I could use binary search / two pointers to narrow the space…" |
| "Can you do it with O(1) space?" | "I can reuse the input array in place instead of copying with a paired overwrite." |
| "What's the complexity again?" | Derive out loud, don't just restate: "each element touches ... , so O(...)." |

**Rule: hints are not failures.** Treat any hint as an invitation to think aloud faster. Never say "oh I knew that" or get defensive.

---

#### Part 5 · STAR for behavioral rounds (the answer format)

**STAR** = Situation → Task → Action → Result. Every behavioral answer follows it:

> "When I led the NYC taxi pipeline (Situation), my task was to process 3M trips daily under budget (Task). I built an Airflow+dbt pipeline with incremental loads and a DuckDB fallback (Action), cutting runtime 60% and staying within compute budget (Result). I'd reuse the same 'incremental over full' thinking here."

**Company-value tint:** Amazon LPs → "Customer Obsession", Google → "Impact/Scalability", Meta → "Move Fast", Microsoft → "Growth/collaboration". Match the story angle to the company. Full LP library: `05-behavioral.md`.

**The formula for one behavior:**
```
STAR + Data (the number) + Lesson (the "so I now think X")
```

---

#### Part 6 · The closing pitch (last 2 minutes)

The exact "5 questions to ask" openings that score:

1. **Role-research:** "What does success look like for this role in the first 6 months?"
2. **Team-growth:** "What's the team's roadmap this year, and where would this position push hardest?"
3. **Engineering-culture:** "How do you balance shipping speed with designing for scale here?"
4. **Personal-fit:** "What would you want a new teammate to bring that's hard to find?"
5. **Feedback-window:** "What's one thing I could strengthen if I were to reapply?"

Avoid: salary first, "did I pass?", yes/no questions, nothing (lack of curiosity reads poorly).

---

#### Part 7 · The 5 biggest talk-track mistakes

| Mistake | Fix |
|---------|-----|
| Go silent while solving | Narrate: "I'll consider... the idea is to..." |
| Code before agreement | Ask "shall I implement this approach?" |
| Jump to optimal without brute force | Always name the naive cost first |
| Skip the dry run | Trace at least 3 cases out loud |
| Mumble complexity | Derive: "because each step halves / each element counted once" |

---

#### Example: full transcript-quality simulation (Longest Substring)

> "Restating: longest *substring* (contiguous) with all unique chars. Brute force tries all substrings — n² of them, and checking uniqueness is another O(n) → O(n³). The triplication is the waste. I'll use a sliding window with a map of char→last index: extend right, and when a char repeats inside the window, move left just past its last occurrence. Both pointers move at most n times → O(n) time, O(n) space, and for lowercase ASCII it's effectively O(1) working-set. Dry run: 'abcabcbb' ... so best is 3 ('abc'). Edge single char → 1. That matches expectation — done."

---



<a id="sec-dry-run-technique"></a>
### 02 · The Dry-Run Technique — trace tables that score points

> Interviewers weight a **well-executed dry run** nearly as much as the code itself. It proves you didn't just memorize — you understand what the algorithm actually does. This module teaches THE trace-table format and how to use it to catch bugs live.

---

#### 1. WHY dry runs decide interviews

When you dry-run, you are doing three things interviewers reward:
1. **Verifying correctness** — catching off-by-one/index bugs before they eat 10 minutes.
2. **Proving understanding** — a memorized solution produces a dry run that breaks; an understood one produces a clean trace.
3. **Communicating the algorithm** — the trace *is* the explanation.

**The rule:** always dry run on **your own chosen examples** (not the sample from the prompt) and finish on an **edge case** (empty, single, all-equal, max-value).

---

#### 2. THE TRACE-TABLE FORMAT (use this everywhere)

A trace table is a table with:
- one **column per variable** the algorithm mutates,
- one **row per state change** (per loop iteration / recursion step),
- a note column explaining *why* the change happened.

Example — Two Sum on `[3,2,4], target=6` with a hash map:

| i | x | complement (6-x) | seen? | action |
|---|-----|-------------------|-------|--------|
| 0 | 3 | 3 | no | seen[3]=0 |
| 1 | 2 | 4 | no | seen[2]=1 |
| 2 | 4 | 2 | yes @idx1 | return [1, 2] |

The final answer `[1,2]` is *readable from the table* — that's the point.

---

#### 3. TRAIN YOUR CHART on the classic algorithm — Binary Search

Trace `binarySearch([1,3,5,7,9], 7)`:

| lo | hi | mid = lo+(hi-lo)//2 | arr[mid] | decision |
|----|----|---------------------|----------|----------|
| 0 | 4 | 2 | 5 | 5<7 → lo=3 |
| 3 | 4 | 3 | 7 | ==7 → return 3 |

Count of rows = number of iterations, which *is* the complexity argument. Point that out: *"Three iterations for 5 elements — log₂(5) ≈ 2.3, so consistent with O(log n)."*

---

#### 4. DRY RUN TEMPLATE FOR RECURSION — the call-stack trace

For recursion, trace both the *stack building* and *unwinding*. Example `gcd(48,18)`:

| call | a | b | a%b | returns |
|------|---|---|-----|---------|
| gcd(48,18) | 48 | 18 | 12 | calls gcd(18,12) |
| gcd(18,12) | 18 | 12 | 6 | calls gcd(12,6) |
| gcd(12,6) | 12 | 6 | 0 | calls gcd(6,0) |
| gcd(6,0) | 6 | 0 | — | **returns 6** (base) |

Unwind: everything returns 6. Answer 6, and row count = 4 ≈ log₁₀-scale steps → consistent with O(log).

**For tree recursion (e.g., maxDepth):** draw the tree, label each node visited in order, and show the return value bubbling up. This is exactly what your `03-recursion` module trains.

---

#### 5. THE EDGE-CASE DRILL (always finish with these)

After the happy-path trace, run one or more of:

| Case | Example | What it catches |
|------|---------|-----------------|
| Empty | `[]` or `null` | early-return/base-case handling |
| Single element | `[x]` | off-by-one initializations |
| All equal | `[2,2,2,2]` | window-logic / duplicates |
| Extremes | min/max ints, negative numbers | overflow, sign bugs |
| Reverse order | `[5,4,3,2,1]` | direction assumptions |

Say it out loud: *"Let me also check the empty array — my first loop won't execute and returns the default, so 0. Good."*

---

#### 6. How to catch YOUR OWN bug during a dry run

If a trace gives a wrong result:
1. **Say what happened** — *"The window shrinked too far at i=3, left passed right — there's my bug."*
2. **Isolate the offending row** — the step where an invariant breaks.
3. **Fix forward** — adjust and resume the trace from that row (do NOT restart silently; narrate the repair).

**The interviewer's mental note:** a candidate who catches and fixes a bug cleanly, out loud, often scores *higher* than a perfect-answer candidate who never tested.

---

#### 7. FULL DEMO — dry run of "Max Subarray (Kadane)" end-to-end

Problem: `[-2, 1, -3, 4, -1, 2, 1, -5, 4]` → answer 6.

Algorithm: `cur = max(x, cur+x)`, `best = max(best, cur)`.

| x | cur before | cur = max(x, cur+x) | best |
|---|-----------|---------------------|------|
| -2 | 0 | -2 | -2 |
| 1 | -2 | 1 | 1 |
| -3 | 1 | -2 | 1 |
| 4 | -2 | 4 | 4 |
| -1 | 4 | 3 | 4 |
| 2 | 3 | 5 | 5 |
| 1 | 5 | 6 | 6 |
| -5 | 6 | 1 | 6 |
| 4 | 1 | 5 | **6** |

Answer 6 = subarray `[4,-1,2,1]`. Then, out loud: *"Trace ends at 6, and I derived O(n) because cur/best are single values; space O(1)."*

---

#### 8. Dry-run checklist (put at top of every practice solution)

```
[ ] Happy path traced (3+ rows)
[ ] Edge case traced OR reasoned in one line
[ ] Every variable has a column
[ ] Final answer visible in the table
[ ] Complexity sentence attached
```

---



<a id="sec-company-breakdown"></a>
### 03 · Company Breakdown — Google, Amazon, Meta, Microsoft, Apple(+more)

> Each company runs interviews differently. Knowing *their* style lets you spend prep time where it pays. This module synthesizes real interview experiences, public frequency data, and recruiter guidance.

---

#### The 4-round common structure (SDE I/II)

| Round | Type | Length | Focus |
|-------|------|--------|-------|
| 1-2   | **Phone screen** (or OA first) | 45-60 min | 1-2 easy-medium problems, generalist |
| 3-4   | **Coding onsite** | 45-60 min each | medium-hard, talk-heavy |
| 5     | **Behavioral / Leadership** | 30-45 min | STAR answers, company values |
| 6     | **System design** (SDE II+ or senior) | 60 min | design a service (see note) |

> For **internships / campus**: often 1-2 coding rounds + 1 HR, no system design. The DSA part is *identical* to what's in this repo.

---

#### 1. GOOGLE — the "think out loud" company

**Style:** Google literally instructs: *"communicate your thought process."* Problems are optimized-heavy; they push for the *derivation*, not the memorized solution. L4 interviews historically loaded toward graphs + tricky greedies/Dp. "GCA" (Googleyness) rounds test how you handle ambiguity.

**Prep priorities (by frequency):**
1. Graphs (BFS/DFS, topo, Dijkstra)
2. Arrays / hash / two pointers & windows (bread-and-butter middles)
3. Backtracking + tricky greedy
4. DP (1D more than 2D at junior levels)
5. Binary search on answer

**Signature behaviors they score:** clarifying questions, space-time trade-off conversation, "I can also do X but here's the trade".

> Interviewer golden line from this repo: *"Let me restate, then the naive cost is ..., the waste is ..., so I'll ..."*

---

#### 2. AMAZON — trees, LPs, chase the follow-ups

**Style:** every coding round is Booked with **Leadership Principles (LPs)** in the back of the interviewer's mind. They ask follow-ups relentlessly: "how would it change if the data were sorted? if it were 10x bigger? if memory were tight?" Trees are famously common; arrays/hash/sliding windows too.

**Prep priorities:**
1. Trees (BST operations, traversals, LCA, path sums)
2. Arrays / hash / windows / two pointers
3. Stacks (monotonic), heaps
4. DP mediums + greedy

**The Amazon follow-up tell:** always know your complexity *and* the "what if" variations. Practice paraphrasing requirements back (they love "let me make sure I understand").

**Behavioral (14 LPs):** Customer Obsession, Ownership, Invent & Simplify, Are Right A Lot, Learn & Be Curious, Hire & Develop Best, Insist on Highest Standards, Think Big, Bias for Action, Frugality, Earn Trust, Dive Deep, Deliver Results, Have Backbone. **STAR 3 of them cold.** See `05-behavioral.md`.

> Interviewer golden line: *"I'll propose the brute force first — O(n²) — then take it to O(n) with a window because contiguous …"*

---

#### 3. META — speed, arrays, and pattern-fusion

**Style:** the fastest expectations. In 45 minutes they want 2-3 problems solved, usually easy-medium, heavy on arrays/strings/windows. They prize *moving quickly and cleanly*. Cadence shocks people — practice timed solves. Behavioral talks run on Meta's "5 values" (Move Fast, Focus on Impact, etc.).

**Prep priorities:**
1. Arrays / strings / hash / two pointers / sliding window (the entire medium canon)
2. Intervals & stacks (service-driver culture → interval/queue patterns)
3. Light graph + tree basics (topological and DFS matters)
4. 1D DP

**Signature drill:** set a 45-min timer; solve 3 mediums with full S.H.A.R.P. in one sitting. Aim to have a full solution by minute 20-25.

---

#### 4. MICROSOFT — DP + the "hindsight" question

**Style:** friendlier tone, but harder near the end. Microsoft interviewers are known to ask **DP** proportionally more, plus "what would you do differently / hindsight" reflection at the end of each round. They grade approach + communication heavily and ask you to walk your thought stream.

**Prep priorities:**
1. DP (their signature) — 1D/2D, coin change, subsequence, knapsack, matrix
2. Arrays / hash / windows / two pointers
3. Trees and linked lists
4. Binary search variants

**The "what would you do differently" closing question** — always have one answer ready: *"If I had more time I'd explore the O(log n) space-optimized variant and add property-based tests."*

---

#### 5. APPLE — practical, mutable, device-tied

**Style:** Apple leans on OOP-tinted questions (mutable objects, custom structures, design-lite), arrays, trees, and sometimes iOS/embedded-flavored twists. They like candidates who discuss *real-world perf* and trade-offs over pure theory.

**Prep priorities:** same core DSA as above, plus: explain how arrays cache, when a linked list genuinely helps, and how you'd bound memory on constrained devices.

---

#### 6. OTHER top MNCs quick reference

| Company | Signature | Prep note |
|---------|-----------|-----------|
| **Uber / Lyft** | lots of graph + shortest-path + streaming-style | practice grid searches & Dp |
| **Bloomberg** | terminal-speed coding, arrays/strings/trees heavy | timed medium sprints |
| **Atlassian** | product-minded, design-lean rounds, DSA standard | nail the behavioral arc |
| **Salesforce / Oracle** | DB-adjacent, SQL touches, classic mediums | arrays + core DSA |
| **Netflix** | strong behavioral, fewer algorithmic extremes | moderate DSA + culture fit |
| **Adobe / Cisco / Intuit** | OCR of the same canon; SQL may appear | same this repo — just lighter |

**Universal truth:** ~80% of problems across all five FAANG + MNCs come from the **same ~60-problem canon**. That's exactly what `06-company-question-bank.md` contains.

---

#### 7. Adapt your talk-track per company

| Company | Tone to strike | Example opener |
|---------|----------------|----------------|
| Google | analytical, derivation-forward | "The reason it stays O(n) is amortized — right and left each move n times." |
| Amazon | decisive, LP-tinted | "I want to be customer-obsessed about the data flow here — let's optimize the hot path." |
| Meta | fast, no fluff | "Clearest approach: window + last-seen map. Writing it now." |
| Microsoft | warm, reflective | "Let me walk you through what I'd do differently with hindsight." |
| Apple | practical, product-aware | "On-device, memory is tight — the O(1) space variant matters more than the constant." |

---

**Excalidraw:** none (text) · **Next:** [Interviewer Psychology — how you're scored, hints, silence](#sec-interviewer-psychology)

<a id="sec-interviewer-psychology"></a>
### 04 · Interviewer Psychology — how you're scored, hints, silence

> Interviews are a **game with knowable rules**. The interviewer is scoring a signal, not judging a personality. Understand the scoring, decode their hints, and manage the room. This module is the "mind game" layer on top of the DSA.

---

#### 1. The real scoring rubric (what a "Strong Hire" looks like)

Leaked/known rubric tiers across companies (paraphrased):

| Rating | Signal they saw |
|--------|-----------------|
| **Strong Hire** | Derived brute→optimal *independently*, justified each step, clean code, no leaks, traversed edge cases, handled the follow-up well. |
| **Hire** | Optimal or near-optimal solution with light guidance; solid communication; one small bug found by dry run. |
| **Lean Hire** | Correct solution with some hints; complexity stated not derived; code mostly clean. |
| **Lean No-Hire** | Needed heavy hand-holding; stuck silently; couldn't explain complexity. |
| **No-Hire** | Wrong approach, no brute force, blocked, or negative signals (demeaning, rude, dishonest). |

**The key realization:** two candidates can write the *same* correct code and get different ratings — the difference is **communication + derivation + testing**.

---

#### 2. Decoding interviewer hints (what each hint really means)

| Intervie-w you hear | Real decode | Your move |
|---------------------|-------------|-----------|
| "What's the time complexity of that inner loop?" | Your O(n²)-looking code has a hidden amortization OR a hidden cost. | Re-derive the inner loop's total work out loud. |
| "What if the input were sorted?" | There's a cheaper approach (two pointers / binary search). | Propose it. |
| "Is there a data structure that helps?" | A hash map / heap / deque to kill a scan. | Propose it. |
| "Can you clarify the assumption ... ?" | You're about to code a false assumption. | Restate; ask. |
| "That's correct, let me extend it..." | They liked it; the follow-up raises the bar. | Say: "Happy to extend." Then ask "does X change anything?" |
| Silence for 20-30s | They're evaluating OR waiting for you to think out loud. | Fill it: "I'm considering three options: ..., ..., and ... ." |

**Hint policy:** never feel defeated by a hint — hints are *breadcrumbs to the optimal path*, and taking them well is a positive signal (shown in the rubric: "with light guidance" is still a Hire).

---

#### 3. Silence — the #1 killer. Here's the exact fill-in script

Never let the room go quiet. Use **the thinking-out-loud loop**:

```
1. "Let me restate the goal."
2. "The naive version is... cost is O(...) because ..."
3. "The bottleneck is ... "
4. "One idea: use a hash map / window / sort. Let me check it against an example."
5. If stuck: "I'm exploring whether the window approach keeps the invariant — 
    let me trace the small case."
```

Even *saying you're stuck and trying something* scores higher than silent correctness. Non-blocking statements reset the clock: *"I'm going to enumerate candidates in my head; speak in 20 seconds."*

---

#### 4. They test "do you really know it?" — 4 probe questions to rehearse

Interviewers probe the same 4 things at every seniority:

1. **"Why is that O(___), precisely?"** → You must *derive* (halving, amortization, each element once, recursion tee). 
2. **"Can you do it in-place / O(1) space?"** → Offer the reuse/pointer-rewrite variant; state the time cost trade.
3. **"What if duplicate values / negative numbers / 10^7 elements?"** → Say the impact: "duplicates — I handle by ...; 10⁷ forces O(n), so window >> O(n²)."
4. **"Tell me the trade-off of approach A vs B."** → Give both axes: "A is O(n log n) but O(1) space; B is O(n) time, O(n) space. I'd pick B for this size, A if memory is the constraint."

Rehearse these turns — they appear, untouched, in most interviews.

---

#### 5. Behavioral rounds are evaluated the same way

- They look for **specific, personal, measured** stories (STAR with numbers), not vague "I worked in a team."
- They test **self-awareness** — mention a failure AND the lesson.
- They probe **conflict + ownership** — have a story where you took responsibility.

---

#### 6. Common candidate traps (self-sabotage)

| Trap | How it reads | Fix |
|------|--------------|-----|
| "I've seen this exact problem" | memorization — bad signal | "This looks like the sliding-window pattern because of 'contiguous'." |
| Rushing to code | no process | S.H.A.R.P. first. |
| Over-explaining code | wastes the clock | code clean, then trace. |
| Getting defensive on a hint | low coachability | "Ah, good point — so I can shift left only? Let me try..." |
| Negativity about previous employers | red flag | keep it neutral-positive. |
| Not asking questions at the end | low interest | 2-3 prepared role questions. |
| Arguing a bad complexity answer | — | correct yourself gracefully. |

---

#### 7. Reading the room mid-interview

| Sign | Meaning | Adjust |
|------|---------|--------|
| Nodding / writing actively | engaged, on track | keep narrating |
| Typing/not looking (virtual) | may be taking notes OR distracted | keep voice steady, pause briefly |
| "Good. Let's move on." | they're satisfied | don't linger; move to test/edge |
| Asking 2nd question rapidly | they want depth/speed | speed up, tighten explanations |
| Giving a hint | you're off-path | take the hint, re-derive |

**End-of-round ritual:** summarize your answer, state final complexity, ask *"Is there anything you'd like me to reconsider?"* — shows coachability and closes the loop.

---

#### 8. Final psychological prep (the night before)

- **Sleep > last-minute grind.** (Real data: rough nights cost more points than skipped problems.)
- Rehearse the SHARP sequence 3× out loud before bed — ritual lowers nerves.
- Pre-decide your "if I freeze" script: *"Let me restate … my naive is … so …"* — no thinking required under stress.

---



<a id="sec-behavioral"></a>
### 05 · Behavioral Interviews — the STAR machine + Amazon's 14 LPs

> Behavioral rounds decide offers almost as often as coding. Companies (Amazon doubly so) run "Leadership Principle" interviews and score the stories you tell. You don't need 50 stories — you need **12 solid, quantified, reusable ones** and the STAR skeleton to deploy them.

---

#### 1. The STAR skeleton (mandatory)

| Letter | Question | Content |
|--------|----------|---------|
| **S** | Situation | The context (project, team, deadline). 1-2 sentences. |
| **T** | Task | *Your* responsibility (not the team's). One line. |
| **A** | Action | What **you** did — in first person, verbs, with a why. |
| **R** | Result | A **measure**: %, time saved, users helped, offer/cost—plus a lesson. |

**Non-negotiable rules:**
- First person, specific, no "we" when you mean "I".
- Include a number (X%) — it's the credibility fuel.
- End with the lesson/self-growth (interviewers explicitly score learning).
- 90-120 seconds, no rambling.

---

#### 2. Twelve story slots (build one story each)

1. **Big leadership / ownership** — led a project against odds; took blame for a failure.
2. **Conflict with a peer/stakeholder** — disagreed, resolved, delivered.
3. **Ambiguity** — had to choose with incomplete info; what process? (Google loves this).
4. **Fast-focus** — shipped urgently, made a priority call (Meta "Move Fast").
5. **Failure + recovery** — real failure; what you learned; what changed.
6. **Challenged a decision** — pushed back on a design and you were right.
7. **Huge-impact delivery** — big scope or scale win (your hackathon wins fit perfectly here).
8. **Dove-deep into a hard technical problem** — analytics, optimization.
9. **Mentorship / team development** — taught, unblocked, raised the bar.
10. **Customer/user focus** — noticed a user pain point (Amazon LP#1).
11. **Bias-for-action / frugality** — made something work with limited resources.
12. **Deliver-results under deadline** — a crunch story that ended well.

> **Your gold mine:** you have hackathon wins (1st place Hack from the Future, Nyaya AI 1st runner-up national), an order-matching engine at 10.9M orders/s, the 40+ repo open-source story, and the NLP paper. We will use these — they are *world-class* behavioral material. Below we map them to LPs.

---

#### 3. Your story inventory (pre-built from your real projects)

| Project | LP it maps to | The quantified STAR you can tell |
|---------|--------------|----------------------------------|
| **SentinelX** (1st place, 600+ teams) | Invent & Simplify; Bias for Action | Built AI phishing detection for email/SMS/voice with DistilBERT; beat 600+ teams; shipped in weeks. |
| **Nyaya AI** (1st runner-up, 800+ teams, national) | Deliver Results; Insist on High Standards | Digitized FIRs (OCR EN+Hindi) + IPC detection; 800-team national competition. |
| **Order Matching Engine** (10.9M orders/s) | Dive Deep; Insist on High Standards | Optimized a C++17 limit-order book to ~10.9M orders/sec — quantified raw engineering depth. |
| **RAG Knowledge Assistant** (~92% hit rate) | Customer Obsession; Dive Deep | Retrieval system, ~92% hit-rate, offline-capable. |
| **NYC Taxi Data Pipeline** (2.96M trips/day) | Think Big; Deliver Results | Airflow+dbt+BigQuery pipeline handling 2.96M trips/day. |
| **Real-Time Clickstream** (10K events/s, <500ms p99) | Think Big; Dive Deep | Kafka+Spark streaming, 10K events/sec, p99 <500ms. |
| **40+ repos / ~105 merged PRs OSS** | Learn & Be Curious; Earn Trust | Consistent open-source contribution, 32+ orgs, trusted maintainers accepted my changes. |
| **Multi-domain demo builder** | Bias for Action | "Can ship a landing page/dashboard/ML demo fast" — a bias-for-action proof. |

**How to use:** pick the 4 LPs of the company you're interviewing at (Amazon: all 14 but prep the top-3 = Customer Obsession, Ownership, Bias for Action), and map one story to each. Rehearse them *in STAR form*, not as rambling project stories.

---

#### 4. Amazon's 14 Leadership Principles — one-line answers

| LP | One-liner to hit |
|----|------------------|
| Customer Obsession | "I prioritized the user pain point — for example …" |
| Ownership | "I treat the outcome as mine end-to-end, even outside my lane." |
| Invent & Simplify | "I cut the approach to the simplest thing that works and iterated." |
| Are Right, A Lot | "I made the call from analysis, and adjusted on contrary data." |
| Learn & Be Curious | "I taught myself to ship — 40+ repos." |
| Hire & Develop the Best | "I unblocked teammates and raised review standards." |
| Insist on the Highest Standards | "10.9M order/sec — I benchmarked until it was best-in-class." |
| Think Big | "2.96M trips/day pipeline — I scoped the whole system." |
| Bias for Action | "I shipped a working demo in days rather than perfecting forever." |
| Frugality | "I built the RAG stack offline to avoid API costs." |
| Earn Trust | "Across 32+ orgs my ~105 PRs merged — I built reviewer trust." |
| Dive Deep | "I profiled C++17 until the matching engine hit 10.9M ops." |
| Deliver Results | "Shipped SentinelX/Nyaya under hackathon pressure, both podium." |
| Have Backbone | "I pushed back on a design and we moved to a cheaper stack." |

---

#### 5. Answering frameworks for the hard behavioral questions

##### "Tell me about a failure"
```
S: Built X under a tight window.
T: It was my task to ship the demo for the hackathon.
A: I over-engineered; integration broke the night before; I slept 3 hrs 
   and simplified the pipeline to ship on time.
R: We shipped and won 1st (600+ teams). Lesson: I now ship a thin 
   vertical slice first, then scale — never gold-plate before it works.
```

##### "Tell me about a time you disagreed"
```
S: Team wanted a paid API-stack for the RAG assistant.
T: My job: make it viable offline on a student budget.
A: I built the offline Chroma+BM25 version, demoed ~92% hit rate 
   and zero running cost, and we switched.
R: Kept quality while cutting cost to zero — and I learned 
   to bring evidence, not opinions, to disagreements.
```

##### "Why do you want to work here?"
Tail in two beats: (1) their product/impact you admire, (2) a specific strength you'd bring. *Never* generic praise.

---

#### 6. The behavioral drills (add to your weekly routine)

1. **One-line version of all 12 stories** (S-T-A-R compressed → can be told in 60s).
2. **Live STAR test:** record yourself, verify "I + verb + number + lesson" in every one.
3. **LP lottery:** draw any Amazon LP at random and produce a story for it in 90 seconds.
4. **The "why this company" answer** for your shortlist (Google/Amazon/Meta/Microsoft/Apple) — 3 sentences each.

---



<a id="sec-company-question-bank"></a>
### 06 · Company Question Bank — 100+ tagged, with approaches & dry-run hints

> Organized by **company** and internally by **pattern**. Each entry has: the classic problem, the pattern that solves it, and the "aha" that unlocks it. Use with the pattern map (`_THINKING/02`) and solve each one with full S.H.A.R.P. + a trace.

**Legend:** `[E]` Easy `[M]` Medium `[H]` Hard. Suggested order: finish one company column, then next. Frequencies reflect community-reported data (2024-2026).

---

#### 1. GOOGLE ❤ Graphs & tricky optimizations

| # | Problem | Pattern | Aha |
|---|---------|---------|-----|
| 1 | `[M]` Number of Islands | Graph DFS/BFS on grid | sink the island with '0' |
| 2 | `[M]` Course Schedule (cycle detect) | Topo sort / Kahn | in-degree queue; count<V ⇒ cycle |
| 3 | `[M]` Course Schedule II | Topo order | same + return order |
| 4 | `[M]` Clone Graph | Graph DFS/BFS + map | map original→clone before visiting |
| 5 | `[H]` Alien Dictionary | Topo sort | infer edges from adjacent words |
| 6 | `[M]` Pacific Atlantic Water Flow | Reverse BFS from edges | start floods from ocean borders |
| 7 | `[M]` Minesweeper | BFS/DFS reveal | simulation + neighbor mine count |
| 8 | `[H]` Word Ladder (II 求 all paths) | BFS layers + backtrack | build adjacency then shortest paths |
| 9 | `[M]` Max Area of Island | DFS + area counter | recursive flood fills count |
| 10 | `[M]` Network Delay (dijkstra) | Dijkstra | min-max over dist[] |
| 11 | `[M]` Cheapest Flights with K stops | BFS on (node, k) / Bellman | level-limited relaxation |
| 12 | `[M]` Longest Increasing Path in a Matrix | DFS memo | neighbors +1 if increasing |
| 13 | `[M]` Validate Binary Search Tree | bounds recursion | (lo,hi) not just parent |
| 14 | `[M]` Lowest Common Ancestor (binary) | recursive DFS | both children non-null ⇒ this node |
| 15 | `[M]` Serialize/Deserialize Tree | preorder + null markers | rebuild with a queue |
| 16 | `[M]` Max Points on a Line (hard) | hash of slopes | gcd-normalize slope |
| 17 | `[M]` Find Peak Element | binary search | compare mid to mid+1 |
| 18 | `[M]` Search in Rotated Sorted Array | binary search shapes | find sorted half |
| 19 | `[M]` Kth Smallest Element in a Sorted Matrix | heap / binsearch on value | count ≤ mid per row |
| 20 | `[H]` Median of Two Sorted Arrays | binary search on partition | cut in both arrays; O(log min) |
| 21 | `[H]` Trapping Rain Water | two pointers / stack | water = min(maxL,maxR) - h |
| 22 | `[H]` Edit Distance | DP 2D | insert/delete/replace |

---

#### 2. AMAZON ❤ Trees + follow-ups

| # | Problem | Pattern | Aha |
|---|---------|---------|-----|
| 1 | `[E]` Invert Binary Tree | recursive swap | trivial but asked a lot |
| 2 | `[E]` Maximum Depth of Tree | DFS height | 1+max(depth L/R) |
| 3 | `[E]` Symmetric Tree | recursive mirror | compare L.L vs R.R, L.R vs R.L |
| 4 | `[M]` Binary Tree Zigzag Level Order | BFS + reverse flag | reverse odd levels |
| 5 | `[M]` Level Order Traversal | BFS with queue per level | capture len(q) per level |
| 6 | `[M]` Lowest Common Ancestor (BST) | BST find | first split point |
| 7 | `[M]` Path Sum II (all paths = target) | DFS + backtrack | carry cur sum + path copy |
| 8 | `[M]` Diameter of Binary Tree | post-order | max L+R depth at any node |
| 9 | `[M]` Validate BST (bounds) | bounds recursion | lo<node<hi |
| 10 | `[M]` Flatten Binary Tree to Linked List | reverse preorder / morris | process right-first |
| 11 | `[H]` Binary Tree Maximum Path Sum | post-order neg-safe | max(0, child) |
| 12 | `[E]` Two Sum | hash map | store visited value→index |
| 13 | `[M]` 3 Sum | sort + two pointers | skip duplicates |
| 14 | `[M]` Container With Most Water | two pointers | discard shorter side |
| 15 | `[M]` Trapping Rain Water | two pointers / stack | water = min(maxL, maxR) - h |
| 16 | `[M]` Longest Substring Without Repeating | sliding window | last-seen map + left jump |
| 17 | `[M]` Minimum Window Substring | sliding window | required count + shrink |
| 18 | `[M]` Best Time to Buy/Sell Stock | running min | max profit track |
| 19 | `[M]` Product of Array Except Self | prefix×suffix two passes | two-pass + answer reuse |
| 20 | `[M]` Group Anagrams | hash key = sorted | canonical key |
| 21 | `[M]` Top K Frequent | count dict + heap | min-heap keeps top K |
| 22 | `[M]` Meeting Rooms II | sort + min-heap | heap of end-times |
| 23 | `[M]` Merge Intervals | sort + merge | compare next.start ≤ cur.end |
| 24 | `[M]` Number of Provinces | union-find | union on edges |
| 25 | `[M]` Accounts Merge | union-find emails | union accounts sharing email |
| 26 | `[M]` Find All Anagrams in a String | sliding-window freq | array[26] counts equal |

---

#### 3. META ❤ Speed: arrays/strings/windows

| # | Problem | Pattern | Aha |
|---|---------|---------|-----|
| 1 | `[E]` Valid Palindrome | two pointers | skip non-alphanumeric |
| 2 | `[E]` Merge Sorted Array | reverse merge | fill from back |
| 3 | `[E]` Move Zeroes | two pointers overwrite | write-pointer w |
| 4 | `[E]` Best Time to Buy/Sell Stock II | greedy | sum positive diffs |
| 5 | `[M]` Subarray Sum Equals K | prefix-sum + map | map of prefix counts |
| 6 | `[M]` Longest Palindromic Substring | expand around center | 2n centers |
| 7 | `[M]` Longest Common Prefix | vertical scan | stop on divergence |
| 8 | `[M]` String to Integer (atoi) | state machine | sign/space/digit handling |
| 9 | `[M]` 3 Sum Closest | sort + two pointers | track closest |
| 10 | `[M]` Decode String (3[a2[c]]) | stack | push (count,string) |
| 11 | `[M]` Valid Parentheses | stack | closing matches top |
| 12 | `[M]` Simplify Path | stack + split | resolve '..' |
| 13 | `[E]` Isomorphic Strings | two dict maps | bijection s→t, t→s |
| 14 | `[E]` Kth Largest (heap or quickselect) | heap / quickselect | order statistics |
| 15 | `[M]` Minimum Remove to Make Valid Parens | stack of indices | remove unmatched |
| 16 | `[M]` Product of Array Except Self (revisit) | two passes | O(1) extra space |
| 17 | `[M]` Container With Most Water (revisit timed) | two pointers | speed drill |
| 18 | `[M]` Top K Frequent Elements (revisit timed) | heap | speed drill |
| 19 | `[H]` Basic Calculator II | stack with sign | op precedence via sign |
| 20 | `[H]` Median of Two Sorted Arrays (revisit) | binsearch partition | O(log min) |
| 21 | `[E]` Excel Sheet Column Title/Number | base-26 math | 1-indexed → (c-'A')+1 |
| 22 | `[M]` Word Break | DP (1D) | dp[i] reachable prefixes |
| 23 | `[M]` Valid Palindrome II | two pointers + skip once | allow one skip branch |
| 24 | `[M]` Vertical Order Traversal | BFS + col + sort | (col,row,val) tuples |

---

#### 4. MICROSOFT ❤ DP + hindsight questions

| # | Problem | Pattern | Aha |
|---|---------|---------|-----|
| 1 | `[E]` Climbing Stairs | DP 1D → O(1) | just fib |
| 2 | `[M]` House Robber | DP decision | max(rob, skip) |
| 3 | `[M]` Coin Change | DP min coins | dp[a] = 1+min dp[a-c] |
| 4 | `[M]` Coin Change II | DP ways | ways accumulation |
| 5 | `[M]` Decode Ways | DP (take 1/2 digits) | ifs for '1','2','*' variants |
| 6 | `[M]` Longest Palindromic Substring | DP / expand-center | expand is O(n²) O(1) |
| 7 | `[M]` Longest Increasing Subsequence | DP O(n²) → patience O(n log n) | tails + bisect |
| 8 | `[M]` Longest Common Subsequence | 2D DP | match / skip diagonal |
| 9 | `[H]` Edit Distance | 2D DP | insert/delete/replace |
| 10 | `[M]` Maximum Subarray (Kadane) | DP | cur=max(x,cur+x) |
| 11 | `[M]` Word Break / Word Break II | DP + trie | prefix reachability |
| 12 | `[M]` Jump Game I/II | greedy / DP reach | farthest coverage |
| 13 | `[M]` Unique Paths (grid) | 2D DP | dp[i][j]=dp[i-1][j]+dp[i][j-1] |
| 14 | `[M]` Unique Paths II (obstacles) | 2D DP + skip | zero blocked cells |
| 15 | `[M]` Perfect Squares | DP | dp[i]=min dp[i-k²]+1 |
| 16 | `[M]` Partition Equal Subset Sum | subset-sum knapsack | sum/2 target boolean |
| 17 | `[H]` Minimum Path Sum | 2D DP | min(top,left)+cell |
| 18 | `[M]` Rotting Oranges (BFS ok) | BFS multi-source | count fresh at end |
| 19 | `[E]` Reverse Integer | math | overflow guard |
| 20 | `[E]` Add Binary | string math | carry logic |
| 21 | `[H]` Burst Balloons | interval DP (advanced) | dp[i][j] with last balloon |
| 22 | `[M]` Longest String Chain | sort + DP | dp[w] after sorting by len |

---

#### 5. APPLE + OTHERS (Uber, Bloomberg, Atlassian, Adobe)

| # | Company | Problem | Pattern | Aha |
|---|---------|---------|---------|-----|
| 1 | Apple | `[M]` LRU Cache | map + doubly-linked list | move-to-head on get |
| 2 | Apple | `[M]` Merge Two Sorted Lists | two pointers | dummy head |
| 3 | Apple | `[E]` Reverse Linked List | iterative/recursive | save next first |
| 4 | Apple | `[M]` Add Two Numbers (LL) | LL + carry | sum + carry loop |
| 5 | Apple | `[M]` Copy List with Random Pointer | interleave | A→A'→B→B' links |
| 6 | Apple | `[E]` First Unique Character | char count array | two passes |
| 7 | Apple | `[M]` Design Add & Search Words (trie) | trie + DFS | wildcard '.' branching |
| 8 | Apple | `[E]` Palindrome Number | reverse half | compare reversed half |
| 9 | Apple | `[M]` H-Index / H-Index II | sort / binary search | citations ≥ i |
| 10 | Apple | `[M]` Maximum Profit in Job Scheduling | DP + binsearch | sort by end, find prev |
| 9 | Uber | `[M]` Word Ladder | BFS | shortest transform |
| 10 | Uber | `[M]` Course Schedule II | topo | ordering |
| 11 | Uber | `[M]` 4Sum | sort + two pointers | skip dups, early break |
| 12 | Uber | `[M]` Time Based Key-Value (map + binsearch) | sorted map | binary search on values |
| 13 | Bloomberg | `[M]` LRU Cache (revisit) | map + LL | hot interview |
| 14 | Bloomberg | `[M]` Max Sliding Window | monotonic deque | pop ≤ candidates |
| 15 | Bloomberg | `[M]` Sliding Window Maximum | deque | indices, amortized O(n) |
| 16 | Bloomberg | `[E]` Ransom Note | char count | compare counts |
| 17 | Atlassian | `[M]` Task Scheduler | greedy + count | idle = (maxN-1)*(n+1)+maxCount |
| 18 | Atlassian | `[M]` Meeting Rooms (can attend) | sort | overlap check |
| 19 | Atlassian | `[M]` Gas Station | greedy | total deficit check |
| 20 | Adobe | `[E]` Reverse String | swap pointers | in-place |
| 21 | Adobe | `[M]` Subsets | backtracking | decision tree |
| 22 | Adobe | `[M]` Permutations | backtracking | used-set |
| 23 | Adobe | `[H]` N-Queens | backtracking | row/col/diag sets |
| 24 | Oracle | `[M]` Longest Substring (revisit) | window | timed drill |
| 25 | Netflix | `[E]` Valid Anagram | count array | compare [26] |
| 26 | Salesforce | `[M]` Vertical Order Traversal | BFS + col + sort | (col,row,val) tuples |
| 27 | Cisco | `[M]` Binary Tree Right Side View | BFS | last per level |

---

#### 6. META-USE: the "must land cold" top-20 across ALL companies

These are the 20 that appear *everywhere*. Cold = solve in 20 min, talk-track + trace, no net.

```
 1. Two Sum
 2. Best Time to Buy/Sell Stock
 3. Maximum Subarray (Kadane)
 4. Product of Array Except Self
 5. Longest Substring Without Repeating
 6. Longest Palindromic Substring
 7. Minimum Window Substring
 8. Valid Parentheses
 9. Reverse Linked List
10. Merge Two Sorted Lists
11. Detect Linked List Cycle
12. Number of Islands
13. Clone Graph
14. Course Schedule (topo)
15. Word Ladder
16. Validate BST
17. Lowest Common Ancestor
18. Coin Change
19. House Robber
20. Word Break
```

---

#### 7. Practice protocol per problem

For EVERY problem in this bank:

```
[ ] S.H.A.R.P. written (or said) before coding
[ ] Brute-force complexity stated
[ ] Solution has at least one trace-table dry run
[ ] Time + space written at top of the file (with a "why")
[ ] One edge case explicitly tested
[ ] File saved in _CODE with company tag if FAANG-tagged
```

---




---

## Reference Solutions · 12 Verified

<a id="reference-solutions-12-verified"></a>
### 01-two-sum.py

```python
"""
01 · TWO SUM  —  Hash Map  (pattern: store what you've seen)

PROBLEM: return indices of two numbers that sum to target.

1) BRUTE:   for each i, scan j>i → n(n-1)/2 pairs → O(n^2) time, O(1) space.
2) WHY WASTE: re-scanning to find the complement every time.
3) OPTIMAL: store visited value→index in a dict; complement lookup O(1) → O(n) time, O(n) space.
4) DRY RUN: [2,7,11,15] t=9 → at i=0 store 2; at i=1 complement 2 found → [0,1]
"""


def two_sum(nums, target):
    seen = {}
    for i, x in enumerate(nums):
        comp = target - x
        if comp in seen:
            return [seen[comp], i]
        seen[x] = i
    return []


if __name__ == "__main__":
    assert two_sum([2, 7, 11, 15], 9) == [0, 1]
    assert two_sum([3, 2, 4], 6) == [1, 2]
    assert two_sum([3, 3], 6) == [0, 1]
    assert two_sum([], 5) == []
    print("Two Sum: all dry-run cases pass. Time O(n), space O(n).")
```

### 02-max-subarray.py

```python
"""
02 · MAXIMUM SUBARRAY (Kadane)  —  DP / running max  (pattern: optimal substructure)

PROBLEM: max sum of a contiguous subarray.

1) BRUTE:   enumerate all n(n+1)/2 subarrays → O(n^2) (O(n^3) if re-summing).
2) WHY WASTE: recomputing each window's sum from scratch.
3) OPTIMAL: cur = max(x, cur+x). If the running sum is negative, extending hurts,
            so restart at x. best tracks the max ever seen.
4) DRY RUN:
      x    cur=max(x,cur+x)   best
     -2         -2            -2
      1          1             1
     -3         -2             1     (-3 vs 1-3=-2 → -2)
      4          4             4
     -1          3             4
      2          5             5
      1          6             6     <- answer, subarray [4,-1,2,1]
     -5          1             6
      4          5             6
"""


def max_subarray(nums):
    best = cur = nums[0]
    for x in nums[1:]:
        cur = max(x, cur + x)
        best = max(best, cur)
    return best


if __name__ == "__main__":
    assert max_subarray([-2, 1, -3, 4, -1, 2, 1, -5, 4]) == 6
    assert max_subarray([1]) == 1
    assert max_subarray([-1, -2, -3]) == -1
    assert max_subarray([5, 4, -1, 7, 8]) == 23
    print("Kadane: all dry-run cases pass. Time O(n), space O(1).")
```

### 03-longest-substring.py

```python
"""
03 · LONGEST SUBSTRING WITHOUT REPEATING CHARACTERS  —  Sliding Window

PROBLEM: length of the longest substring (contiguous!) with all unique chars.

1) BRUTE:   try all substrings, check uniqueness with a set → O(n^3).
2) WHY WASTE: re-checking uniqueness of overlapping ranges.
3) OPTIMAL: variable window. Extend right; when a char repeats inside the window,
            jump left past its last occurrence. Dict maps char -> last index.
4) DRY RUN  "abcabcbb":
    right  ch   left     window     best
      0    a     0        a          1
      1    b     0        ab         2
      2    c     0        abc        3
      3    a     1        bca        3
      4    b     2        cab        3
      5    c     3        abc        3
      6    b     5        b          3
      7    b     7        b          3
    answer = 3
"""


def length_of_longest_substring(s: str) -> int:
    seen, left, best = {}, 0, 0
    for right, ch in enumerate(s):
        if ch in seen and seen[ch] >= left:
            left = seen[ch] + 1
        seen[ch] = right
        best = max(best, right - left + 1)
    return best


if __name__ == "__main__":
    assert length_of_longest_substring("abcabcbb") == 3
    assert length_of_longest_substring("bbbbb") == 1
    assert length_of_longest_substring("pwwkew") == 3
    assert length_of_longest_substring("") == 0
    assert length_of_longest_substring("au") == 2
    print("Longest substring: all dry-run cases pass. Time O(n), space O(alphabet).")
```

### 04-valid-parentheses.py

```python
"""
04 · VALID PARENTHESES  —  Stack  (pattern: LIFO nesting)

PROBLEM: does every closing bracket match the most recent open of same type?

1) BRUTE:   try every pair matching — messy, wrong for nesting.
2) INSIGHT: nesting has LIFO structure → a stack is the natural fit.
            A closing bracket must match the TOP of the stack (most recent open).
3) OPTIMAL: push opens; on close, check it matches stack top; empty = valid.
4) DRY RUN  "({[]})":
    char   action         stack
     (      push            ( 
     {      push            ( {
     [      push            ( { [
     ]      pop top '[' ok  ( {
     }      pop top '{' ok  (
     )      pop top '(' ok  (empty)  -> VALID
"""


def is_valid(s: str) -> bool:
    st = []
    pair = {")": "(", "]": "[", "}": "{"}
    for ch in s:
        if ch in pair:                      # closing
            if not st or st.pop() != pair[ch]:
                return False
        else:
            st.append(ch)                   # opening
    return not st


if __name__ == "__main__":
    assert is_valid("()[]{}") is True
    assert is_valid("({[]})") is True
    assert is_valid("(]") is False
    assert is_valid("([)]") is False
    assert is_valid("") is True
    print("Valid Parentheses: all dry-run cases pass. Time O(n), space O(n).")
```

### 05-linked-list-tricks.py

```python
"""
05 · LINKED LIST TRICKS — reverse, middle (slow/fast), cycle detect

PROBLEMS (three classics, one file):
  a) reverse a linked list          -> O(n) time, O(1) space
  b) find the middle node           -> O(n) time, O(1) space
  c) detect a cycle (Floyd's)       -> O(n) time, O(1) space

DRY RUN reverse of 1->2->3->None:
    step  cur   prev   after flip
    init  1     None   1 -> None
    1     2     1      2 -> 1
    2     3     2      3 -> 2
    3     None  3      return prev = 3  (3 -> 2 -> 1)

DRY RUN middle of 1->2->3->4->5:
    fast moves 2, slow moves 1.  slow stops at 3 when fast hits None.

DRY RUN cycle detection 1->2->3->1:
    fast (2x) and slow (1x) enter the loop; gap shrinks 1 per step -> meet.
"""


class Node:
    def __init__(self, val, next=None):
        self.val = val
        self.next = next


def to_list(head):
    out = []
    while head:
        out.append(head.val)
        head = head.next
    return out


def reverse(head):
    prev, cur = None, head
    while cur:
        nxt = cur.next        # SAVE next before breaking the link
        cur.next = prev
        prev, cur = cur, nxt
    return prev


def middle(head):
    slow = fast = head
    while fast and fast.next:
        slow = slow.next
        fast = fast.next.next
    return slow.val


def has_cycle(head):
    slow = fast = head
    while fast and fast.next:
        slow = slow.next
        fast = fast.next.next
        if slow is fast:
            return True
    return False


def build(*vals):
    head = cur = None
    for v in vals:
        if head is None:
            head = cur = Node(v)
        else:
            cur.next = Node(v)
            cur = cur.next
    return head


if __name__ == "__main__":
    h = build(1, 2, 3)
    assert to_list(reverse(h)) == [3, 2, 1]
    h = build(1, 2, 3, 4, 5)
    assert middle(h) == 3
    h = build(1, 2, 3, 4)
    assert middle(h) == 3          # even: second middle

    cyc = Node(1); c2 = Node(2); c3 = Node(3)
    cyc.next = c2; c2.next = c3; c3.next = cyc
    assert has_cycle(cyc) is True
    assert has_cycle(build(1, 2, 3)) is False
    print("Linked-list tricks: all dry-run cases pass (all O(n) time, O(1) space).")
```

### 06-tree-traversals.py

```python
"""
06 · TREE TRAVERSALS — pre / in / post (rec+iter) + level order BFS

Tree:           1
              /   \\
             2     3
            / \\     \\
           4   5     6

Orders:
  PREORDER  (node,left,right):   1 2 4 5 3 6
  INORDER   (left,node,right):   4 2 5 1 3 6
  POSTORDER (left,right,node):   4 5 2 6 3 1
  LEVEL-ORDER (BFS):             1 2 3 4 5 6

COMPLEXITY: every traversal visits each node once  =>  O(n) time.
            recursion builds O(h) stack; level order uses O(w) queue width.

DRY RUN (inorder iterative) on the tree above:
    prep: st=[], cur=root(1)
    go-left:      push 1 -> st=[1], cur=2 ; push 2 -> st=[1,2], cur=4 ; push 4 -> st=[1,2,4], cur=None
    pop 4  -> visit 4, cur=4.right=None
    pop 2  -> visit 2, cur=2.right=5 ; push 5 -> st=[1,5], cur=None
    pop 5  -> visit 5, cur=None
    pop 1  -> visit 1, cur=1.right=3 ; push 3 -> st=[3], cur=None
    pop 3  -> visit 3, cur=3.right=6 ; push 6 -> st=[6], cur=None
    pop 6  -> visit 6, cur=None ; st empty & cur None -> stop
    visited order: 4,2,5,1,3,6   (equals INORDER)
"""

from collections import deque


class Node:
    def __init__(self, val, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right


def pre_rec(n):
    return [] if n is None else [n.val] + pre_rec(n.left) + pre_rec(n.right)


def in_rec(n):
    return [] if n is None else in_rec(n.left) + [n.val] + in_rec(n.right)


def post_rec(n):
    return [] if n is None else post_rec(n.left) + post_rec(n.right) + [n.val]


def in_iter(root):
    res, st, cur = [], [], root
    while st or cur:
        while cur:                    # go as far left as possible
            st.append(cur)
            cur = cur.left
        cur = st.pop()
        res.append(cur.val)
        cur = cur.right
    return res


def level_order(root):
    if root is None:
        return []
    res, q = [], deque([root])
    while q:
        level = []
        for _ in range(len(q)):       # one round = one level
            node = q.popleft()
            level.append(node.val)
            if node.left:
                q.append(node.left)
            if node.right:
                q.append(node.right)
        res.append(level)
    return res


if __name__ == "__main__":
    t = Node(1, Node(2, Node(4), Node(5)), Node(3, None, Node(6)))
    assert pre_rec(t) == [1, 2, 4, 5, 3, 6]
    assert in_rec(t) == [4, 2, 5, 1, 3, 6]
    assert post_rec(t) == [4, 5, 2, 6, 3, 1]
    assert in_iter(t) == in_rec(t)    # iterative matches recursive
    assert level_order(t) == [[1], [2, 3], [4, 5, 6]]
    assert level_order(None) == []
    print("Tree traversals: all dry-run cases pass. Each O(n) time.")
```

### 07-binary-search.py

```python
"""
07 · BINARY SEARCH — vanilla, first/last bound, rotated array

DRY RUN vanilla on [1,3,5,7,9], target 7:
    lo  hi  mid   arr[mid]
    0   4   2     5  (5<7 -> lo=3)
    3   4   3     7  (== -> return 3)
    2 iterations ~ log2(5) -> O(log n)

DRY RUN rotated search on [4,5,6,7,0,1,2], target 0:
    lo  hi  mid     arr[mid]   which half sorted?
    0   6   3       7          left [4..7] sorted, target 0 not in it -> lo=4
    4   6   5       1          left [0..1] sorted? arr[4]=0<=1 yes; 0 in [0..1] -> hi=5
    4   5   4       0          == -> return 4
    3 iterations.
"""


def binary_search(nums, target):
    lo, hi = 0, len(nums) - 1
    while lo <= hi:
        mid = lo + (hi - lo) // 2          # avoid overflow
        if nums[mid] == target:
            return mid
        elif nums[mid] < target:
            lo = mid + 1
        else:
            hi = mid - 1
    return -1


def first_occurrence(nums, target):
    lo, hi = 0, len(nums)
    while lo < hi:
        mid = (lo + hi) // 2
        if nums[mid] < target:
            lo = mid + 1
        else:
            hi = mid                         # keep mid if it could be the first
    return lo if lo < len(nums) and nums[lo] == target else -1


def last_occurrence(nums, target):
    lo, hi = 0, len(nums)
    while lo < hi:
        mid = (lo + hi) // 2
        if nums[mid] <= target:
            lo = mid + 1
        else:
            hi = mid
    return lo - 1 if lo - 1 >= 0 and nums[lo - 1] == target else -1


def search_rotated(nums, target):
    lo, hi = 0, len(nums) - 1
    while lo <= hi:
        mid = (lo + hi) // 2
        if nums[mid] == target:
            return mid
        if nums[lo] <= nums[mid]:                 # left half sorted
            if nums[lo] <= target < nums[mid]:
                hi = mid - 1
            else:
                lo = mid + 1
        else:                                     # right half sorted
            if nums[mid] < target <= nums[hi]:
                lo = mid + 1
            else:
                hi = mid - 1
    return -1


if __name__ == "__main__":
    assert binary_search([1, 3, 5, 7, 9], 7) == 3
    assert binary_search([1, 3, 5, 7, 9], 2) == -1
    assert binary_search([], 5) == -1
    assert first_occurrence([1, 2, 2, 2, 3], 2) == 1
    assert last_occurrence([1, 2, 2, 2, 3], 2) == 3
    assert search_rotated([4, 5, 6, 7, 0, 1, 2], 0) == 4
    assert search_rotated([4, 5, 6, 7, 0, 1, 2], 3) == -1
    print("Binary search family: all dry-run cases pass. O(log n) time, O(1) space.")
```

### 08-backtracking.py

```python
"""
08 · BACKTRACKING — subsets, permutations, N-Queens (decision tree + undo)

KEY IDEA: draw the decision tree BEFORE coding.  base case -> record copy.
          ALWAYS undo after recursion so the shared path stays clean.

SUBSETS of [1,2,3]:                        PERMUTATIONS of [1,2,3]:
                []                               (path of len 3, no repeats)
             /   |   \\
          [1]  [2]  [3]                     at each slot try every unused number
         /  \\    |                            -> n! leaves
     [1,2][1,3][2,3]
     /
  [1,2,3]
    2^n = 8 leaves

DRY RUN subsets([1,2,3]) step-by-step (decision tree, depth-first):
    dfs(0, [])      -> record []
    j=0 -> path=[1] -> dfs(1,[1])    -> record [1]
                       j=1 -> path=[1,2] -> dfs(2,[1,2]) -> record [1,2]
                              j=2 -> path=[1,2,3] -> dfs(3,..) -> record [1,2,3]
                              undo -> [1,2]
                       undo -> [1]
                       j=2 -> path=[1,3] -> record [1,3]; undo -> [1]
                       undo -> []
    j=1 -> path=[2] -> record [2]; j=2 -> [2,3] -> record; undo
    j=2 -> path=[3] -> record [3]
    result: [[],[1],[1,2],[1,2,3],[1,3],[2],[2,3],[3]]   (8 = 2^3)  CORRECT

DRY RUN nQueens(4) — 4 rows, valid columns only, O(1) diag checks:
    row0: c=0  (cols{0}, d1{0}, d2{0})
    row1: c=0 bad(col), c=1 bad(d1:0), c=2 ok          -> place Q at (1,2)
    row2: all columns clash (2,3 via cols/diags) -> backtrack, undo (1,2)
    row1: c=3 ok                                       -> place Q at (1,3)
    row2: c=1 ok                                       -> (2,1)
    row3: all clash -> backtrack ... eventually row0 c=1 succeeds too
    2 valid boards produced.                           CORRECT
"""


def subsets(nums):
    res = []

    def dfs(i, path):
        res.append(path[:])                  # every path is a subset (COPY!)
        for j in range(i, len(nums)):
            path.append(nums[j])
            dfs(j + 1, path)                 # only elements AFTER j -> no repeats
            path.pop()

    dfs(0, [])
    return res


def permutations(nums):
    res = []

    def dfs(path, used):
        if len(path) == len(nums):
            res.append(path[:])
            return
        for i, x in enumerate(nums):
            if used[i]:
                continue
            used[i] = True
            path.append(x)
            dfs(path, used)
            path.pop()
            used[i] = False

    dfs([], [False] * len(nums))
    return res


def solve_n_queens(n):
    res = []
    cols, d1, d2 = set(), set(), set()       # column, diag (row-col), anti-diag (row+col)
    board = [["."] * n for _ in range(n)]

    def dfs(row):
        if row == n:
            res.append(["".join(r) for r in board])
            return
        for c in range(n):
            if c in cols or (row - c) in d1 or (row + c) in d2:
                continue
            cols.add(c); d1.add(row - c); d2.add(row + c)
            board[row][c] = "Q"
            dfs(row + 1)
            board[row][c] = "."
            cols.discard(c); d1.discard(row - c); d2.discard(row + c)

    dfs(0)
    return res


if __name__ == "__main__":
    assert subsets([1, 2, 3]) == [[], [1], [1, 2], [1, 2, 3], [1, 3], [2], [2, 3], [3]]
    assert len(subsets([1, 2, 3, 4])) == 16
    assert len(permutations([1, 2, 3])) == 6
    assert len(permutations([1, 2, 3, 4])) == 24
    assert len(solve_n_queens(4)) == 2
    assert len(solve_n_queens(8)) == 92
    print("Backtracking: all dry-run cases pass. Exponential worst case; undo = correct.")
```

### 09-dp-classics.py

```python
"""
09 · DP CLASSICS — climbing stairs, coin change, longest increasing subsequence

The 4-step machine (see _ALGORITHMS/06):
  1. define dp[i]  2. recurrence  3. base  4. fill order.

CLIMBING STAIRS:  dp[i] = dp[i-1] + dp[i-2]  (1-step + 2-step)
  n=4: 1,1,2,3,5 -> 5 ways.   O(n) time, O(1) space (only 2 vars needed).

COIN CHANGE [1,2,5] amount 11:
  dp[0]=0
  dp[1]=1  dp[2]=1  dp[3]=2  dp[4]=2  dp[5]=1
  ...
  dp[11] = min(dp[10]+1, dp[9]+1, dp[6]+1) = min(3,4,3) = 3  (5+5+1)
  O(amount * #coins), O(amount) space.

LIS [10,9,2,5,3,7,101,18]:
  dp[i] = 1 + max(dp[j]) for j<i with nums[j] < nums[i]
  dp => [1,1,1,2,2,3,4,4] -> answer 4  ([2,5,7,101] or [2,3,7,18])
  O(n^2) naive; patience-sorting (below) achieves O(n log n).

DRY RUN climb_stairs(4) (a,b run as prev two values):
    init a=1,b=1 (dp0,dp1)
    iter2: a,b = b, a+b = 1,2
    iter3: a,b = 2,3
    iter4: a,b = 3,5   -> return b = 5   (1+1+1+1,1+1+2,1+2+1,2+1+1,2+2)  CORRECT

DRY RUN coin_change([1,2,5], 11) (dp = min coins per amount):
    dp[0]=0
    a=1 -> min(inf, dp0+1)=1 ; a=2 -> min(inf, dp1+1, dp0+1)=1
    a=3 -> dp2+1=2, dp1+1=2 -> 2 ; a=4 -> 2 ; a=5 -> 1
    a=6 -> dp5+1=2, dp4+1=3, dp1+1=2 -> 2
    a=7 -> 2 (5+2) ; a=8 -> 3-> dp3+1=3, dp6+1=3 -> 3... wait dp[6]=2 so 3? no:
    a=11 -> dp10+1, dp9+1, dp6+1. dp10=2 (5+5), dp9=3 (5+2+2), dp6=2 (5+1)
         -> min(3,4,3) = 3   (5+5+1)                                       CORRECT

DRY RUN lis_nlogn [10,9,2,5,3,7,101,18] (patience tails array):
    x=10 -> tails=[10]
    x=9  -> bisect_left([10],9)=0 -> tails=[9]
    x=2  -> tails=[2]
    x=5  -> bisect_left([2],5)=1 -> tails=[2,5]
    x=3  -> bisect_left([2,5],3)=1 -> tails=[2,3]
    x=7  -> tails=[2,3,7]
    x=101-> tails=[2,3,7,101]
    x=18 -> bisect_left(...,18)=3 -> tails=[2,3,7,18]
    len = 4                                                               CORRECT
"""

import bisect


def climb_stairs(n):
    a = b = 1
    for _ in range(2, n + 1):
        a, b = b, a + b
    return b


def coin_change(coins, amount):
    INF = float("inf")
    dp = [INF] * (amount + 1)
    dp[0] = 0
    for a in range(1, amount + 1):
        for c in coins:
            if a >= c:
                dp[a] = min(dp[a], dp[a - c] + 1)
    return dp[amount] if dp[amount] != INF else -1


def lis_n2(nums):
    if not nums:
        return 0
    dp = [1] * len(nums)
    for i in range(len(nums)):
        for j in range(i):
            if nums[j] < nums[i]:
                dp[i] = max(dp[i], dp[j] + 1)
    return max(dp)


def lis_nlogn(nums):
    tails = []
    for x in nums:
        i = bisect.bisect_left(tails, x)
        if i == len(tails):
            tails.append(x)
        else:
            tails[i] = x
    return len(tails)


if __name__ == "__main__":
    assert climb_stairs(1) == 1
    assert climb_stairs(2) == 2
    assert climb_stairs(4) == 5
    assert coin_change([1, 2, 5], 11) == 3
    assert coin_change([2], 3) == -1
    assert coin_change([1], 0) == 0
    assert lis_n2([10, 9, 2, 5, 3, 7, 101, 18]) == 4
    assert lis_nlogn([10, 9, 2, 5, 3, 7, 101, 18]) == 4
    assert lis_nlogn([0, 8, 4, 12, 2]) == 3
    print("DP classics: all dry-run cases pass.")
```

### 10-graph-algorithms.py

```python
"""
10 · GRAPH ALGORITHMS — BFS/DFS, topological sort (Kahn), Dijkstra, Union-Find

All are O(V+E) except Dijkstra O(E log V) with a heap, and union-find ~O(alpha).

BFS shortest path in UNWEIGHTED graph is shortest because nodes are discovered in
non-decreasing distance order (level order).  State that invariant in interviews.

DIJKSTRA greedy proof: when (d,u) is popped it is the smallest key in the heap;
because all weights are non-negative, any alternative route to u costs >= d.

DRY RUN bfs_shortest graph {0:[1,2],1:[3],2:[3],3:[]} start 0 target 3:
    q=[(0,0)]  pop (0,0): neighbor 1 (d1), 2 (d1) -> q=[(1,1),(2,1)]
    pop (1,1): neighbor 3 -> q dist 2 -> q=[(2,1),(3,2)]
    pop (2,1): neighbor 3 already seen -> skip
    pop (3,2): == target -> return 2                                CORRECT

DRY RUN topo_sort(4, edges[(0,1),(0,2),(1,3),(2,3)]):
    indeg=[0,1,1,2] ; q=[0]
    pop 0: order=[0] ; indeg(1)->0 indeg(2)->0 -> q=[1,2]
    pop 1: order=[0,1] ; indeg(3)->1
    pop 2: order=[0,1,2] ; indeg(3)->0 -> q=[3]
    pop 3: order=[0,1,2,3] ; len==4 -> valid order                 CORRECT

DRY RUN dijkstra adj=[(1,1),(2,4)],[(3,2)],[(3,1)],[]  src 0:
    push (0,0) ; pop (0,0): dist1=1, dist2=4 -> pq=[(1,1),(4,2)]
    pop (1,1): nd=3 < inf -> dist3=3 -> pq=[(3,3),(4,2)]
    pop (3,3): no neighbors
    pop (4,2): nd to 3 = 5 but 5 > dist3=3 -> skip
    dist = [0,1,4,3]                                                CORRECT

DRY RUN num_connected(4, edges[(0,1),(2,3)]):
    u(0,1): roots {0,1} ; u(2,3): roots {2,3}
    find(0)=0, find(1)=0, find(2)=2, find(3)=2 -> 2 distinct roots   CORRECT
"""

import heapq
from collections import deque


def bfs_shortest(graph, start, target):
    q = deque([(start, 0)])
    seen = {start}
    while q:
        node, dist = q.popleft()
        if node == target:
            return dist
        for nxt in graph.get(node, []):
            if nxt not in seen:
                seen.add(nxt)
                q.append((nxt, dist + 1))
    return -1


def topo_sort(num_nodes, edges):
    """edges: list of (from, to). Returns valid order or [] if cycle."""
    indeg = [0] * num_nodes
    adj = [[] for _ in range(num_nodes)]
    for f, t in edges:
        adj[f].append(t)
        indeg[t] += 1
    q = deque([i for i in range(num_nodes) if indeg[i] == 0])
    order = []
    while q:
        u = q.popleft()
        order.append(u)
        for v in adj[u]:
            indeg[v] -= 1
            if indeg[v] == 0:
                q.append(v)
    return order if len(order) == num_nodes else []


def dijkstra(adj_weighted, src):
    """adj_weighted: list of (neighbor, weight). Returns list of distances."""
    INF = float("inf")
    dist = [INF] * len(adj_weighted)
    dist[src] = 0
    pq = [(0, src)]
    while pq:
        d, u = heapq.heappop(pq)
        if d > dist[u]:
            continue
        for v, w in adj_weighted[u]:
            nd = d + w
            if nd < dist[v]:
                dist[v] = nd
                heapq.heappush(pq, (nd, v))
    return dist


class UnionFind:
    def __init__(self, n):
        self.parent = list(range(n))
        self.rank = [0] * n

    def find(self, x):
        if self.parent[x] != x:
            self.parent[x] = self.find(self.parent[x])   # path compression
        return self.parent[x]

    def union(self, a, b):
        ra, rb = self.find(a), self.find(b)
        if ra == rb:
            return False
        if self.rank[ra] < self.rank[rb]:
            self.parent[ra] = rb
        elif self.rank[ra] > self.rank[rb]:
            self.parent[rb] = ra
        else:
            self.parent[rb] = ra
            self.rank[ra] += 1
        return True


def num_connected(n, edges):
    uf = UnionFind(n)
    for a, b in edges:
        uf.union(a, b)
    return len({uf.find(i) for i in range(n)})


if __name__ == "__main__":
    g = {0: [1, 2], 1: [3], 2: [3], 3: []}
    assert bfs_shortest(g, 0, 3) == 2

    assert topo_sort(4, [(0, 1), (0, 2), (1, 3), (2, 3)]) == [0, 1, 2, 3]
    assert topo_sort(3, [(0, 1), (1, 2), (2, 0)]) == []      # cycle

    adj = [[(1, 1), (2, 4)], [(3, 2)], [(3, 1)], []]
    assert dijkstra(adj, 0) == [0, 1, 4, 3]

    assert num_connected(4, [(0, 1), (2, 3)]) == 2
    assert num_connected(3, [(0, 1), (1, 2)]) == 1
    print("Graph algorithms: all dry-run cases pass.")
```

### 11-heap-problems.py

```python
"""
11 · HEAP PROBLEMS — kth largest, top-k frequent, merge k sorted lists

Heap ops: peek O(1), insert/delete-min O(log n). Build from array O(n).

KTH LARGEST with a min-heap of size k: push every element; if heap > k, pop min.
    The heap always holds the k LARGEST seen so far; its root (minimum of those)
    is exactly the k-th largest.   nums=[3,2,1,5,6,4], k=2:
push 3 -> [3]; push 2 -> [2,3]; push 1 -> [1,2,3] pop -> [2,3]
    push 5 -> [2,3,5] pop -> [3,5]; push 6 -> [3,5,6] pop -> [5,6]
    push 4 -> [4,5,6] pop -> [5,6]   root = 5   O(n log k)

DRY RUN kth_largest [3,2,1,5,6,4], k=2 (min-heap capped at 2):
    x=3 -> heap=[3]
    x=2 -> push [2,3] (len=2)
    x=1 -> push [1,2,3] -> over k -> pop 1 -> [2,3]
    x=5 -> push [2,3,5] -> pop 2 -> [3,5]
    x=6 -> push [3,5,6] -> pop 3 -> [5,6]
    x=4 -> push [4,5,6] -> pop 4 -> [5,6]
    heap[0]=5  (heap = the 2 largest; min of them = 2nd largest)     CORRECT

DRY RUN merge_k_sorted [[1,4,5],[1,3,4],[2,6]]:
    heap=[(1,0,0),(1,1,0),(2,2,0)] -> heapify
    pop (1,0,0) -> out=[1]; push (4,0,1)
    pop (1,1,0) -> out=[1,1]; push (3,1,1)
    pop (2,2,0) -> out=[1,1,2]; push (6,2,1)
    pop (3,1,1) -> out=[1,1,2,3]; push (4,1,2)
    pop (4,0,1) -> out=[1,1,2,3,4]; push (5,0,2)
    pop (4,1,2) -> out=[1,1,2,3,4,4]
    pop (5,0,2) -> out=[1,1,2,3,4,4,5]
    pop (6,2,1) -> out=[1,1,2,3,4,4,5,6]                          CORRECT
"""

import heapq
from collections import Counter


def kth_largest(nums, k):
    heap = []
    for x in nums:
        heapq.heappush(heap, x)
        if len(heap) > k:
            heapq.heappop(heap)
    return heap[0]


def top_k_frequent(nums, k):
    cnt = Counter(nums)
    return heapq.nlargest(k, cnt.keys(), key=cnt.get)


def merge_k_sorted(lists):
    heap = [(lst[0], i, 0) for i, lst in enumerate(lists) if lst]
    heapq.heapify(heap)
    out = []
    while heap:
        val, li, ei = heapq.heappop(heap)
        out.append(val)
        if ei + 1 < len(lists[li]):
            heapq.heappush(heap, (lists[li][ei + 1], li, ei + 1))
    return out


if __name__ == "__main__":
    assert kth_largest([3, 2, 1, 5, 6, 4], 2) == 5
    assert kth_largest([3, 2, 3, 1, 2, 4, 5, 5, 6], 4) == 4
    assert top_k_frequent([1, 1, 1, 2, 2, 3], 2) == [1, 2]
    assert merge_k_sorted([[1, 4, 5], [1, 3, 4], [2, 6]]) == [1, 1, 2, 3, 4, 4, 5, 6]
    print("Heap problems: all dry-run cases pass.")
```

### 12-bit-tricks.py

```python
"""
12 · BIT TRICKS — single number (XOR), count bits (DP), power of two

XOR properties: a ^ a = 0, a ^ 0 = a, commutative.
  XOR-ing an array with exactly one unpaired element cancels all pairs -> the survivor.

SINGLE NUMBER [4,1,2,1,2]:  0^4=4 ^1=5 ^2=7 ^1=6 ^2=4 -> 4

COUNTING BITS dp[i] = dp[i >> 1] + (i & 1)
  i:      0 1 2 3 4 5
  dp:     0 1 1 2 1 2       (shift-right removes last bit; add parity)

POWER OF TWO: x has exactly one set bit; x & (x-1) clears the lowest bit -> 0.

DRY RUN single_number [4,1,2,1,2] (XOR cancels pairs):
    res=0 ^4=4 ^1=5 ^2=7 ^1=6 ^2=4  -> 4   (pairs 1,1 and 2,2 canceled)  CORRECT

DRY RUN count_bits(5) with dp[i]=dp[i>>1]+(i&1):
    i=1: dp[0]+1=1 ; i=2: dp[1]+0=1 ; i=3: dp[1]+1=2
    i=4: dp[2]+0=1 ; i=5: dp[2]+1=2
    -> [0,1,1,2,1,2]                                                   CORRECT

DRY RUN missing_number([3,0,1]) (XOR with indices + n):
    res=0 ^(0^3)=3 ^(1^0)=2 ^(2^1)=1 → finally ^3(=len) -> 2            CORRECT
"""


def single_number(nums):
    res = 0
    for x in nums:
        res ^= x
    return res


def count_bits(n):
    dp = [0] * (n + 1)
    for i in range(1, n + 1):
        dp[i] = dp[i >> 1] + (i & 1)
    return dp


def is_power_of_two(x):
    return x > 0 and (x & (x - 1)) == 0


def hamming_distance(a, b):
    x = a ^ b
    cnt = 0
    while x:
        x &= x - 1          # popcount: clears lowest set bit each time
        cnt += 1
    return cnt


def missing_number(nums):
    res = 0
    for i, v in enumerate(nums):
        res ^= i ^ v
    return res ^ len(nums)   # XOR with n after the loop


if __name__ == "__main__":
    assert single_number([4, 1, 2, 1, 2]) == 4
    assert single_number([2, 2, 1]) == 1
    assert count_bits(5) == [0, 1, 1, 2, 1, 2]
    assert count_bits(2) == [0, 1, 1]
    assert is_power_of_two(1) is True
    assert is_power_of_two(16) is True
    assert is_power_of_two(0) is False
    assert is_power_of_two(3) is False
    assert hamming_distance(1, 4) == 2    # 0b001 vs 0b100
    assert missing_number([3, 0, 1]) == 2
    print("Bit tricks: all dry-run cases pass (all O(n), O(1) where noted).")
```
