# 🗺️ DSA to FAANG — One File, Full Course (Java)

<a id="dsa-to-faang-course"></a>

**From zero to FAANG interview readiness in one self-contained document — in Java.** Foundations → thinking → data structures → algorithms → interview craft → question bank → **24 verified Java reference solutions**.

Every diagram is rendered inline as hand-drawn-style SVG (the Excalidraw pastel+hachure look). Every module ends with a **🗣️ interviewer Q&A** box — the exact questions interviewers ask and the model answers. Every Java solution runs under `java -ea` assertions via `bash _JAVA/selftest.sh`.

> **Reading order is the order of this document — everything lives here.** The repo keeps only two support folders: `_JAVA/` (24 verified, runnable solutions + `selftest.sh`) and `_DIAGRAMS/` (hand-drawn Excalidraw sources + the inline SVGs above). There are no other content folders — this file is the complete course.
>
> **How to use:** read top-to-bottom twice. First pass — get the shape. Second pass — implement each data structure and algorithm yourself in Java before opening the reference solution at the bottom. Then drill the question bank and, per problem, the 🗣️ Q&A.

---

## Table of Contents

1. [Roadmap · Build Sequence](#roadmap--build-sequence)
2. [Phase 1 · Foundations](#phase-1--foundations) — Complexity ✅, Complexity Mastery ✅, Recursion ✅ *(each + 🗣️ Q&A)*
3. [Phase 2 · How to Think](#phase-2--how-to-think) — S.H.A.R.P. ✅, Pattern Recognition ✅
4. [Phase 3 · Data Structures](#phase-3--data-structures) — Arrays, Strings, Hash Maps, Linked Lists, Stacks & Queues, Heaps, Trees, Graphs, Trie, Union-Find, Matrix/2D Traversal
5. [Phase 4 · Algorithms](#phase-4--algorithms) — Two Pointers, Sliding Window, Binary Search, Backtracking, Greedy, DP, Graph Algorithms, Sorting & Searching, Bit Manipulation, Math Tricks
6. [Phase 5 · The Interview](#phase-5--the-interview) — How to Answer, Dry-Run, Company Breakdown, Interviewer Psychology, Behavioral, Question Bank, **The Java Edge**
7. [Reference Solutions · 12 Verified (Java)](#reference-solutions-12-verified)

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
2. For your target company, re-solve its **top 20 tagged questions** ([question bank](#sec-company-question-bank)).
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


<details>
<summary><b>The interviewer will ask these about Time & Space Complexity — open all, know the answers cold</b></summary>

**Q: "What's the time complexity of your solution and why?"**
A: State the final complexity FIRST, then derive it from the work being done. "It's O(n) because each of the n elements is processed a constant number of times — the inner `while` only advances the index, so the total is bounded by n." Don't just name-drop Big-O; prove you know *where the work comes from*.

**Q: "You said O(n log n) — derive it."**
A: "The algorithm halves the problem (log n levels) and does O(n) work per level, so n · log n total. Merge sort is the canonical example." Being able to *derive* (not memorize) is the whole point of this module.

**Q: "What's the difference between O(n), O(n log n) and O(n²) in real terms?"**
A: "For n = 1e6: O(n) is instant, O(n log n) is ~20M ops (fine), O(n²) is 1e12 ops (hours). The rule of thumb: keep operations under ~1e8."

**Q: "What is amortized O(1) — give an example?"**
A: "A dynamic array (ArrayList). Most appends cost 1, but when the array doubles, one append copies all existing elements. Across n appends the copies total 1+2+4+...+n/2 = n-1, so each append is *amortized* O(1), even though a single append can be O(n)." (This is the exact Stack Overflow question interviewers reuse.)

**Q: "Is O(2^n) acceptable for a 2-billion-item input?"**
A: "No — at ~25 items you've already blown the 1e8 budget. But with heavy pruning or if n is provably tiny (n ≤ 20), backtracking can still be the intended answer."

**Q: "Space complexity — why does recursion use O(h) not O(n)?"**
A: "Each stack frame holds a constant amount, but only the active call chain exists at once. That's the tree depth h (worst case n for a skew tree). Iterative versions drop it to O(1)."

</details>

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



<details>
<summary><b>The interviewer will ask about Complexity Mastery — amortized analysis & tight bounds</b></summary>

**Q: "Prove to me that your O(n) solution with an inner while-loop is actually O(n)."**
A: "The inner `while` doesn't restart from scratch each time — every element can be *removed* at most once, and the pointer only advances. So across the whole run the inner loop executes ≤ n times total, not n times per outer iteration. Sliding window and two-pointer rely on this exact argument."

**Q: "What is the difference between best, average, and worst case? Which do we report?"**
A: "Worst case is what we report — it's the guarantee. Best case (already sorted) misleads. Average case (e.g. quicksort O(n log n)) is useful practically but the worst case O(n²) is what we must tolerate."

**Q: "Explain the master theorem for divide-and-conquer recurrences."**
A: "For T(n) = a·T(n/b) + O(n^d): if d > log_b(a), T = O(n^d); if d == log_b(a), T = O(n^d log n); if d < log_b(a), T = O(n^(log_b a)). Merge sort: a=2, b=2, d=1 → d==log_b(a) → O(n log n)."

**Q: "Why do we drop constants and lower-order terms?"**
A: "Big-O describes *growth rate*, not timer values. 3n and 100n both double when n doubles. Constants are machine-specific; the growth class is portable, which is exactly what interviewers compare."

**Q: "What does Ω and Θ mean and when would you use them?"**
A: "Ω is a lower bound (best case growth), Θ is a tight bound (matched upper + lower). Θ(n) means the runtime is *both* O(n) and Ω(n) — it's what you claim when you can prove the algorithm must touch every input."

</details>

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


<details>
<summary><b>The interviewer will ask about Recursion — the gateway skill</b></summary>

**Q: "Walk me through your recursion — what's the base case and why is it correct?"**
A: "The base case is the smallest input that returns directly without recursing. I trust the recursive call to return the correct answer for a *smaller* input, then combine it for the current input. For factorial: base = 1, recursive = n·fact(n-1)."

**Q: "What happens if there's no base case?"**
A: "Infinite recursion — the call stack grows until StackOverflowError. In production Java that's a crash; in an interview it signals you skipped the most important part."

**Q: "Draw the recursion tree for fib(4)."**
A: "If you can draw it, you can explain memoization: fib(4) calls fib(3) and fib(2); fib(3) calls fib(2) and fib(1)... The *same* fib(2) appears multiple times → that duplication is O(2^n). Caching each result turns it into O(n)."

**Q: "Iteration or recursion for a tree problem?"**
A: "Recursion mirrors the tree's structure (subtrees are just smaller trees), so it's more readable and maps to the problem. Use iteration only when stack depth is a real risk (very deep trees) or you're asked for an iterative version."

**Q: "Tail recursion — what is it and does Java optimize it?"**
A: "When the recursive call is the *last* operation and nothing needs the returned value, the frame could be reused. Java does NOT do tail-call optimization by default, so deep tail recursion still risks a stack overflow — prefer an explicit loop there."

**Q: "How much stack space does recursion use?"**
A: "O(depth). Depth is the longest call chain (tree height, or n for successive halving in loops). That's why depth-limited recursion is fine but n-deep recursion on n=1e6 is not."

</details>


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

1. **Dry run** with the trace table (see [the dry-run technique](#sec-dry-run-technique)): a column per variable, one row per state change, from the happy path through the trap.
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



<details>
<summary><b>The interviewer will ask about the Problem-Solving Framework (S.H.A.R.P.)</b></summary>

**Q: "How do you approach a problem you've never seen?"**
A: "I never code first. I (1) ask clarifying questions about input size and edge cases, (2) draw examples by hand, (3) state a brute force — even O(n²) — to prove I understand the problem, (4) find the bottleneck, (5) only then propose the optimal approach, and (6) dry-run it on my examples before writing. That order has never failed me."

**Q: "Why do you brute-force first? Isn't that a sign of weakness?"**
A: "The brute force proves I understand the problem's mechanics, gives a correctness baseline, and — critically — it exposes the *bottleneck* I need to remove. Every optimal solution is a brute force plus one insight; the interviewer is scoring the insight."

**Q: "Walk me through Two Sum as a full example of your framework."**
A: "State: can I use the same element twice? Handle the O(n²) pairs, then notice: when I'm at an element I don't need to search backward — I just need to remember *if I've seen its complement*. A HashMap turns the inner O(n) scan into O(1). O(n) time, O(n) space."

**Q: "What clarifying questions are worth asking in the first two minutes?"**
A: "Input size (dictates possible complexity), negative numbers / zeros, duplicates, sorted or not, empty inputs, and memory limits. Each answer can change the intended solution — ask before you start."

**Q: "You found the optimal solution — how do you check it under pressure?"**
A: "Dry-run on my drawn examples, including an edge case (empty, single, all-equal), and state the complexity aloud *before* writing code. If I get stuck, I verbalize what I'm thinking — silence reads as panic."

</details>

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
    A["Read the problem"] --> Q1{"Range is CONTIGUOUS?"}
    Q1 -- "yes" --> W["Sliding Window / Prefix Sum"]
    Q1 -- "no" --> Q2{"Pair or triplet sums + order?"}
    Q2 -- "yes" --> T["Two Pointers or Hash Map"]
    Q2 -- "no" --> Q2B{"2D grid / matrix?"}
    Q2B -- "yes" --> MT["Matrix traversal (see Matrix module)"]
    Q2B -- "no" --> Q3{"Minimum X such that f(X)?"}
    Q3 -- "yes" --> B["Binary Search on Answer"]
    Q3 -- "no" --> Q4{"Generate ALL possibilities?"}
    Q4 -- "yes" --> BT["Backtracking"]
    Q4 -- "no" --> Q5{"Linked structure?"}
    Q5 -- "yes" --> L["LinkedList / Tree / Graph algorithm"]
    Q5 -- "no" --> Q6{"Top-K or k-th smallest?"}
    Q6 -- "yes" --> H["Heap"]
    Q6 -- "no" --> Q7{"Subproblems overlap + optimize"}
    Q7 -- "yes" --> DP["Dynamic Programming"]
    Q7 -- "no" --> M["Bit tricks / Math / Misc"]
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

##### Matrix / 2D array
| You see | Reach for |
|---------|-----------|
| "rotate / shift grid", "spiral", "valid sudoku / board", "matrix zeroes", "grid with direction changes", "walk the board", "row/col sorted" | [Matrix module](#sec-matrix): transpose, layer peel, flags, dir pointers |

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

**Excalidraw SVG:** [`_DIAGRAMS/svg/pattern-decision.svg`](_DIAGRAMS/svg/pattern-decision.svg) · **Next:** [How to Answer — talk-track, structure, STAR, and the closing pitch](#sec-how-to-answer)

<div align="center"><img src="_DIAGRAMS/svg/pattern-decision.svg" alt="Pattern decision tree — which tool do I reach for?" width="840"/><br/><em>Pattern decision tree — which tool do I reach for?</em></div>


<details>
<summary><b>The interviewer will ask about Pattern Recognition — spotting the tool under 30 seconds</b></summary>

**Q: "How do you know when to use a sliding window vs two pointers?"**
A: "Sliding window = a *contiguous range* that must satisfy a property while extending/shrinking (subarray, substring, 'at most K'). Two pointers = comparisons *across* a sorted order (closest pair, container with most water, three-sum). If it says 'contiguous' or 'window', it's sliding; if it says 'sorted' or 'pair/triplet', it's two pointers."

**Q: "When should you reach for binary search even though the input isn't sorted?"**
A: "Whenever the answer is a number and the predicate 'is X feasible/monotone?' is a monotone staircase. E.g., 'minimum capacity so that I can ship in ≤ D days'. More capacity never hurts → monotone → binary search on the answer."

**Q: "'Find all ways / all subsets' — what's your immediate instinct?"**
A: "Backtracking. 'Generate ALL' is the trigger word. If I also see overlapping sub-calls with min/max/count, it's likely DP. If the number of possibilities is astronomically large but n is tiny (≤ 20), backtracking with pruning is intended."

**Q: "How do you choose between a HashSet, HashMap, and a heap for duplicates/top-k?"**
A: "Existence check → HashSet. Value → mapped value (counts, indices, groups) → HashMap. 'k-th / top-k smallest-largest' → heap. Frequency-counting is usually HashMap first, then a heap for extraction."

**Q: "What five patterns cover the majority of FAANG problems?"**
A: "(1) Hash-map/store-what-you-see, (2) two-pointers, (3) sliding-window, (4) binary-search-on-answer, (5) backtracking/DP for optimization. Recognize those five and you've categorized most of what you'll meet."

</details>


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
| "contiguous subarray + property" | Sliding window / prefix sum | [sliding window](#sec-sliding-window) |
| "pair/triplet sums to target" | Sort + two pointers / hash set | [two pointers](#sec-two-pointers) |
| "sorted array" | Binary search / two pointers | [binary search](#sec-binary-search) |
| "find most/least frequent" | Hash map + counting | [hash maps](#sec-hash-maps) |
| "in-place, O(1) space" | Two pointers, overwrite | [two pointers](#sec-two-pointers) |
| "rotated / shifted / peak / search" | Modified binary search | [binary search](#sec-binary-search) |
| "subarray sum / cumulative" | Prefix sums | below |
| "smallest/largest k" | Heap / quickselect | [heaps](#sec-heaps) |
| "duplicates" | Set / dict / sort | [hash maps](#sec-hash-maps) |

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

<details>
<summary><b>The interviewer will ask about Arrays — your most-used structure</b></summary>

**Q: "Arrays vs ArrayList in Java — when would you pick each?"**
A: "Array: fixed size, primitive types, O(1) random access, no overhead. ArrayList: auto-resizing (amortized O(1) append), generic objects, useful when size is unknown. For a known cap and primitives, prefer arrays; for dynamic growth in problems, ArrayList."

**Q: "Why is array access O(1)?"**
A: "An array is a contiguous block of memory. Element i lives at `base + i · elementSize` — one multiplication and one add, no traversal. That's the whole reason arrays are the canvas for fast problems."

**Q: "What's the cost of inserting at the beginning of an array vs a linked list?"**
A: "Array: O(n) — everything shifts right (and the array may resize). Linked list: O(1) with a head pointer. Arrays trade cheap random access for expensive head insertion."

**Q: "How do you remove duplicates from a sorted array in place without extra space?"**
A: "Two pointers: a 'writer' index and a 'reader'. Reader scans; when a value differs from the last written, write it forward and advance both. O(n) time, O(1) space. This is the classic 'in-place compaction' pattern."

**Q: "Two sum but the array is sorted — do better than a HashMap?"**
A: "Two pointers: left = 0, right = n-1. If sum < target move left up; if sum > target move right down. O(n) time, O(1) space — better than the hash map's O(n) space. The interviewer is testing whether you notice sortedness changes the tool."

**Q: "How do you find the majority element (appears > n/2 times) in O(n) time and O(1) space?"**
A: "The Boyer–Moore voting algorithm: keep a candidate and a counter. When the counter hits 0, adopt the current element. Since the majority survives net, the leftover candidate is the majority — a second pass confirms. This is a pure-array insight question."

</details>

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

#### 6. Substring search — KMP and the rolling hash (when `indexOf` isn't the answer)

Java's `String.indexOf` already runs an optimized search, so most interviews never need you to hand-roll pattern matching. But "implement strStr / find a pattern in a text" still shows up as a *better-than-O(n·m)* challenge, and it's the two-algorithm battle you should be able to name:

- **KMP (Knuth–Morris–Pratt)** — O(n + m) worst case. Preprocesses the *pattern* into an LPS ("longest proper prefix = suffix") table; when a match fails at position *j*, slide the pattern to `lps[j-1]` instead of restarting at 1. One pass over the text with no backtracking. The LPS table is the "aha" interviews probe — building it is a mini string-matching on the pattern itself.
- **Rolling hash (Rabin–Karp)** — O(n + m) average, O(n·m) worst case. Sliding-window hashing: advance the window by *removing the left char* and *adding the right char* using modular arithmetic (`newHash = ((hash − left·base^(len−1)) · base + right) mod P`). Compare hashes; only on a hash hit do you verify the actual substring (that's what kills the worst case). This is the same hashing heart behind **Repeated DNA Sequences**, **Longest Duplicate Substring**, and plagiarism/matching engines. Pick a base > alphabet size and a large prime modulus (e.g. `1_000_000_007`) to keep collisions rare.

**Interview tell:** the moment you hear "match a pattern" or "find the same substring twice", name KMP (deterministic, guarantees O(n+m)) vs rolling hash (builds the "string fingerprint" you can reuse) and state the trade-off in one line.

---

#### 7. String problems from the bank (signal → approach table)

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

<details>
<summary><b>The interviewer will ask about Strings — the immutability trap & character tricks</b></summary>

**Q: "Strings are immutable in Java — what does that mean for performance?"**
A: "Every + or substring creates a NEW String object (copy). Concatenating n times in a loop is O(n²) total work. Use StringBuilder — it's a mutable buffer with O(1) average append. This is a top-3 Java interview question."

**Q: "How do you count character frequencies efficiently?"**
A: "An int[26] (for lowercase letters) or int[128] (ASCII) — O(1) space constant, O(n) time. No HashMap needed for small alphabets, and it's faster. `freq[s.charAt(i) - 'a']++`. This is the single most-used string trick."

**Q: "How do you check if two strings are anagrams without sorting?"**
A: "Count frequencies into an int[26]; increment for s, decrement for t; all must be 0. O(n) time, O(1) space (constant alphabet) — better than sort's O(n log n)."

**Q: "What's the difference between ==, .equals, and .compareTo on Strings?"**
A: "`==` compares object references, not content — a classic bug. `.equals()` compares content. `.compareTo()` gives a lexicographic ordering (negative/zero/positive). Never use `==` for string content."

**Q: "Why is a given string anagram group easy with a HashMap?"**
A: "Because anagrams share a *canonical key*. Sort each string ('eat' → 'aet') OR count chars into an int[26] and use that array as the key (as a List). Group by key into a map of lists. That's group-anagrams — the canonical hash-map-on-a-key problem."

**Q: "Longest palindromic substring — what's the intuitive approach?"**
A: "Expand around center: every palindrome has a center (single char or pair); expand outward while characters match. O(n²) time, O(1) space — and it's easier to explain and dry-run than the O(n) Manacher's algorithm, which interviewers rarely require."

</details>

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

<details>
<summary><b>The interviewer will ask about Hash Maps & Sets — the #1 interview weapon</b></summary>

**Q: "Why is HashMap.get O(1) — how does hashing work?"**
A: "Your key's hashCode() maps to a bucket. If collisions are rare, you jump straight to the bucket — no scanning. Worst case (all keys collide) degrades to O(n), but a good hash function spreads entries, so it's O(1) amortized."

**Q: "HashMap vs TreeMap vs LinkedHashMap — when is each right?"**
A: "HashMap: fastest, no order. TreeMap: keys *sorted* (Red-Black tree), O(log n) ops — for range queries. LinkedHashMap: *insertion order* preserved — for LRU cache. Say this with use cases; it shows Java fluency."

**Q: "HashSet vs HashMap — what's the difference?"**
A: "HashSet stores only keys (backed by a HashMap with a dummy value) — for membership. HashMap stores key→value pairs. Decide: do you need just 'have I seen X?' or 'what value maps to X?'"

**Q: "How do you make a class usable as a HashMap key?"**
A: "Override equals() AND hashCode() consistently — equal objects MUST have equal hash codes, or lookups break. In interviews, prefer immutable keys (Integer, String) and avoid this trap entirely."

**Q: "When would a hash map NOT be the right answer?"**
A: "When you also need order (use a sorted structure or array), when keys are a tiny known set (int[26] beats HashMap), or when memory is extremely tight. Also beware: hash maps blow up space — for a sorted array, two pointers give the same time with O(1) space."

**Q: "Palindrome permutation — 'can these characters form a palindrome?'"**
A: "Count frequencies. A palindrome allows at most ONE character with an odd count. If the odd-count total ≤ 1, it's a permutation of a palindrome. Pure frequency reasoning — a favourite warm-up."

</details>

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


<details>
<summary><b>The interviewer will ask about Linked Lists — pointer chess</b></summary>

**Q: "Why use a dummy/sentinel head?"**
A: "Removing (or inserting before) the FIRST node ordinarily needs a special case for `head`. A dummy node means every operation works identically — you operate on dummy.next and read dummy.next at the end. It deletes a whole class of edge-case bugs."

**Q: "Slow/fast pointer — why does it find the middle?"**
A: "Fast moves 2 steps, slow moves 1. When fast reaches the end (k steps), slow has covered k steps = half the list — the middle. Same trick finds the n-th from the end (offset) and detects cycles (they meet if a cycle exists)."

**Q: "Reverse a linked list — why do you save next first?"**
A: "`cur.next = prev` destroys the forward link; the next iteration needs the ORIGINAL cur.next to advance. If you don't snapshot `next` before rewiring, you lose the rest of the list. That single save-before-break is the most-asked micro-rule."

**Q: "Iterative vs recursive reversal — trade-offs?"**
A: "Iterative: O(1) extra space, three-pointer dance. Recursive: more elegant, but O(n) call-stack space and can overflow on long lists. Give iterative first, mention recursive is the O(n)-space follow-up."

**Q: "How do you detect a cycle AND find where it starts?"**
A: "Floyd's tortoise-hare finds the *meeting point* (proves a cycle exists). Then reset slow to head and advance BOTH one step at a time — they meet at the cycle's entry. Distance from head to entry = distance from the meeting point to entry. Say the proof; crediting Floyd's algorithm lands well."

**Q: "Merging two sorted lists — iterative answer??"**
A: "Dummy head + a 'mergeTo' pointer. At each step attach the smaller current head and advance its list. O(lenA + lenB). This is Amazon's recursive-vs-iterative favorite."

</details>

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

##### 3.4 Longest Valid Parentheses — the "index-anchored stack" (the hard follow-up)

**Problem:** length of the longest substring of *valid* balanced `()` from a string like `)()())` → 4.

**Why the naive validator fails it:** the simple push/pop check only answers "is this the whole thing valid?" For the *longest run* you must also remember **where each unmatched `(` sat** — and **seed the stack with a sentinel index `-1`** so there's always a base under the current run:

```
stack = [-1]                 # sentinel: index BEFORE the current run
best = 0
for i, c in enumerate(s):
    if c == '(':
        stack.append(i)      # remember this '(' position
    else:
        stack.pop()          # matched — or pops the sentinel
        if not stack:
            stack.append(i)  # unmatched ')' → new baseline (run restarts)
        else:
            best = max(best, i - stack[-1])
```

**Why it works:** `stack[-1]` is always the index of the **last unmatched** character, so `i - stack[-1]` is the length of the valid run *ending at i*. After an unmatched `)`, the new baseline restarts the run — `))` gives 0, `)()())` gives 4, `(()` gives 2, `())(()()` gives 4. This "**index-anchored stack + sentinel base**" pattern is what separates LVP from a memorized `isValid`.

**O(1)-space alternative (the follow-up):** the left-to-right / right-to-left counting trick — count `(` `and` `)`, and on a mismatch **reset** the counter; do it in both directions to handle both imbalances. O(n) time, O(1) space. Answer with the index-anchored stack first, then offer the counting trick as the space optimization — being able to produce both is what reads as "senior."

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

<details>
<summary><b>The interviewer will ask about Stacks & Queues + Monotonic Stack</b></summary>

**Q: "When is a stack the right data structure?"**
A: "LIFO — whenever the thing to resolve is the MOST-RECENT pending item: matching parentheses, undo, function calls, 'next greater/smaller' (a recent element blocks/matches a closer one). A queue (FIFO) is for processing in arrival order: BFS, task scheduling, sliding buffers."

**Q: "What is a monotonic stack and when do you use it?"**
A: "A stack whose elements are kept in sorted order (ascending or descending). It answers 'the NEXT greater/smaller element for each index' in O(n): when a new element breaks the order, it *resolves* everything on top. 'Next Greater Element', 'Daily Temperatures', 'Largest Rectangle in Histogram'."

**Q: "Why is the monotonic stack O(n) even though it looks nested?"**
A: "Every element is pushed once and popped at most once. The while-loop's total work across the ENTIRE run is O(n) — not O(n) per element. This amortized argument is exactly what interviewers probe."

**Q: "Min Stack — how do you support getMin in O(1) alongside push/pop?"**
A: "Keep a SECOND stack tracking the current minimum: on push, push min(v, current top). Then getMin() is simply peek on the min stack — O(1), no scanning. This 'track an extra state in parallel' trick generalizes."

**Q: "Implement a Queue using two stacks?"**
A: "Keep one stack for pushes. On pop/peek, if the second stack is empty, pour ALL of the first into it (reversing order) — now the top is the front. Each element is moved at most once, so amortized O(1)."

**Q: "Why is 'balanced parentheses' a stack problem and not a counter?"**
A: "A single counter can't remember *which kind* of bracket is pending — nesting needs the order. The stack stores the expected closers, so a reaching character can be compared against the most recent expectation in O(1)."

</details>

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

<details>
<summary><b>The interviewer will ask about Heaps & Priority Queues</b></summary>

**Q: "Why is a heap 'the k-th element structure'?"**
A: "A Min-Heap always exposes its SMALLEST element at the top in O(1), and insert/remove are O(log n). For 'k-th largest', keep a MIN-heap of size k: each new element either belongs in the top-k (push, evict the smallest if size > k) or doesn't. The heap top after the scan IS the k-th largest — and you only paid O(log k) per element instead of a full sort."

**Q: "Java PriorityQueue — min-heap or max-heap?"**
A: "MIN-heap by default (smallest polled first). For a max-heap use `new PriorityQueue<>(Comparator.reverseOrder())`. Know this cold — using the wrong order is a silent bug."

**Q: "Heap vs sort vs quickselect for k-th largest?"**
A: "Sort: O(n log n) always. Heap of size k: O(n log k) — good when k is small or data streams. Quickselect: O(n) average — best when k is large relative to n. An interviewer asking this wants you to weigh k against n."

**Q: "Find the median of a data stream — how?"**
A: "Two heaps: a MAX-heap for the lower half, a MIN-heap for the upper half, keeping sizes within 1. The median is the top of the larger heap (odd count) or the average of both tops (even). Insert = O(log n), median = O(1)."

**Q: "Top K frequent elements — the two-step pattern?"**
A: "(1) HashMap<Integer,Integer> frequency, (2) keep a MIN-heap of size k sorted by frequency, or use bucket sort on counts. The 'count with a map, extract top-k with a heap' combo is one of the most repeatable patterns in coding interviews."

**Q: "What are heaps bad at?"**
A: "Finding arbitrary elements (O(n) — no index), ordering (O(n) traversal isn't sorted), and 'k-th smallest' is fine but quickselect beats it for big k. Also heaps don't support efficient 'decrease-key' in Java's PriorityQueue — mention that if probing Dijkstra."

</details>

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

**Excalidraw SVG:** [`_DIAGRAMS/svg/tree-traversals.svg`](_DIAGRAMS/svg/tree-traversals.svg)


<div align="center"><img src="_DIAGRAMS/svg/tree-traversals.svg" alt="Tree traversal orders on one small tree" width="840"/><br/><em>Tree traversal orders on one small tree</em></div>


<details>
<summary><b>The interviewer will ask about Trees & BST — the most-asked structure</b></summary>

**Q: "Why is a tree recursive by nature?"**
A: "Every subtree IS a smaller tree with the same structure. That recursion — solve the root, recurse left/right — matches pre/in/post-order traversal and is why recursive solutions read so naturally for trees."

**Q: "What are the three DFS traversal orders and when does each shine?"**
A: "Preorder (root first): copy/serialize a tree. Inorder (left, root, right): SORTED order on a BST — verification and 'k-th smallest'. Postorder (children first): delete a tree, compute-from-subtrees, and any 'gather answers from children upward' problem."

**Q: "Why is inorder on a BST sorted?"**
A: "A BST guarantees left < root < right at every node, so recursively visiting left → root → right yields an ascending walk. This single fact powers 'validate BST', 'k-th smallest', and 'bst to sorted list'."

**Q: "BFS vs DFS on a tree — when level-order?"**
A: "BFS (queue) is mandatory when the answer is *by depth* — 'right side view', 'minimum depth' (first leaf at level k), 'zigzag level order'. DFS is for path/property problems where depth order doesn't matter."

**Q: "What's the height of a tree, and how do you compute it recursively?"**
A: "height = 1 + max(height(left), height(right)), base case null → 0 (or -1 by your definition — say which). This is a postorder computation: children answer first. Also the runtime — O(n) since each node visited once; the space is O(h) for the recursion stack."

**Q: "Validate that a tree is a BST — the recursion and its trap?"**
A: "Pass down the allowable (min, max) range: left child must lie in (min, root), right in (root, max). Recursively tighten. The common trap is checking only immediate children — you must carry the range through the whole path, because a right-descendant can be smaller than an ancestor."

</details>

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
├─ 2-colorable / no odd cycle ......... Bipartite check (BFS/DFS coloring)
└─ All paths / permutations on graph .. DFS + backtracking
```

**Bipartite detection (2-coloring).** Can the graph's nodes be split into two sets with no edge inside a set? That is exactly "can every node be colored A/B so neighbors differ" — an alternating BFS/DFS coloring. Run on each uncolored node (the graph may be disconnected): color the source A, then every neighbor gets the opposite color; if a neighbor is already colored and it equals the current node's color, there's an odd cycle and the answer is *no*. This is the engine behind **Possible Bipartition** (LeetCode 886), **Is Graph Bipartite?** (785), and the "enemy/pair constraints" family. O(V + E) time, O(V) space; the DFS version doubles as the cycle-checker mentioned in the Q&A below.

---

#### 8. Interview talk-track (graph)

> "Let me model this as a graph: each course is a node, and a prerequisite is a directed edge. I need an order where every edge points forward — that's a topological sort. I'll compute in-degrees, start from all zero-in-degree nodes, and process with a queue; if I can't visit all V nodes there's a cycle, so it's impossible. Complexity: each edge and vertex handled once — O(V + E) time, O(V) space for the adjacency list and in-degree array."

---

**Excalidraw SVG:** [`_DIAGRAMS/svg/bfs-dfs.svg`](_DIAGRAMS/svg/bfs-dfs.svg) · **Next:** [Trie (Prefix Tree) — prefix matching in O(length)](#sec-trie)

<div align="center"><img src="_DIAGRAMS/svg/bfs-dfs.svg" alt="BFS vs DFS on the same graph" width="840"/><br/><em>BFS vs DFS on the same graph</em></div>


<details>
<summary><b>The interviewer will ask about Graphs — Google's favorite domain</b></summary>

**Q: "How do you model a problem as a graph?"**
A: "Find the NODES (states/positions) and the EDGES (legal moves/transitions). Number of Islands: each '1' cell is a node, adjacency is a neighbor edge. Word Ladder: words are nodes, edges between words differing by one letter. Naming nodes and edges first is 80% of graph problems."

**Q: "BFS vs DFS — how do you choose?"**
A: "BFS (queue) if you need SHORTEST path in an unweighted graph, or anything by *level*. BFS explores in expanding shells, so the first time you reach a target it is via fewest edges. DFS (stack/recursion) for reachability, connected components, cycles, topological order, and when every path must be fully explored (backtracking)."

**Q: "Why is BFS O(V + E) — isn't there a nested loop?**"
A: "Each vertex is enqueued exactly once, and each edge is examined exactly once (from its endpoint). So V enqueues + E scans = O(V+E). The fan-out loop isn't nested per-vertex in the costly sense — the sums, not products."

**Q: "What is topological sort and how does Kahn's algorithm work?"**
A: "An ordering where every node comes after all its dependencies. Kahn's: compute in-degrees, put all 0-in-degree nodes in a queue, pop → 'schedule', decrement its neighbors' in-degrees, enqueue newly-zeroed ones. Result size < V ⟹ a cycle exists. It's BFS shaped — that's why I mentioned it under BFS."

**Q: "Dijkstra vs BFS for shortest path?"**
A: "BFS only counts edges (unweighted or uniform). Dijkstra handles WEIGHTS via a min-heap, always expanding the closest unsettled node — a greedy that's provably correct for non-negative weights. If weights are all 1, BFS is simply Dijkstra's special case in O(V+E)."

**Q: "Union-Find vs DFS counting islands?"**
A: "Both find components. DFS/BFS does a static-reachability sweep in O(V+E). Union-Find shines with DYNAMIC edges ('do A and B connect after adding these links?') with near-O(1) amortized ops. 'Number of Provinces' is usually DFS; 'Dynamic connectivity / accounts merge' begs for Union-Find."

</details>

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



<details>
<summary><b>The interviewer will ask about Tries — prefix matching in O(length)</b></summary>

**Q: "What problem does a trie solve that a hash map doesn't?"**
A: "Prefix queries. A HashMap can answer 'is 'cat' present?' in O(1), but 'find all words STARTING with 'ca'' requires scanning every key. A trie answers prefix questions in O(L) — the length of the prefix — because each level matches one character along a shared path."

**Q: "Walk through the three operations and their complexity."**
A: "Insert, search, and startsWith all walk the char-by-char path: O(L) time each, L = word length. Space is O(number of nodes × alphabet) — the price of sharing prefixes. Search-exact and search-prefix differ only in a terminal flag check."

**Q: "How would you implement word autocomplete?"**
A: "Walk the trie to the prefix node, then DFS from there collecting all terminal descendants, ranking by frequency (each node can store a count). The autocomplete cost is O(prefix) + results — no re-scanning the dictionary."

**Q: "Trie vs HashMap of prefixes?"**
A: "A HashMap of every prefix is technically possible but bloats memory (every word adds L prefixes). A trie shares prefixes structurally — space-efficient AND naturally ordered. Most interviewers want the trie because it shows structure-awareness."

**Q: "When would you NOT use a trie?"**
A: "For exact single-word lookups — a HashMap is O(1) and simpler. For tiny dictionaries — overkill. Tries shine specifically when prefix behavior (autocomplete, spell checks, word-search-in-grid) is the question."

</details>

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



<details>
<summary><b>The interviewer will ask about Union-Find — connectivity near O(1)</b></summary>

**Q: "What problem is Union-Find the natural fit for?"**
A: "Dynamic connectivity: 'do these two belong to the same component?' where components GROW by union operations. Classic: Number of Provinces, Accounts Merge, Redundant Connection, Number of Connected Components, MST (Kruskal). It answers 'connected?' in near-O(1) amortized."

**Q: "Explain path compression and union by rank — why do both matter?"**
A: "Path compression: during find, point every node on the path straight at the root — flats the tree so future finds are O(1). Union by rank: attach the *shorter* tree under the taller, keeping height logarithmic. Together they reach the near-constant amortized bound (inverse-Ackermann)."

**Q: "What does the array represent?"**
A: "parent[i] = i means i is a root; otherwise parent[i] points up the tree. find walks up until parent[x] == x. The array IS the forest — no Node objects needed. That 5-line core is why it's so interviewable."

**Q: "Take the union of two sets — what do you actually change?"**
A: "Only the root of the smaller tree points to the root of the bigger one. You never splice internal nodes — that's what keeps amortized cost near O(1). Pointing the shorter under the taller is union by rank."

**Q: "Accounts Merge or Number of Provinces — why Union-Find over BFS?"**
A: "BFS counts components in O(V+E) but needs the full adjacency built first — expensive when edges arrive dynamically. Union-Find adds edges one at a time and queries connectivity instantly, which mirrors how these problems actually present (pairwise relationships)."

</details>


<a id="sec-matrix"></a>
### 11 · Matrix / 2D-Array Traversal — rotate, spiral, walking grids

> Matrices are **arrays of arrays with a coordinate system**, and most interviewers treat them as a distinct pattern family: *"rotate/shift in place"*, *"read in a spiral"*, *"walk the grid with direction changes"*, *"check row/col/box rules"*. The pattern is the **row × col index math** — learn it once and Rotate Image, Spiral Matrix, Set Matrix Zeroes, and Valid Sudoku become mechanical.

---

#### 1. INTUITION — a grid is just 2D indexing

A matrix `M` of `R` rows × `C` cols is `M[r][c]`. The two moves you'll reuse everywhere:

```
right (+c)   down (+r)   left (-c)   up (-r)
(R,C)= (r,    c+1)   (r+1, c)   (r, c-1)   (r-1, c)
```

**The transpose trick:** `M[r][c] ↔ M[c][r]` (swap across the main diagonal) is the engine behind **Rotate Image** — rotate 90° clockwise = *transpose, then reverse each row*. Rotate 270° = *transpose, then reverse each column*. Rotate 180° = *reverse rows then reverse cols*.

**The "layer" trick:** spiral reads = peel the **outer ring** (top row → right col → bottom row reversed → left col reversed), then recurse into the inner ring. Same rings appear in rotating a matrix by 90° with O(1) extra space (swap the 4 cells of each ring).

---

#### 2. Complexities — and the derivation you'll give

- **Access** `M[r][c]`: O(1) — in Java it's an `int[][]` (one pointer to `R` arrays, each an allocation); row-major order means consecutive columns are cache-adjacent.
- **Traverse all cells:** O(R·C) — you MUST touch every cell to read a matrix.
- **In-place transforms:** O(R·C) time, O(1) extra space *when* you can do ring/cell swaps (rotate, transpose). Anything needing a visited set or output matrix is O(R·C) space.

**Talk track:** *"A matrix problem is O(R·C) — I have to visit every cell. The trick is making the passes structured so each cell is touched a constant number of times (one pass = count, two passes = prefix sums) and the transform is in-place."*

---

#### 3. THE SIGNAL TABLE (problem → approach)

| Problem | Signal | Approach |
|---------|--------|----------|
| Rotate Image (48) | "rotate 90° in place" | transpose + reverse rows (ring swaps for O(1) space) |
| Spiral Matrix (54) | "spiral order" | peel layers / direction pointers `[0,1,0,-1]` + `[1,0,-1,0]` |
| Set Matrix Zeroes (73) | "if cell is 0 → its row+col become 0" | use first row/col as flags, then mark in reverse |
| Valid Sudoku (36) | "no dupes in row/col/box" | 3 hash-sets / box index `(r/3)*3 + c/3` |
| Search a 2D Matrix (74) | "sorted rows, sorted cols / row-first" | treat as 1D sorted array of length R·C (binary search) |
| Word Search (79) | "find word on board" | DFS + backtracking on grid (see backtracking module) |
| Number of Islands (200) | "connected 1s" | BFS/DFS flood fill on grid |
| Rotting Oranges (994) | "spread to neighbors" | BFS multi-source from all rotten cells |
| Diagonal Traverse (498) | "read along diagonals / zigzag" | walk r,c with direction flips at edges |

---

#### 4. The spiral walk — the canonical "direction flips" pattern

Keep `top, bottom, left, right` as the **living boundaries**; after finishing a side, shrink it. When pointers cross, you're done.

```
top  → → → → → →
     ↑1        ↓2        layer 1: top row [left→right], right col [top+1→bottom],
     ↑         ↓                  bottom row [right-1→left], left col [bottom-1→top+1]
top' (inner) ...
```

**Talk track:** *"I hold four boundaries. I sweep the top row left→right and move `top` down; sweep the right column top→bottom and move `right` left; sweep the bottom row; sweep the left column; repeat. The guard is: after each shrink, ensure the boundaries haven't crossed."*

---

#### 5. Set Matrix Zeroes — the "first row/col as flags" pattern

**Problem:** if `M[r][c] == 0`, zero out the *entire* row `r` and column `c`. In-place, O(1) extra memory.

**Why O(1) works:** instead of an O(R·C) flag array, use **row 0 and col 0 as the flag storage** for every other row/col. First pass: if `M[r][c]==0`, set `M[r][0]=0` and `M[0][c]=0`. Second pass (bottom-right → top-left, so you don't clobber the flags): zero the flagged rows/cols. Handle the real `M[0][0]` cell and its row/col separately — that's the trap interviewers watch for.

**Dry run** on a 3×3:
```
1 1 1        1 0 1        flags: row1 & col1 are zero
1 0 1   →    0 0 0        then zero row/col from flags, preserving row0/col0
1 1 1        1 0 1
```
Reserve flags happen BEFORE the zero-fill pass. This "borrow storage from the input" trick also powers in-place transpose.

---

#### 6. Matrix pitfalls (interview-real)

- **Bounds-check every cell** — `0 <= r < R && 0 <= c < C` before each neighbor move; grid-BFS/DFS crashes without it.
- **Transpose ≠ rotate** — rotating 90° needs transpose **AND** reverse-per-row; forgetting half is a classic partial answer.
- **Marker collisions** — when using sentinel values (e.g. `-1` to mark visited) make sure the sentinel can't be a legit input (use a boolean `visit` grid, or mark with a value that changes meaning).
- **Row vs column-major mental slips** — `M[r][c]` is row-then-col; a "move down" is `r+1`, "move right" is `c+1`. Swapping these is the #1 off-by-one in matrix loops.

---

#### 7. Interview talk-track

> "A matrix is just an array of arrays — the coordinate math is the same every time. For Rotate Image I'll transpose then reverse each row: each cell moves `[r][c] → [c][n-1-r]`. For Set Matrix Zeroes I need O(1) space, so I'll flag the first row and first column, then fill backwards so I never overwrite my own flags. Bounds-check every neighbor, and every cell is touched O(1) times, so it's O(R·C)."

---

**Next:** [Two Pointers — pairing, searching, and in-place in sorted space](#sec-two-pointers)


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

**Excalidraw SVG:** [`_DIAGRAMS/svg/sliding-window.svg`](_DIAGRAMS/svg/sliding-window.svg) · **Next:** [Sliding Window — contiguous subarray/substring solved in O(n)](#sec-sliding-window)

<details>
<summary><b>The interviewer will ask about Two Pointers — pairing & searching in sorted space</b></summary>

**Q: "Why do two pointers give O(n) for pair-sum problems?"**
A: "In a SORTED array, if left+right < target the only way to grow the sum is to move left up (everything below left plus this right is too small); if > target, move right down. Each pointer moves n times total → O(n), and the correctness comes from never needing to re-examine a rejected direction."

**Q: "When do you use two pointers vs a hash map?"**
A: "Two pointers exploits SORTEDNESS and needs O(1) space; hash map trades space for generality (works unsorted). If the input is sorted — or you're allowed to sort it — two pointers is the elegant answer. If it must stay unsorted and space is fine — hash map."

**Q: "Container With Most Water — why move the shorter side?"**
A: "Area = min(hL, hR) · (distance). If you move the taller side, the width shrinks and the min-height can only shrink or stay → area can never improve. Moving the shorter side at least gives the height a chance to grow. That monotonic-trap reasoning is the proof to state."

**Q: "Three Sum — how do you handle duplicates?"**
A: "Sort, fix one index, run two pointers on the rest, then SKIP consecutive equal values after each move — both the fixed index and the two pointers — so identical triplets aren't emitted twice. Sorting + skipping is the whole 'no duplicates' story."

**Q: "Can I use two pointers if the array is NOT sorted?"**
A: "Not for pair-sum in one pass — the direction argument requires order. Either sort first (O(n log n), fine if no index-purity requirement) or fall back to a hash map. Know which problems REQUIRE original indices (Two Sum I) — sorting breaks that."

**Q: "What are the same-direction two-pointer problems?"**
A: "Remove Duplicates In Place, or any 'written index' compaction where both pointers move left→right and the writer trails the reader. Same-direction = subarray/compaction; opposite-direction = sum/pair comparisons."

</details>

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

(Full module: [strings](#sec-strings); here the window anatomy.)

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

**Excalidraw SVG:** [`_DIAGRAMS/svg/sliding-window.svg`](_DIAGRAMS/svg/sliding-window.svg) · **Next:** [Binary Search — the 1-in-1000 classic](#sec-binary-search)

<div align="center"><img src="_DIAGRAMS/svg/sliding-window.svg" alt="Sliding-window anatomy — extend right, shrink left" width="840"/><br/><em>Sliding-window anatomy — extend right, shrink left</em></div>


<details>
<summary><b>The interviewer will ask about Sliding Window — contiguous subarrays in O(n)</b></summary>

**Q: "Why is the sliding window O(n) when there's a while-loop inside a for-loop?"**
A: "Because `left` only ever moves FORWARD — each element is added once (right passes it) and removed at most once (left passes it). Total work ≤ 2n, not n². This amortized answer is the number-one thing interviewers probe on this pattern."

**Q: "When do you know sliding window applies?"**
A: "Contiguous range + a window property to satisfy (sum, distinct chars, 'at most K'). Trigger words: subarray, substring, contiguous segment. The moment you hear 'contiguous subarray matching a condition' you should be thinking window."

**Q: "Fixed window vs variable window?"**
A: "Fixed: constant size K — sliding sum/average, just add right, subtract left. Variable: any size satisfying a condition — grow right while valid, shrink left while invalid. 'Longest substring without repeating chars' is variable; 'max sum of K-size subarray' is fixed."

**Q: "Why does the window only shrink from the LEFT?"**
A: "Because the window is an interval [left, right] — to remove any element while keeping contiguity you can only drop the leftmost (or the right, right before extending). The 'shrink left' step is what restores validity without disturbing the right edge."

**Q: "What's the trick for 'at most K characters/transforms' + longest?"**
A: "The window is valid if the number of *different* characters (or mismatches) ≤ K. On adding right, if the distinct-count exceeds K, move left forward, decrementing counts, until valid again. The invariant 'valid window' plus 'longest' is the classic pair."

**Q: "Why does Kadane (max subarray) feel like a sliding window but isn't?"**
A: "Kadane drops the left pointer entirely — it restarts the window at the current position when the running sum goes negative, effectively 'if bestEnd + v < v, start fresh'. Slightly different shape, same O(n) amortized spirit."

</details>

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

**Excalidraw SVG:** [`_DIAGRAMS/svg/binary-search.svg`](_DIAGRAMS/svg/binary-search.svg) · **Next:** [Backtracking — explore every possibility, with pruning](#sec-backtracking)

<div align="center"><img src="_DIAGRAMS/svg/binary-search.svg" alt="Binary search halves the search space" width="840"/><br/><em>Binary search halves the search space</em></div>


<details>
<summary><b>The interviewer will ask about Binary Search — the extensions beyond sorted</b></summary>

**Q: "Why does binary search only need O(log n) comparisons?"**
A: "Each step discards HALF the remaining search space. From n to 1 it takes ⌈log₂ n⌉ halvings. Doubling the input adds exactly one comparison — that log-step count is what makes it the classic 'predictable time' algorithm."

**Q: "What's the off-by-one rule that keeps your binary search bug-free?"**
A: "Use `int mid = lo + (hi - lo) / 2` — NOT `(lo + hi) / 2` which overflows for large bounds — and keep a *clear invariant*: for the lower-bound shape, `lo` stays 'not good', `hi` stays 'good', loop until `lo + 1 == hi`. Whenever a search feels buggy, it's usually a violated invariant."

**Q: "Binary search works on unsorted input — when?"**
A: "When you're searching on the ANSWER and the predicate is monotone: 'is capacity X feasible?' Once X works, any X+k works. Capacity/speed/days/koko-bananas cities all fit. The input (weights) stays unsorted; it's the predicate that's sorted. That's the 'binary search on answer' superpower."

**Q: "Lower bound vs upper bound — what do they return?"**
A: "Lower bound: FIRST index where the predicate turns true (first element ≥ x). Upper bound: ONE past the LAST true (first element strictly > x). Together they give the range of equal elements: [lowerBound(x), upperBound(x))."

**Q: "Search in a rotated sorted array — what makes it work?"**
A: "One half is always fully sorted. Check which side the midpoint is on by comparing mid against hi (or lo); decide which side may contain the target from the sorted half's bounds. The 'one half must be sorted' insight keeps binary search valid through the rotation."

**Q: "Why don't you just do a linear scan since the array might be small?"**
A: "Because the question is about growth: doubling the input adds one step for binary search but doubles the scan. Even small arrays you should state O(log n) to show you recognize the pattern — interviewers reward pattern recognition over micro-optimization."

</details>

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

Final: n=4 produces **2 boards** (verified by the verified Java reference (`_JAVA/D08Backtracking.java`)).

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



<details>
<summary><b>The interviewer will ask about Backtracking — explore everything with pruning</b></summary>

**Q: "What is backtracking really?"**
A: "DFS over a decision tree: choose, recurse, UNDO. The undo (removing the choice) is the entire idea — it returns the state to how it was so the next sibling branch starts clean. Without the undo you get a corrupted shared path."

**Q: "Why must you copy the path — and WHERE?"**
A: "The path list is shared and mutated. You must add a COPY at the 'done' moment (leaves), not pass the live list downstream. Otherwise every output slot points to the same evolving object and the result is all-empty or all-final."

**Q: "Give the time complexities — subsets, permutations, N-Queens."**
A: "Subsets: O(n·2ⁿ) — 2ⁿ leaves, each snapshotted (copy O(n)). Permutations: O(n·n!). N-Queens: O(n!) worst with pruning — each row tries up to n, then n-1, etc. Say both the leaves count AND the copy cost — interviewers check you see why the ·n is there."

**Q: "How do you handle DUPLICATES in input for permutations/subsets?"**
A: "Sort first, then in the loop: `if (i > 0 && nums[i] == nums[i-1] && !used[i-1]) continue;` — only take the FIRST copy of any equal value per branch. The `!used[i-1]` guard is what blocks the sibling-duplicate while allowing the same value in different positions."

**Q: "N-Queens — how do you check a placement in O(1)?"**
A: "Track three boolean sets: occupied COLUMNS, ↘ diagonals (row+col key), and ↙ anti-diagonals (row-col+n key, offset to stay non-negative). A queen is safe iff all three are free. No board scanning — O(1) per candidate."

**Q: "How is backtracking different from DP when both explore states?"**
A: "Backtracking EXPLORES — generates every arrangement, prunes only obviously-dead branches; output is a collection of solutions. DP COMPUTES — reuses overlapping sub-results to return one optimized number (min/max/count) without enumerating. DP collapses the tree; backtracking walks it."

</details>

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

##### 4.2 Insert Interval — the "three-zone" trick (Merge's harder cousin)
**Problem:** intervals are *non-overlapping + sorted* already; insert `newInterval` and merge overlaps. Ban the naive "append + re-merge (O(n log n))" — do it in **one O(n) pass**:
1. **Before:** copy every interval ending *before* `newInterval.start` as-is.
2. **Overlap:** absorb every interval whose `start <= newInterval.end`, merging `new.start = min(start)` → `new.end = max(end)`. Since intervals are sorted, this contiguous middle zone consumes all overlaps.
3. **After:** append `newInterval` (fully merged), then copy everything remaining.

**Talk track:** *"There are only three zones: everything that ends before my interval starts, everything that overlaps (a contiguous run), and everything after. I merge the middle run because sorted input means overlaps can't be interleaved with gaps. One pass, no re-sorting."* Complexity: O(n), O(1) extra space. The two-pointer variant (`i<n && intervals[i].end < new.start` → skip, then merge while `intervals[i].start <= new.end`) is the version interviewers expect. This is the #1 interval problem that appears *after* candidates "know" Merge Intervals — the reviewer checks you don't just append-and-sort.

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



<details>
<summary><b>The interviewer will ask about Greedy — when a local choice is globally optimal</b></summary>

**Q: "How do you know a problem is greedy?"**
A: "A local rule that provably doesn't hurt the future: 'always pick the earliest-ending interval', 'always take the heaviest first'. If a local choice can NEVER make the global result worse, greedy is safe. If choices interact (they block each other), it's likely DP instead."

**Q: "What's the proof mindset for greedy — exchange argument?"**
A: "Show that any optimal solution can be *transformed* into one containing your greedy choice without hurting it. E.g. for interval scheduling: the earliest-finishing interval leaves the maximum remaining time, so any optimal schedule can swap in this interval and still be optimal. That 'can swap in the greedy choice' proof is the gold standard."

**Q: "DP vs greedy — give a single-line decision you use."**
A: "'If my first pick can lock me out of a better configuration, it's DP; if every pick stands alone and helps, it's greedy.' Interval scheduling is greedy because the earliest end dominates; 0/1 knapsack is DP because picking a high-value item can exclude a better set."

**Q: "Jump Game II — why is the greedy 'reach-based' correct?"**
A: "Track the farthest index reachable from the CURRENT level of jumps. Each jump extends 'farthestReachFromLevel'; when the level's end is reached, you MUST take a jump to the new maximum — and no strategy can beat the furthest reach because it's a superset of all options. The greedy leaps, not steps."

**Q: "Gas Station — the 'if total gas ≥ total cost, a start exists' trick?"**
A: "(1) If cumulative gas − cumulative cost over the whole circuit is negative → no start exists. (2) Otherwise, the start is the station AFTER the point where the running deficit bottoms out — starting there, the deficit never again goes negative. That single-pass trick is a classic greedy."

**Q: "When is greedy WRONG that people try anyway?"**
A: "Whenever a choice excludes a better one later — 'pick the heaviest item' fails for knapsack (two light items can beat one heavy one); 'pick the closest fuel stop' can fail. If you can name one counterexample to the local rule, it's not greedy — it's DP."

</details>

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

##### 5.4 Regular Expression Matching (`*` matches ≥0 of the preceding char; `.` matches any) — the "* ·" 2D DP
- State: `dp[i][j]` = does pattern `p[:j]` match text `s[:i]`? (`dp[0][0]=true`)
- Recurse, scanning the **pattern**:
  - If `p[j-1]` is a normal char or `.`: `dp[i][j] = dp[i-1][j-1]` **and** `match(s[i-1], p[j-1])`.
  - If `p[j-1] == '*'` (always follows a char `c = p[j-2]`): **two ways** —
    - *Skip* `c*` entirely (match zero times): `dp[i][j] = dp[i][j-2]`.
    - *Use* it (one or more): `dp[i][j] |= dp[i-1][j]` **and** `match(s[i-1], c)`.
- Answer `dp[m][n]`. Time O(mn), space O(mn) (compress to O(n) row by row).
- **The three traps that kill most candidates:** (1) the row/col for the *empty* prefix — `p = "a*b*"` must match `""` because each `*` can skip; (2) `*` *never appears alone*, always as `c*` with its own char; (3) matching uses the char *before* the `*`, so a `pattern = "c*"` can match `"ccccc"` by repeatedly traveling `dp[i-1][j]`. `.` matches *any single char* (including `'.' != '*'`). Wildcard Matching (LeetCode 44) is the sibling problem with `?`=any-one and `*`=any-sequence — a *different*, simpler recurrence; don't conflate the two.
- **Recognition:** "does a string match a pattern with `*` and `.`" + the word "match" + two strings → the LCS-family 2D table. You WILL be asked the follow-up "why can't you do this greedily in one pass?" — answer: *the `*` can be skipped or consumed, so the decision at each `*` changes future states; that "choose 0..∞ copies" branching is exactly overlap, fixed by remembering `dp[i][j]` once.*

##### 5.5 Longest Increasing Subsequence (two flavors)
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

**Excalidraw SVG:** [`_DIAGRAMS/svg/dp-grid.svg`](_DIAGRAMS/svg/dp-grid.svg) · **Next:** [Graph Algorithms — BFS/DFS, Dijkstra, Topological Sort, MST](#sec-graph-algorithms)

<div align="center"><img src="_DIAGRAMS/svg/dp-grid.svg" alt="Dynamic programming table for minimum path sum" width="840"/><br/><em>Dynamic programming table for minimum path sum</em></div>


<details>
<summary><b>The interviewer will ask about Dynamic Programming — the hard one made mechanical</b></summary>

**Q: "How do you know a problem is DP?"**
A: "Two signals: (1) OVERLAPPING subproblems — the same small call recalculated many times; (2) OPTIMAL substructure — the optimal answer contains optimal answers to subproblems. Trigger words: min/max/cost/ways + choose/not-choose + subsequence. If the recursion tree of the brute force has repeated nodes, it's DP."

**Q: "Walk through your 4-step DP process."**
A: "(1) Define the state precisely — what does dp[i] mean? (nothing else. (2) Write the recurrence — how is dp[i] built from earlier states? (3) Fill base cases by hand. (4) Choose bottom-up tabulation or top-down memoization. Every DP I solve follows exactly those four steps — no pattern-spaghetti."

**Q: "Memoize vs tabulate — which and why?"**
A: "Memoization (top-down): inherit the recursion, only computes REACHABLE states, easier to get right; costs call-stack space and per-call overhead. Tabulation (bottom-up): no stack, easy to compress to 'previous row' or two variables (O(1) space for stairs), often faster. Start memo for correctness, switch to tabulation when space matters."

**Q: "Why can climbing stairs be O(1) space?"**
A: "dp[i] only ever needs dp[i-1] and dp[i-2] — two rolling variables, not an n-sized array. Most 1-D DPs that only look back a CONSTANT window compress this way; 2-D DPs usually compress to the previous ROW. That 'drop the table' step is a huge signal of seniority."

**Q: "0/1 knapsack — why loop the capacity BACKWARD?"**
A: "Because each item may be used at most once. Backward (W → weight) ensures dp[w - wt[i]] was computed WITHOUT this item — no reuse. Looping forward would let the same item be grabbed repeatedly → that's the UNBOUNDED knapsack. The direction of the inner loop IS what distinguishes the two."

**Q: "How is 'coin change (fewest coins)' an unbounded knapsack?"**
A: "Coins can be reused without limit — so the inner loop runs FORWARD (each coin applies to higher amounts again). Amount is the capacity, coin is the item, cost is '1 coin', and dp[a] = min over coins of dp[a - coin] + 1. Naming the knapsack variant (unbounded) on sight is a top-differentiator."

**Q: "Edit distance — what do the three operations map to in the table?"**
A: "dp[i][j] = edit distance for a[:i] vs b[:j]. If chars match: dp[i-1][j-1]. Else 1 + min of: delete (dp[i-1][j]), insert (dp[i][j-1]), replace (dp[i-1][j-1]). The state is the two prefix lengths; the recurrence is the three operations. Memorize the recurrence, not the code."

</details>

<a id="sec-graph-algorithms"></a>
### 07 · Graph Algorithms — BFS/DFS, Dijkstra, Topological Sort, MST

> The algorithms you run **on** graphs. The data-structure module ([graphs](#sec-graphs)) teaches modeling; this one teaches the four workhorses and their complexity derivations. Google's on-sites are basically "model it, then run the right algorithm."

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



<details>
<summary><b>The interviewer will ask about Graph Algorithms — the four workhorses</b></summary>

**Q: "BFS for shortest path — why does level-order give the minimum?"**
A: "BFS explores in expanding shells: all nodes at distance d are discovered before any at distance d+1 (they're enqueued while processing level d). So the FIRST time the target is enqueued (or reached) it is by the fewest edges. Complete-confident answer: 'by level, first reach = shortest.'"

**Q: "Why is BFS O(V+E) in a graph with adjacency lists?"**
A: "Each vertex enqueued once; each EDGE scanned once from its source. Total = V dequeues + E edge-examinations = O(V+E). The loops multiply only in an adjacency-MATRIX representation, which is O(V²). Name the representation — interviewers love that."

**Q: "Cycle detection — DFS coloring vs Union-Find?"**
A: "DFS: mark gray when entering, black when done; seeing a gray node (back-edge) = a cycle in a directed OR undirected graph. Union-Find: when unioning two nodes already in the same component, that edge closes a cycle (perfect for 'redundant connection' in undirected graphs). For detecting a cycle in a Directed Acyclic Graph's courses, Kahn's (topo sort returns < V nodes) is the clean BFS way."

**Q: "Dijkstra — why does it need a min-heap and why is it greedy-correct?"**
A: "The heap gives you the closest unsettled node in O(log V) — picking that node and finalizing its distance is SAFE because any alternative path to it must pass through another unsettled node that is already farther. That 'closest is finalized' is the greedy proof. After V extractions you've settled everything."

**Q: "Dijkstra fails on NEGATIVE weights — what then?"**
A: "Bellman-Ford. Relax ALL edges V-1 times — each pass guarantees one more shortest-path length is final; negative cycles detectable if a Vth relax changes anything. Dijkstra's closeness-argument breaks because a negative edge can 'shorten' a settled node afterward."

**Q: "Prim vs Kruskal for Minimum Spanning Tree?"**
A: "Both yield a valid MST. Prim grows one tree from a vertex using a min-heap on cut-edges — dense graphs. Kruskal sort all edges and Union-Find smallest-first — sparse graphs. The tell: if the problem feeds edges one-by-one (Kruskal); if closeness spread (Prim)."

</details>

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

**Linked same idea to interviews:** QuickSelect (see [heaps](#sec-heaps) Kth) is quicksort's cousin.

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



<details>
<summary><b>The interviewer will ask about Sorting & Searching — the big six</b></summary>

**Q: "Walk me through merge sort and its stable O(n log n)."**
A: "Divide until 1-element runs; merge two sorted runs with a temp buffer in O(n) per level; there are log n levels; n·log n total. It's STABLE (equal keys keep original order) because the left run's equal element is emitted first. Worst case is still O(n log n) — that's its guarantee over quicksort."

**Q: "Quicksort — why is worst case O(n²) but average O(n log n)?"**
A: "If the pivot is always the min/max (already-sorted input + naive pivot), partitions are 1 and n-1 → n levels → O(n²). With a random (or median-of-three) pivot the expected split is balanced → O(n log n) average. 'Why not quicksort in Java?' → because worst case, that's why Java uses a tuned dual-pivot + Timsort hybrids."

**Q: "Java's Arrays.sort — what algorithm does it use and why that hybrid?"**
A: "Primitives → Dual-Pivot Quicksort (may use insertion for tiny ranges). Objects → TimSort (merge + insertion hybrid) because it's STABLE and near O(n) on nearly-sorted input — important since sorting objects with equal keys must preserve order. Knowing this shows real Java depth."

**Q: "Counting sort — when does O(n) become possible?"**
A: "When values are SMALL-RANGE non-negative INTEGERs. Count frequencies into a k-sized array, then write values back in order → O(n + k), beating comparison sorts' Ω(n log n) floor. k ≤ O(n) is the sweet spot, else the count array itself dwarfs the input."

**Q: "When is linear search right instead of binary?"**
A: "When the data is unsorted, tiny (n small — constant overhead beats log), or accessed once. Binary search requires sortability and pays O(n log n) to sort first, so one-off lookups on small unsorted data favor scan. But on repeated lookups, sort once + binary search each time wins."

**Q: "The Ω(n log n) lower bound — what's the argument?"**
A: "A comparison sort is a binary decision tree; n! possible orderings need log₂(n!) ≈ n log n leaves/decisions. Non-comparison sorts (counting, radix, bucket) escape it by exploiting value structure instead of comparisons — that's the 'why can counting sort be O(n)' summary."

</details>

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



<details>
<summary><b>The interviewer will ask about Bit Manipulation — the elegant fifteen</b></summary>

**Q: "Why does XOR find the single non-duplicate number?"**
A: "XOR properties: a^a = 0 (pairs cancel), a^0 = a (identity), and XOR is commutative. In 'every number appears twice except one', all pairs XOR to 0 and only the singleton survives: 4^1^2^1^2 = 4. One pass, O(1) space — try saying that's possible with arrays and watch an interviewer smile."

**Q: "n & (n-1) — what does it do and what does it power?"**
A: "Clears the LOWEST set bit. It powers: (1) power-of-2 check — a power of two has exactly one bit, so clearing it gives 0: `n>0 && (n & (n-1)) == 0`; (2) Brian Kernighan's bit-count: repeatedly clear the lowest bit and count — O(number of set bits), not O(32)."

**Q: "How do you isolate the lowest set bit — n & (-n)?"**
A: "In two's complement, -n = ~n + 1, which flips all bits below the lowest 1 and keeps that bit. So n & (-n) yields a power-of-two containing just the lowest set bit. Used in: Fenwick trees, divisor-sum loops (i += i & -i), and 'is the k-th bit set?' alternates."

**Q: "Is n-th bit set? / set or clear a specific bit?"**
A: "(n >> k) & 1 tests the k-th bit. Set: n |= (1 << k). Clear: n &= ~(1 << k). Toggle: n ^= (1 << k). These four one-liners cover 80% of bit manipulation and show you actually understand masks, not just XOR tricks."

**Q: "Counting bits for 0..n can be DP — how?"**
A: "dp[i] = dp[i >> 1] + (i & 1). Because shifting right removes the last bit, and the last bit is 0 or 1. So popcount(5) = popcount(2) + 1 = 1 + 1 = 2. That tiny recurrence converts a 32×n problem into O(n) — and it's a beautiful bridge into 'bit DP'."

**Q: "When does bit manipulation get you points instead of just weird code?"**
A: "When the problem is a genuinely bit-flavored one: powers of two, counts of set bits, XOR-pairing, subset enumeration via a bitmask (2ⁿ subsets). If bit tricks are merely a harder way to write normal math, don't showboat — readability wins. Use them where they ARE the intended insight."

</details>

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

<details>
<summary><b>The interviewer will ask about Math Tricks — GCD, primes, modular arithmetic</b></summary>

**Q: "How does Euclid's GCD algorithm work and how fast is it?"**
A: "gcd(a, b) = gcd(b, a mod b) until the remainder is 0. Each step shrinks the inputs at least by halving, so it's O(log min(a, b)) — a handful of steps even for numbers in the billions. Iterative version — no recursion overhead — and it handles the 'reduce fractions / find common factors' family."

**Q: "Sieve of Eratosthenes — why is it O(n log log n)?"**
A: "Every composite n is marked by its smallest prime factor. The harmonic-sugar total work ≈ n·(1/2 + 1/3 + 1/5 + …) ≈ n·log log n. The card on interviews: 'find primes up to n' is the sieve, and it beats checking each number by trial division (O(n√n))."

**Q: "Modular arithmetic in coding problems — what's the central rule?"**
A: "(a · b) % m == ((a % m) · (b % m)) % m — you can reduce separately and combine. It prevents overflow, which is exactly why Java solutions to huge multiplication ('product of two large numbers mod 10^9+7') distribute the mod. Also: subtraction needs +m to keep non-negative; division needs modular inverse — avoid division in mod unless you know the inverse (Fermat, for prime m)."

**Q: "Modular exponentiation — how do you do a^b % m fast?"**
A: "Binary exponentiation (exponentiation by squaring): repeatedly square the base, multiply when the current exponent bit is 1. O(log b) — versus O(b) by naive loop. b can be 10^18 with ease. Right-shift the exponent, square-and-maybe-multiply is the memoizable frame."

**Q: "Why do interview problems say 'mod 10^9 + 7'?"**
A: "10^9+7 is a LARGE PRIME. Large so results fit 32-bit-safe (just under 2^30), prime so modular-inverse tricks (Fermat's little theorem) work if division is ever needed, and standard so everyone's answers agree. Seeing it means 'keep numbers bounded with modulo arithmetic'."

**Q: "Counting / combinatorics primitives — permutations vs combinations?"**
A: "Permutations P(n,k) = n!/(n-k)! — ORDER matters (how many ways to arrange k of n). Combinations C(n,k) = n!/(k!(n-k)!) — order doesn't (choose k from n). Interviews rarely require computing them directly; they appear as 'count ways to arrange/select' which is usually DP. But knowing which formula applies to 'arrange' vs 'select' is an easy correctness signal."

</details>


## Phase 5 · The Interview

<a id="phase-5--the-interview"></a>
<a id="sec-how-to-answer"></a>
### 01 · How to Answer — talk-track, structure, STAR, and the closing pitch

> This module is the "how to answer to the interviewer" deliverable. It gives the exact 5-minute routine for a coding round, the STAR formula for behavioral rounds, and the 2-minute closing pitch. Combine with the S.H.A.R.P. framework from [S.H.A.R.P.](#sec-problem-solving-framework).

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



<details>
<summary><b>The interviewer will ask you to demonstrate HOW you answer — the talktrack itself</b></summary>

**Q: "Walk me through your approach before you start coding."**
A: "I restate the problem in my own words, confirm constraints (input size, edge cases), draw one example, state a brute force and its cost to prove understanding, then present the optimal approach with its complexity, and only then open the editor. (This is S.H.A.R.P. in action — see Phase 2.)"

**Q: "Why did you choose Java for this solution?"**
A: "Java's standard library matches the patterns: HashMap for store-what-you-see, PriorityQueue (min-heap) for top-k, Deque/ArrayDeque for stack & queue, and O(1) random-access arrays. I'll mention the class I'd use and its complexities as I go — e.g. 'I'll use a PriorityQueue as a min-heap, so poll() gives the smallest in O(log n).'"

**Q: "What would you do if your code has a bug in the dry run?"**
A: "I talk through the trace table aloud, find the state transition that contradicts my invariant, fix it, and re-run the same trace — not just the failing case. Admitting 'my invariant was X, this row breaks it' scores better than silent debugging."

**Q: "Are there edge cases you'd test?"**
A: "Always three: empty input, single element, and the largest/all-identical input. Then the problem-specific traps (negatives, duplicates, overflow on sums). Naming those categories is itself a talking point."

**Q: "What's your plan for the last two minutes of the round?"**
A: "I offer to walk the interviewer through the code line-by-line, restate complexity, and clearly ask if they want me to test any particular case. That 'closing pitch' leaves a final organized impression even under time pressure."

</details>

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



<details>
<summary><b>The interviewer will ask you to dry-run — and judges how you do it</b></summary>

**Q: "Show me your dry-run process with a trace table."**
A: "Every variable is a COLUMN, every state change is a ROW. I process the small example end-to-end, updating columns, and name the invariant each row preserves. For recursion I draw the call stack (enter → compute → return) instead. The act of building the table — before running code — is what they're scoring."

**Q: "Your loop is O(n) — verify with a concrete n."**
A: "I count pointer movements (each element enters once, leaves once → ≤ 2n), which is the defacto proof of linearity. For recursion I count nodes in the recursion tree and name the base case's depth bound."

**Q: "What if the happy path passes but your edge case fails?"**
A: "That's normal — I run the edge-case trace (empty input returns early; single element short-circuits; equal elements exercise the no-duplicate skip). A proven dry-run that survives those three tells the interviewer I'm thorough, not just fast."

**Q: "Dry-run this recursive function — show the stack."**
A: "I push frames for each recursive call naming its arguments, unwind on the base case, and return values up the stack. The key discipline: I never skip the BASE case when tracing — that's where most 'it should be right' mistakes hide."

**Q: "Why do you dry-run BEFORE running the code?"**
A: "Because dry-run is a correctness PROOF by hand, not a debugging step. If I can't hold the invariant in a trace, the code won't hold it either. It also forces me to commit to semantics (what does this variable mean?) before keystrokes."

</details>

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

<details>
<summary><b>Company-specific questions interviewers from each FAANG will ask</b></summary>

**Q: (Google) "Model this unfamiliar story-problem as a graph and solve it."**
A: "I explicitly name NODES and EDGES before choosing the algorithm — Google's on-sites are modeling-heavy. I'd say 'each X is a node, an edge exists when Y; this is reachability, so BFS/DFS in O(V+E)', and only then code. Naming the model first is the answer."

**Q: (Amazon) "Give me a follow-up on this tree problem — and what if inputs are huge?"**
A: "Amazon chains follow-ups. I'd re-derive: iterative version (explicit stack), space-reduced version (drop the visited set where possible), and the streaming variant ('what if data arrives as a stream?'). Ending with 'and if n is 10^9, I need O(n log n) or better' shows scale-awareness."

**Q: (Meta) "Solve it fast — 20 minutes, wants the pattern immediately."**
A: "I skip preamble and name the pattern in one line ('this is sliding window + a count map'), then implement cleanly. Meta rewards speed and pattern fluency, so I'd give the O(1)-space version conclusions early rather than the O(n) brute force as a long opener."

**Q: (Microsoft) "DP problem — what would a hindsight-based (greedy) solution miss?"**
A: "Microsoft loves the 'would you have known this is DP?' question. I answer with the two signals — overlapping subproblems and optimal substructure — and prove brute-force can't be greedy by counterexample. Showing WHY each greedy fails is what separates DP fluency."

**Q: (Apple) "Practical/mutable problem — implement against a device-like API."**
A: "I lean on interfaces and immutable copies, name the exact Java collections (StringBuilder not string-concat, ArrayDeque not Stack), and mention real resource bounds (memory footprint of the structure). Apple's interviews reward clean production-leaning Java more than exotic tricks."

**Q: "How do you adapt the same fixed talktrack to all five companies?"**
A: "The skeleton stays (restate → example → brute → optimal → dry-run), but the EMPHASIS shifts: Google = modeling, Amazon = follow-ups & scale, Meta = speed & pattern-naming, Microsoft = DP reasoning, Apple = production-grade Java. Saying that sentence itself shows senior preparation."

</details>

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



<details>
<summary><b>Interviewer psychology — how you're scored, hints, and silence</b></summary>

**Q: "What is the interviewer actually scoring?"**
A: "Four axes: (1) correctness of the FINAL solution, (2) the reasoning PATH (do you name the pattern, state complexity, dry-run?), (3) communication (are you silent or narrating?), (4) composure under their probing. A strong-hire needs all four — a perfect-but-silent solution often loses to a narrated O(n²) that improves."

**Q: "The interviewer just gave a hint — how do you respond?"**
A: "Treat it as a gift, not a sign of failure: 'Ah, so I should think about monotonicity — the predicate is sorted...' acknowledge the push, integrate it, and continue. Interviewers hint at the capable-but-stuck boundary; a candidate who takes the hint gracefully looks coachable — a 'strong hire' trait."

**Q: "Silence is the #1 killer — what's your fill-in script?"**
A: "When thinking, say: 'I'm checking edge cases...', 'Let me think about what this inner loop actually costs...', 'I'm deciding between a HashMap and a sort — the tradeoff is space.' Visible thinking converts silence into working-progress. The second you go quiet for 20+ seconds, points start leaking."

**Q: "How do you answer 'does it optimize further?' without freezing?"**
A: "Name the bottleneck honestly: 'The sort costs O(n log n)... could I get O(n)?' Then either propose the improvement or say 'I believe O(n log n) is the floor here because of X' — a DEFENDED bound scores nearly as well as the optimal. Freezing at the question is the only truly bad answer."

**Q: "You made a typo/compile miss — how do you recover?"**
A: "Keep narrating: 'I initialized list twice, let me remove the duplicate.' Treating small slips as normal and fixing them aloud reads as confidence; apologizing and freezing reads as panic. Interviewers statistically reward calm recoveries."

**Q: "Behavioral rounds are scored like this too — how?"**
A: "They evaluate the same four axes in story form: did you take ownership (axis 1), explain your reasoning (2), communicate clearly (3), and stay composed on hard follow-ups like 'give me a counterexample to your own decision' (4). Rehearse (2) and (4) hardest — most people fail them."

</details>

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



<details>
<summary><b>The behavioral round — the STAR machine and what they're scoring</b></summary>

**Q: "Tell me about a time you had a major conflict with a teammate."**
A: "STAR: Situation (deadline clash, two designs), Task (align on architecture), Action (I wrote down both designs' tradeoffs, ran a small comparison, asked a neutral technical lead, then implemented the agreed path), Result (shipped on time; teammate and I own that decision together). Grammar: measurable outcome + 'we' not 'I alone' + a takeaway. Never defame the teammate."

**Q: "Tell me about a failure."**
A: "Pick a REAL one, own it, and end with what changed: 'I shipped without a review, it broke prod, I added mandatory PR reviews and a checklist — no regression since.' The failure is the setup; the RESULT of the fix is the answer."

**Q: "Why do you want to work here?"**
A: "One sentence of THEIR specific work (a product, a principle) + one sentence of how YOUR skills plug in ('I build threat-intel pipelines — your X team does exactly that') + one sentence of ambition. No fluff about 'great company'. Specificity is the entire answer."

**Q: "Tell me about your most technically challenging project."**
A: "Prefer one where YOU did the hard part. For me: SentinelX — FASTAPI + DistilBERT threat detection, 1st place. State the constraint (600+ teams, latency ceiling), the choice I defended (BERT over regex because obfuscated phish defeats regex), the metric improvement, and the proof it works under load."

**Q: "Why are you a good fit as a full-stack + ML + security person?"**
A: "Because the problems I want to work on sit at the intersection: production systems that need real-time ML, and ML pipelines that must be secure. Full-stack means I can ship the whole thing; ML means I can reason about the model; security means I never ignore the threat model. One identity, three capabilities."

**Q: "What are the Amazon Leadership Principles they'll test?"**
A: "Have one-line answers for the big four: Customer Obsession, Ownership, Deliver Results, and Dive Deep. Amazon will drill 'tell me about ownership' — prepare the same story in STAR from two angles. Know your own story inventory cold (see Phase 5 module 5) so any LP maps to a prepared story."

</details>

<a id="sec-company-question-bank"></a>
### 06 · Company Question Bank — 100+ tagged, with approaches & dry-run hints

> Organized by **company** and internally by **pattern**. Each entry has: the classic problem, the pattern that solves it, and the "aha" that unlocks it. Use with the pattern map ([pattern map](#sec-pattern-recognition)) and solve each one with full S.H.A.R.P. + a trace.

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
| 23 | `[M]` Rotate Image | matrix transpose + reverse rows | in-place ring swaps, O(1) space |
| 24 | `[M]` Spiral Matrix | matrix layer peel / direction flips | shrink top/bottom/left/right, stop when crossed |
| 25 | `[M]` Valid Sudoku | matrix row/col/box check | box index `(r/3)*3 + c/3` |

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
| 27 | `[M]` Set Matrix Zeroes | matrix first-row/col flags | mark flags backward pass |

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
| 23 | `[H]` Longest Valid Parentheses | index-anchored stack | sentinel `-1` baseline |
| 24 | `[H]` Regular Expression Matching | 2D DP (see DP §5.4) | skip `c*` or consume; empty prefixes = T |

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
| 28 | Bloomberg | `[M]` Insert Interval | interval three-zone | sorted; merge middle run in one pass |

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

**Plus the three "senior-gate" problems to have *in your back pocket* (medium-frequent but high-signal):** `Insert Interval`, `Longest Valid Parentheses`, `Regular Expression Matching` — all three now have a worked section in Phases 3/4 with a bank row above, so when a reviewer "escalates" after the easy one, you don't freeze.

---

#### 7. Practice protocol per problem

For EVERY problem in this bank:

```
[ ] S.H.A.R.P. written (or said) before coding
[ ] Brute-force complexity stated
[ ] Solution has at least one trace-table dry run
[ ] Time + space written at top of the file (with a "why")
[ ] One edge case explicitly tested
File saved under `_JAVA/` with a company tag if FAANG-tagged
```

---



<details>
<summary><b>The question bank — how to practice each problem so the interview goes the right way</b></summary>

**Q: "What's the practice protocol you follow per problem?"**
A: "Try 20 minutes genuinely; if stuck, read the pattern tag; then IMPLEMENT it in Java; then trace with the provided dry-run; then re-solve from scratch the next day (spaced repetition). Track a rejection log — the pattern you missed, not the syntax error."

**Q: "Why re-solve from scratch rather than re-read your solution?"**
A: "Because the interview measures the RECALL PATH, not recognition. Re-reading gives a recognition illusion; blank-sheet re-solving builds the 'I spot the pattern → I write it' muscle. That's why this repo puts solutions at the BOTTOM — to force the recall first."

**Q: "When are you 'topped out' on a problem and free to move on?"**
A: "When you can solve it from a blank editor WITHOUT peeking, explain complexity aloud, and dry-run an edge case without error. If you can't do all three, it's not done yet — one more spaced repetition round."

**Q: "How do you use the tag tables without gaming the difficulty?"**
A: "Tags (e.g. 'sliding window') tell you the TARGET after you've tried; they're the training wheels for pattern recognition, not a spoiler to cheat. As you progress, internalize the signal→pattern tables (Phase 2 module) so you self-tag before looking."

**Q: "Top-20 must-land cold — what defines 'cold'?"**
A: "Two Sum, Max Subarray, Longest Substring, Valid Parentheses, Reverse Linked List, Merge Two Sorted Lists, Binary Search, Coin Change, Number of Islands, Top K Frequent, Validate BST, LRU Cache, etc. Cold = solve in under ~15 minutes, clean, with a verbal complexity proof, first try. These appear in every loop."

**Q: "How much time on each problem during practice?"**
A: "45-60 min max: 20 min solve attempt, then pattern-check, then 20 min implemented + traced. Deep-dive one problem beats breezing five — depth is what builds the 'senior narration' that interviewers hire."

</details>

## The Java Edge — collections, pitfalls, and the talktrack

> Everything else in this course is language-neutral. This addendum is the **Java-specific layer**: the collections you'll name, the traps you'll pre-empt, and the Q&A you'll field. Run `bash _JAVA/selftest.sh` to verify the 24 Java solutions.

### Java collections cheat-sheet (name these unprompted)

| Need | Java type | Why |
|---|---|---|
| store what you've seen | `HashMap<K,V>` | O(1) amortized get/put |
| membership only | `HashSet<E>` | O(1) contains |
| stack or queue | `Deque<>` + `ArrayDeque` | prefer over legacy `Stack` |
| min-heap / top-k | `PriorityQueue` (min by default) | `poll()` = smallest, O(log n) |
| max-heap | `PriorityQueue<>(Comparator.reverseOrder())` | `poll()` = largest |
| build a string in a loop | `StringBuilder` | `+` in a loop is O(n²) |
| counts, small alphabet | `int[26]` / `int[128]` | faster than HashMap, O(1) space |
| sorted keys + range | `TreeMap` | O(log n) ops, sorted order |
| insertion order | `LinkedHashMap` | LRU-cache friendly |


### Java interview traps to pre-empt

1. **`==` on Strings compares references** — use `.equals()`. Say it before they ask.
2. **`PriorityQueue` is a MIN-heap** — flip for max with a comparator.
3. **`ArrayDeque` rejects null** (null = empty sentinel); HashMap/HashSet allow one null key.
4. **Integer overflow** — `int mid = lo + (hi - lo) / 2`, not `(lo + hi) / 2`; use `long` for products.
5. **Deep recursion → StackOverflowError** — Java has no tail-call optimization; switch to an explicit stack for very deep trees.
6. **`StringBuilder`, not `String + `, in loops** — immutability makes concatenation O(n²).
7. **Generic wildcards** — always parameterize; know `List<? extends X>` (read) vs `? super X` (write), PECS.
8. **HashMap isn't thread-safe** — if probed, `ConcurrentHashMap`; for interview constraints, HashMap is fine.
9. **`Arrays.sort`** — dual-pivot quicksort for primitives, hybrid stable TimSort for objects. Mentioning this is free senior points.


<details>
<summary><b>The interviewer will ask Java-specific questions during coding rounds</b></summary>

**Q: "What Java collections do you reach for and why?"**
A: "HashMap for store-what-you've-seen (O(1) get/put), HashSet for membership, Deque<ArrayDeque> for both stack and queue (prefer over java.util.Stack — it's thread-safe-synchronized and legacy), PriorityQueue as the heap (min-heap by default). Naming ArrayDeque-over-Stack unprompted is a great signal."

**Q: "HashMap vs ConcurrentHashMap — when would concurrency matter?"**
A: "HashMap is not thread-safe. ConcurrentHashMap has finer-grained locks and lock-free reads — for multi-threaded access. In interviews, mention 'if this ran in parallel I'd use ConcurrentHashMap; for these constraints HashMap suffices.' Amazon especially likes the scale-probing answer."

**Q: "Why is StringBuilder faster than string + string?"**
A: "Strings are immutable: each '+' allocates a fresh char[] and copies both operands — repeated + is O(n²). StringBuilder mutates an internal buffer — appends are amortized O(1). In any loop building a string, swap + for StringBuilder before writing anything."

**Q: "What is autoboxing and when does it bite?"**
A: "Java wraps primitives into their wrapper objects automatically (int → Integer). It bites: in Collections (which need objects), in generics like PriorityQueue<Integer> (heap-allocated objects, cache-hostile vs int[]), and in loops that unbox repeatedly. If the interviewer says 'memory-sensitive', reach for int[] over Integer[]."

**Q: "How do NULLs behave in the collections you used?"**
A: "HashMap and HashSet allow one null key / null elements; PriorityQueue and Deque(ArrayDeque) do NOT allow null (null is used as a sentinel for empty). Saying 'I won't feed nulls here, so that's fine' pre-empts a classic trap."

**Q: "How do you make your method generic-safe / avoid raw types?"**
A: "Always parameterize: List<String>, Map<Integer, Boolean>. Raw types compile but lose type safety — the compiler's unchecked warning is the clue. Also know wildcards: List<? extends Fruuuit> for reading, List<? super Apple> for writing (PECS). Showing PECS mastery is a senior-volunteer flex."

**Q: "What about stack overflow with deep recursion in Java?"**
A: "Default thread stack is ~512KB-1MB; recursion at ~10k+ depth can overflow regardless of correctness. Mentioning 'I'd switch to an iterative form with an explicit stack for very deep trees' signals production experience — and that you know Java has no automatic tail-call optimization."

</details>


---

## Reference Solutions · 12 Verified (Java)

<a id="reference-solutions-12-verified"></a>

> **Java 17+**, compiled with `javac` and run with `java -ea` (assertions ON). Every file has a `main` with assert-based tests and a dry-run trace in its header comment. Verify all 12 at once:
>
> ```bash
> bash _JAVA/selftest.sh
> ```
> Expected: `12 passed, 0 failed`.


### `D01TwoSum.java`

```java
/*
 * 01 · TWO SUM  —  Hash Map   (pattern: store what you've seen)
 *
 * PROBLEM:  return indices of the two numbers that sum to target.
 *
 * ITERATION 2 → derive the optimal WITHOUT being told:
 *   Brute force:  for each i, scan j>i  → O(n^2), O(1).
 *   Insight:      when I reach nums[j], what did I need from earlier?
 *                  I need "did I already see (target - nums[j]) somewhere?"
 *                  A HashMap answers that in O(1).  Trade space for time.
 *
 * COMPLEXITY:  O(n) time, O(n) space.
 *
 * INTERVIEWER WILL ASK:  "What if the array is SORTED and you must use
 *   O(1) space?"  →  answer in the two-pointers module (D02/Phase 4.01).
 */
import java.util.*;

public class D01TwoSum {
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int j = 0; j < nums.length; j++) {
            int want = target - nums[j];
            if (seen.containsKey(want)) {
                return new int[]{seen.get(want), j};
            }
            seen.put(nums[j], j);          // store AFTER checking, not before
        }
        return new int[]{-1, -1};          // per constraints this never happens
    }

    public static void main(String[] args) {
        int[] r = twoSum(new int[]{2, 7, 11, 15}, 9);
        System.out.println("indices = [" + r[0] + ", " + r[1] + "]");
        assert r[0] == 0 && r[1] == 1;

        r = twoSum(new int[]{3, 2, 4}, 6);            // not 0,0 — 3+3 not allowed
        assert r[0] == 1 && r[1] == 2;

        r = twoSum(new int[]{3, 3}, 6);               // duplicate value, distinct index
        assert r[0] == 0 && r[1] == 1;

        // dry-run trace (n = 4):
        //   j=0 want=7 seen{}  → put(2→0)
        //   j=1 want=2 FOUND → return [0,1]
        System.out.println("D01 PASS");
    }
}
```


### `D02MaxSubarray.java`

```java
/*
 * 02 · MAXIMUM SUBARRAY  —  Kadane's algorithm   (pattern: running best)
 *
 * PROBLEM:  contiguous subarray with the largest sum. [-2,1,-3,4,-1,2,1,-5,4] → 6.
 *
 * WHY KADANE WORKS (the interview proof they want):
 *   Let bestEnd[i] = max subarray that ENDS at index i.
 *   Option A: extend the best ending at i-1  →  bestEnd[i-1] + nums[i].
 *   Option B: start fresh at i              →  nums[i].
 *   So bestEnd[i] = max(nums[i], bestEnd[i-1] + nums[i]).
 *   The answer is the max over all bestEnd[i]. This is a 1-D DP in disguise.
 *
 * COMPLEXITY:  O(n) time, O(1) space.
 *
 * INTERVIEWER FOLLOW-UP:  "Return the actual subarray too?" →
 *   record bestStart whenever you restart; record global index range on update.
 */
public class D02MaxSubarray {
    public static int maxSubArray(int[] nums) {
        int bestEnd = nums[0];   // best subarray ENDING here
        int global = nums[0];    // best subarray seen anywhere
        for (int i = 1; i < nums.length; i++) {
            bestEnd = Math.max(nums[i], bestEnd + nums[i]);   // restart or extend
            global = Math.max(global, bestEnd);
        }
        return global;
    }

    public static int[] maxSubArrayWithRange(int[] nums) {    // follow-up
        int bestEnd = nums[0], global = nums[0];
        int start = 0, gStart = 0, gEnd = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > bestEnd + nums[i]) { start = i; bestEnd = nums[i]; }
            else bestEnd += nums[i];
            if (bestEnd > global) { global = bestEnd; gStart = start; gEnd = i; }
        }
        return new int[]{global, gStart, gEnd};
    }

    public static void main(String[] args) {
        int[] a = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("maxSubArray = " + maxSubArray(a));
        assert maxSubArray(a) == 6;
        assert maxSubArray(new int[]{1}) == 1;
        assert maxSubArray(new int[]{5, 4, -1, 7, 8}) == 23;
        assert maxSubArray(new int[]{-1, -2, -3}) == -1;      // all-negative trap
        assert maxSubArray(new int[]{-2, -1}) == -1;

        int[] r = maxSubArrayWithRange(a);
        System.out.println("max=" + r[0] + " range=[" + r[1] + "," + r[2] + "]");
        assert r[0] == 6 && r[1] == 3 && r[2] == 6;           // 4..6 = 4-1+2+1=6

        // dry-run on [-2,1,-3,4,-1,2,1]:
        // i bestEnd(restart?) global
        // 0    -2                     -2
        // 1    max(1,1)=1            1      ← restart from -2
        // 2    max(-3,-2)=-2         1
        // 3    max(4,2)=4            4      ← restart at 4
        // 4    max(-1,3)=3           4
        // 5    max(2,5)=5            5
        // 6    max(1,6)=6            6
        System.out.println("D02 PASS");
    }
}
```


### `D03LongestSubstring.java`

```java
/*
 * 03 · LONGEST SUBSTRING WITHOUT REPEATING CHARACTERS  —  Sliding Window
 *
 * PROBLEM:  "abcabcbb" → 3 ("abc"); "bbbbb" → 1; "pwwkew" → 3 ("wke").
 *
 * WINDOW ANATOMY (memorize this shape):
 *   right pointer extends the window one character at a time.
 *   while s[right] already in the window  →  shrink left.
 *   invariant: window always has DISTINCT characters.
 *
 * WHY O(n): right moves n times, left moves at most n times → ≤ 2n steps total.
 *
 * INTERVIEWER WILL ASK: "Prove your window is O(n), not O(n^2)."
 *   → each character enters the window once and leaves at most once.
 *
 * 2-pointer slide = "at most k distinct" family (replace lastSeen with a deque).
 */
import java.util.*;

public class D03LongestSubstring {
    public static int lengthOfLongestSubstring(String s) {
        Set<Character> window = new HashSet<>();
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            while (window.contains(c)) {
                window.remove(s.charAt(left));
                left++;
            }
            window.add(c);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        assert lengthOfLongestSubstring("abcabcbb") == 3;
        assert lengthOfLongestSubstring("bbbbb") == 1;
        assert lengthOfLongestSubstring("pwwkew") == 3;
        assert lengthOfLongestSubstring("") == 0;
        assert lengthOfLongestSubstring("aab") == 2;
        assert lengthOfLongestSubstring("dvdf") == 3;     // the trap: "vdf" not "abd"

        System.out.println("maxLen(\"abcabcbb\") = " + lengthOfLongestSubstring("abcabcbb"));
        System.out.println("maxLen(\"dvdf\")     = " + lengthOfLongestSubstring("dvdf"));

        // dry-run "dvdf":
        //   right=0 'd' → win {d}          best=1
        //   right=1 'v' → win {d,v}        best=2
        //   right=2 'd' → dup! remove 'd' from left (left=1), add back → {v,d} best=2
        //   right=3 'f' → {v,d,f}          best=3
        System.out.println("D03(later in repo passes)");
    }
}
```


### `D04ValidParentheses.java`

```java
/*
 * 04 · VALID PARENTHESES  —  Stack   (pattern: matching by symmetry)
 *
 * PROBLEM:  "()[]{}" → true, "(]" → false, "([)]" → false, "{[]}" → true.
 *
 * INTUITION: this is a nested-structure problem. When you see a CLOSER,
 *   the thing it closes must be the MOST-RECENT unclosed opener → LIFO → Stack.
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Why a stack and not a counter?"  →  a single counter can't remember
 *      WHICH kind of bracket is pending; nesting needs order, not just counts.
 *   Q: "Why do you push the closer instead of the opener (the classic trick)?"
 *      →  push the EXPECTED closer; then a reaching character can be compared
 *      with a bare peek() — no if/else chain for three bracket types.
 *   Q: "What if I only have ONE bracket type?"  →  treat it as a counter, O(1) space.
 *
 * COMPLEXITY:  O(n) time, O(n) space.
 */
import java.util.*;

public class D04ValidParentheses {
    public static boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(') stack.push(')');
            else if (c == '[') stack.push(']');
            else if (c == '{') stack.push('}');
            else if (stack.isEmpty() || stack.pop() != c) return false;
            // closer with a matching expected on top → fine; else invalid
        }
        return stack.isEmpty();          // leftover unclosed openers → invalid
    }

    public static void main(String[] args) {
        assert isValid("()") && isValid("()[]{}") && isValid("{[]}");
        assert !isValid("(]");
        assert !isValid("([)]");
        assert !isValid("(");
        assert isValid("((()))");
        assert isValid("");
        System.out.println("isValid(\"{[]}\") = " + isValid("{[]}"));
        System.out.println("isValid(\"([)]\") = " + isValid("([)]"));

        // dry-run "( [ { } ] )":
        //   push ')'    → [ ) ]
        //   push ']'    → [ ) ] ]
        //   push '}'    → [ ) ] } ]
        //   '}' pops }  → [ ) ] ]
        //   ']' pops ]  → [ ) ]
        //   ')' pops )  → [ ]  → empty → true
        System.out.println("D04 PASS");
    }
}
```


### `D05LinkedListTricks.java`

```java
/*
 * 05 · LINKED LIST TRICKS  —  reverse / middle / cycle   (the 3 super-tricks)
 *
 * TRICK 1 (dummy head): operate on dummy.next so removing the FIRST node
 *   needs no special case.
 * TRICK 2 (slow/fast): fast walks 2x. When fast lands, slow is at the MIDDLE
 *   (or, with the right offset, the node n-from-the-end).
 * TRICK 3 (reverse in place): save nxt BEFORE breaking cur.next — the most
 *   common bug in DSA interviews.
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Reverse it recursively too?"  →  prev carries across as a param;
 *      base case head.next==null returns head.
 *   Q: "Detect the cycle's START node, not just existence?"  →  after they meet,
 *      reset slow to head; advance BOTH one step; they meet at the cycle entry
 *      (Floyd's proof: distance from head = distance into the cycle).
 */
public class D05LinkedListTricks {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
        ListNode(int v, ListNode n) { val = v; next = n; }
    }

    // TRICK 3: iterative reverse, O(1) space
    public static ListNode reverseIterative(ListNode head) {
        ListNode prev = null, cur = head;
        while (cur != null) {
            ListNode nxt = cur.next;      // SAVE before breaking
            cur.next = prev;
            prev = cur;
            cur = nxt;
        }
        return prev;
    }

    // reverse, recursive flavor
    public static ListNode reverseRecursive(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode rest = reverseRecursive(head.next);
        head.next.next = head;            // make the following node point back at me
        head.next = null;                 // sever the old forward link
        return rest;
    }

    // TRICK 2: middle of the list (2nd middle when even length)
    public static ListNode middleNode(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // TRICK 2 variant: has cycle?
    public static boolean hasCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    // cycle START node
    public static ListNode cycleStart(ListNode head) {
        ListNode slow = head, fast = head;
        boolean cycle = false;
        while (fast != null && fast.next != null) {
            slow = slow.next; fast = fast.next.next;
            if (slow == fast) { cycle = true; break; }
        }
        if (!cycle) return null;
        slow = head;
        while (slow != fast) { slow = slow.next; fast = fast.next; }
        return slow;
    }

    static ListNode of(int... vals) {
        ListNode head = new ListNode(0), t = head;
        for (int v : vals) { t.next = new ListNode(v); t = t.next; }
        return head.next;
    }
    static int[] toArr(ListNode h) {
        java.util.List<Integer> out = new java.util.ArrayList<>();
        for (; h != null; h = h.next) out.add(h.val);
        return out.stream().mapToInt(Integer::intValue).toArray();
    }
    static boolean eq(int[] a, int[] b) { return java.util.Arrays.equals(a, b); }

    public static void main(String[] args) {
        ListNode l = of(1, 2, 3, 4, 5);
        assert eq(toArr(reverseIterative(l)), new int[]{5, 4, 3, 2, 1});
        assert eq(toArr(reverseRecursive(of(1, 2, 3, 4, 5))), new int[]{5, 4, 3, 2, 1});
        assert middleNode(of(1, 2, 3, 4, 5)).val == 3;
        assert middleNode(of(1, 2, 3, 4)).val == 3;
        assert !hasCycle(of(1, 2, 3));
        ListNode cyc = of(3, 2, 0, -4);
        ListNode tail = cyc;
        while (tail.next != null) tail = tail.next;
        tail.next = cyc.next;                         // cycle at index 1
        assert hasCycle(cyc) && cycleStart(cyc).val == 2;

        System.out.println("reverse([1,2,3,4,5]) -> [5,4,3,2,1]");
        System.out.println("cycleStart value -> 2");
        System.out.println("D05 PASS");
    }
}
```


### `D06TreeTraversals.java`

```java
/*
 * 06 · TREE TRAVERSALS  —  inorder / preorder / postorder / level-order
 *
 * PROBLEM:  binary tree, print nodes in each order.
 *   Inorder on a BST  →  SORTED order. (The favourite interview follow-up.)
 *
 * INTERVIEWER WILL ASK:
 *   Q: "What's the time & space for each?"  →  O(n) time for all; recursion
 *      uses O(h) call-stack space (h = height, worst O(n) for a skew tree);
 *      BFS level-order uses O(w) for the queue (w = max width, worst O(n)).
 *   Q: "Iterative inorder?"  →  explicit stack: push left; pop, visit, go right.
 *   Q: "Why is inorder on a BST sorted?"  →  left < root < right by definition,
 *      so recursively visited = sorted walk.
 *
 * COMPLEXITY:  O(n) time each;  space O(h) for DFS, O(w) for BFS.
 */
import java.util.*;

public class D06TreeTraversals {
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static List<Integer> inorder(TreeNode r) {
        List<Integer> out = new ArrayList<>();
        in(r, out);
        return out;
    }
    private static void in(TreeNode r, List<Integer> out) {
        if (r == null) return;
        in(r.left, out); out.add(r.val); in(r.right, out);
    }

    public static List<Integer> preorder(TreeNode r) {
        List<Integer> out = new ArrayList<>();
        pre(r, out);
        return out;
    }
    private static void pre(TreeNode r, List<Integer> out) {
        if (r == null) return;
        out.add(r.val); pre(r.left, out); pre(r.right, out);
    }

    public static List<Integer> postorder(TreeNode r) {
        List<Integer> out = new ArrayList<>();
        post(r, out);
        return out;
    }
    private static void post(TreeNode r, List<Integer> out) {
        if (r == null) return;
        post(r.left, out); post(r.right, out); out.add(r.val);
    }

    // BFS level order
    public static List<List<Integer>> levelOrder(TreeNode r) {
        List<List<Integer>> out = new ArrayList<>();
        if (r == null) return out;
        Deque<TreeNode> q = new ArrayDeque<>();
        q.add(r);
        while (!q.isEmpty()) {
            int n = q.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                TreeNode t = q.poll();
                level.add(t.val);
                if (t.left != null) q.add(t.left);
                if (t.right != null) q.add(t.right);
            }
            out.add(level);
        }
        return out;
    }

    // iterative inorder with explicit stack
    public static List<Integer> inorderIterative(TreeNode r) {
        List<Integer> out = new ArrayList<>();
        Deque<TreeNode> st = new ArrayDeque<>();
        TreeNode cur = r;
        while (cur != null || !st.isEmpty()) {
            while (cur != null) { st.push(cur); cur = cur.left; }
            cur = st.pop();
            out.add(cur.val);
            cur = cur.right;
        }
        return out;
    }

    static TreeNode tree() {
        //    1
        //   / \
        //  2   3
        // / \   \
        //4   5   6
        TreeNode r = new TreeNode(1);
        r.left = new TreeNode(2); r.right = new TreeNode(3);
        r.left.left = new TreeNode(4); r.left.right = new TreeNode(5);
        r.right.right = new TreeNode(6);
        return r;
    }

    public static void main(String[] args) {
        TreeNode r = tree();
        System.out.println("inorder   " + inorder(r));
        System.out.println("preorder  " + preorder(r));
        System.out.println("postorder " + postorder(r));
        System.out.println("level     " + levelOrder(r));
        assert inorder(r).equals(Arrays.asList(4, 2, 5, 1, 3, 6));
        assert preorder(r).equals(Arrays.asList(1, 2, 4, 5, 3, 6));
        assert postorder(r).equals(Arrays.asList(4, 5, 2, 6, 3, 1));
        assert inorderIterative(r).equals(Arrays.asList(4, 2, 5, 1, 3, 6));
        // BST check: build a BST, inorder must be sorted
        TreeNode b = new TreeNode(5);
        b.left = new TreeNode(3); b.right = new TreeNode(8);
        b.left.right = new TreeNode(4);
        List<Integer> io = inorder(b);
        for (int i = 1; i < io.size(); i++) assert io.get(i - 1) <= io.get(i);
        System.out.println("BST inorder sorted ✓");
        System.out.println("D06 PASS");
    }
}
```


### `D07BinarySearch.java`

```java
/*
 * 07 · BINARY SEARCH  —  the 4 shapes + search on the answer
 *
 * PROBLEM:  classic sorted search, plus the interview super-powers:
 *   lower bound (first index where predicate is true),
 *   upper bound (last index where predicate is true),
 *   binary search on the ANSWER (min capacity/week such that ...).
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Why can binary search apply on a NON-sorted array like 'min days
 *      needed given capacity'?"  →  monotonicity: if capacity c works, then
 *      c+1 also works → the predicate is a monotone staircase → binary search.
 *   Q: "What's the invariant for the lower-bound loop?"  →
 *      lo is always 'not good', hi is always 'good'; loop until lo+1 == hi.
 *   Q: "Off-by-one how do you keep it correct?"  →
 *      int mid = lo + (hi - lo) / 2  (NOT (lo+hi)/2 → overflow);
 *      the terminal check is lo+1 < hi.
 *
 * COMPLEXITY:  O(log n) per search.  O(1) space.
 */
public class D07BinarySearch {

    // shape 1: exact value — return index or -1
    public static int exact(int[] a, int target) {
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] == target) return mid;
            else if (a[mid] < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }

    // shape 2: lower bound — first index where pred(mid) is true
    // pred must be a monotone false...true staircase
    public static int lowerBound(int n, java.util.function.Predicate<Integer> pred) {
        int lo = 0, hi = n;                    // hi = n is EXCLUSIVE "true zone"
        while (lo + 1 < hi) {
            int mid = lo + (hi - lo) / 2;      // pre-computed boolean[j] = pred
            if (pred.test(mid)) hi = mid;
            else lo = mid;
        }
        return hi;                              // first index that tested true
    }

    // shape 4: binary search on the answer
    // min capacity such that items can ship within `days`
    public static int shipWithinDays(int[] weights, int days) {
        int lo = 0;                             // sum of remaining = weights[0]
        int hi = 0;
        for (int w : weights) { hi += w; lo = Math.max(lo, w); }
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            int d = 1, sum = 0;
            for (int w : weights) {
                if (sum + w > mid) { d++; sum = 0; }
                sum += w;
            }
            if (d <= days) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }

    // shape 4b: min speed to eat all bananas within h hours
    public static int minEatingSpeed(int[] piles, int h) {
        int lo = 1, hi = 0;
        for (int p : piles) hi = Math.max(hi, p);
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            long hrs = 0;
            for (int p : piles) hrs += (p + mid - 1) / mid;   // ceil division
            if (hrs <= h) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }

    public static void main(String[] args) {
        int[] a = {1, 3, 5, 7, 9};
        assert exact(a, 7) == 3;
        assert exact(a, 4) == -1;
        assert exact(new int[]{1}, 1) == 0;

        // lower bound: first index >= 5 in [0..9]
        int lb = lowerBound(10, i -> i >= 5);
        assert lb == 5;

        assert shipWithinDays(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 5) == 15;
        assert shipWithinDays(new int[]{3, 2, 2, 4, 1, 4}, 3) == 6;
        assert minEatingSpeed(new int[]{3, 6, 7, 11}, 8) == 4;
        assert minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 5) == 30;

        System.out.println("exact([1,3,5,7,9], 7) = 3");
        System.out.println("lowerBound(first >=5) = " + lb);
        System.out.println("shipWithinDays(...)   = 15");
        System.out.println("minEatingSpeed(...)   = 4");

        // classic binary-search dry-run for target=7 on [1,3,5,7,9] (len 5):
        //   lo=0 hi=4 mid=2 a[mid]=5 <7 → lo=3
        //   lo=3 hi=4 mid=3 a[mid]=7 ==7 → return 3
        System.out.println("D07 PASS");
    }
}
```


### `D08Backtracking.java`

```java
/*
 * 08 · BACKTRACKING  —  subsets / permutations / N-Queens
 *
 * THE UNIVERSAL SKELETON:
 *   void backtrack(path, choices) {
 *       if (isDone(path)) { add a copy; return; }
 *       for (choice : choices) {
 *           if (invalid(choice)) continue;      // pruning (safety pruning)
 *           makeChoice(choice);                 // push onto path
 *           backtrack(...);                     // recurse
 *           undoChoice(choice);                 // POP — the backtrack
 *       }
 *   }
 *
 * INTERVIEWER WILL ASK:
 *   Q: "What's the time complexity of subsets / permutations / N-Queens?"
 *      →  subsets: O(n · 2^n) (2^n paths, each copied O(n));
 *         permutations: O(n · n!);
 *         N-Queens: O(n!) with pruning (each row tries n, then n-1, ...).
 *   Q: "Why do you remove the element after the recursive call?"  →
 *      the call shares ONE mutable path list; undoing leaves it clean for the
 *      next sibling branch. That remove() IS the 'backtrack'.
 *   Q: "Duplicates in input?"  →  sort first, then skip used[i] || (i>0 &&
 *      nums[i]==nums[i-1] && !used[i-1]) → prevents duplicate permutations.
 */
import java.util.*;

public class D08Backtracking {

    // SUBSETS — order doesn't matter, each element in/out
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> out = new ArrayList<>();
        sub(nums, 0, new ArrayList<>(), out);
        return out;
    }
    private static void sub(int[] nums, int i, List<Integer> path, List<List<Integer>> out) {
        out.add(new ArrayList<>(path));
        for (int j = i; j < nums.length; j++) {
            path.add(nums[j]);
            sub(nums, j + 1, path, out);
            path.remove(path.size() - 1);
        }
    }

    // PERMUTATIONS — order matters, all arrangements
    public static List<List<Integer>> permutations(int[] nums) {
        List<List<Integer>> out = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        perm(nums, used, new ArrayList<>(), out);
        return out;
    }
    private static void perm(int[] nums, boolean[] used, List<Integer> path, List<List<Integer>> out) {
        if (path.size() == nums.length) { out.add(new ArrayList<>(path)); return; }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            used[i] = true;
            path.add(nums[i]);
            perm(nums, used, path, out);
            used[i] = false;
            path.remove(path.size() - 1);        // the 'backtrack'
        }
    }

    // N-QUEENS — safe Queen placement on every row (n = 4 → 2 solutions)
    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> out = new ArrayList<>();
        int[] cols = new int[n];
        queens(0, n, cols, new boolean[n], new boolean[2 * n], new boolean[2 * n], out);
        return out;
    }
    private static void queens(int row, int n, int[] cols,
                               boolean[] col, boolean[] diag1, boolean[] diag2,
                               List<List<String>> out) {
        if (row == n) {
            List<String> board = new ArrayList<>();
            for (int r = 0; r < n; r++) {
                char[] line = new char[n];
                java.util.Arrays.fill(line, '.');
                line[cols[r]] = 'Q';
                board.add(new String(line));
            }
            out.add(board);
            return;
        }
        for (int c = 0; c < n; c++) {
            int d1 = row - c + n;                  // ↘ diagonal key
            int d2 = row + c;                      // ↙ diagonal key
            if (col[c] || diag1[d1] || diag2[d2]) continue;   // pruning
            col[c] = diag1[d1] = diag2[d2] = true;
            cols[row] = c;
            queens(row + 1, n, cols, col, diag1, diag2, out);
            col[c] = diag1[d1] = diag2[d2] = false;
        }
    }

    public static void main(String[] args) {
        List<List<Integer>> ss = subsets(new int[]{1, 2, 3});
        System.out.println("subsets([1,2,3]) count = " + ss.size());
        assert ss.size() == 8;                     // 2^3

        List<List<Integer>> pp = permutations(new int[]{1, 2, 3});
        System.out.println("permutations count = " + pp.size());
        assert pp.size() == 6;                     // 3!

        List<List<String>> ns = solveNQueens(4);
        System.out.println("N-Queens(4) solutions = " + ns.size());
        assert ns.size() == 2;
        for (List<String> board : ns) {
            for (String line : board) System.out.println("  " + line);
            System.out.println("  ---");
        }

        // subsets dry-run for [1,2,3] (this pattern is worth memorizing):
        //   i=0 [] → add []
        //   → push 1 → [1] add
        //     → push 2 → [1,2] add
        //       → push 3 → [1,2,3] add
        //       pop 3
        //     pop 2 → push 3 → [1,3] add
        //     pop 3
        System.out.println("D08 PASS");
    }
}
```


### `D09DpClassics.java`

```java
/*
 * 09 · DP CLASSICS  —  stairs / knapsack / LCS / coin change / edit distance
 *
 * THE 4-STEP DP MACHINE (memorize — it works on everything):
 *   1. DEFINE the state (what does dp[i] mean? dp[i][j] mean?)
 *   2. WRITE the recurrence (how does dp[i] depend on earlier states?)
 *   3. FIND base cases (the smallest states you fill by hand)
 *   4. ORDER the fills (tabulation bottom-up, or memoization top-down)
 *
 * INTERVIEWER WILL ASK:
 *   Q: "How do you KNOW this is DP?"  → overlapping subproblems +
 *      optimal substructure ("min/max/count ways" + 'choose/not choose').
 *   Q: "Memoize vs tabulate?"  → memo: easier to write from recursion, only
 *      visits reachable states; tabulate: no stack, can compress to 1D/2 vars.
 *   Q: "Can you bring the space down?"  → keep only the previous ROW (or two vars).
 */
public class D09DpClassics {

    // climb stairs: ways to reach step n using 1 or 2 steps
    // dp[i] = dp[i-1] + dp[i-2] ;  dp[1]=1 dp[2]=2
    public static int climbStairs(int n) {
        if (n <= 2) return n;
        int a = 1, b = 2;                     // O(1) space rolling
        for (int i = 3; i <= n; i++) { int c = a + b; a = b; b = c; }
        return b;
    }

    // 0/1 knapsack: max value with capacity W
    public static int knapsack(int W, int[] wt, int[] val) {
        int n = wt.length;
        int[] dp = new int[W + 1];
        for (int i = 0; i < n; i++)
            for (int w = W; w >= wt[i]; w--)        // backward: each item once
                dp[w] = Math.max(dp[w], dp[w - wt[i]] + val[i]);
        return dp[W];
    }

    // longest common subsequence
    public static int lcs(String a, String b) {
        int[][] dp = new int[a.length() + 1][b.length() + 1];
        for (int i = 1; i <= a.length(); i++)
            for (int j = 1; j <= b.length(); j++)
                if (a.charAt(i - 1) == b.charAt(j - 1))
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                else
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
        return dp[a.length()][b.length()];
    }

    // coin change: min coins to make amount (unbounded knapsack)
    public static int coinChange(int[] coins, int amount) {
        int INF = amount + 1;
        int[] dp = new int[amount + 1];
        java.util.Arrays.fill(dp, INF);
        dp[0] = 0;
        for (int a = 1; a <= amount; a++)
            for (int c : coins)
                if (c <= a)
                    dp[a] = Math.min(dp[a], dp[a - c] + 1);
        return dp[amount] > amount ? -1 : dp[amount];
    }

    // edit distance: min insert/delete/replace
    public static int editDistance(String a, String b) {
        int n = a.length(), m = b.length();
        int[][] dp = new int[n + 1][m + 1];
        for (int i = 0; i <= n; i++) dp[i][0] = i;
        for (int j = 0; j <= m; j++) dp[0][j] = j;
        for (int i = 1; i <= n; i++)
            for (int j = 1; j <= m; j++)
                if (a.charAt(i - 1) == b.charAt(j - 1))
                    dp[i][j] = dp[i - 1][j - 1];
                else
                    dp[i][j] = 1 + Math.min(dp[i - 1][j],
                                    Math.min(dp[i][j - 1], dp[i - 1][j - 1]));
        return dp[n][m];
    }

    public static void main(String[] args) {
        assert climbStairs(3) == 3;
        assert climbStairs(4) == 5;
        assert knapsack(7, new int[]{1, 3, 4, 5}, new int[]{1, 4, 5, 7}) == 9;
        assert lcs("abcde", "ace") == 3;
        assert lcs("abc", "abc") == 3;
        assert coinChange(new int[]{1, 2, 5}, 11) == 3;       // 5+5+1
        assert coinChange(new int[]{2}, 3) == -1;
        assert editDistance("horse", "ros") == 3;
        assert editDistance("intention", "execution") == 5;

        System.out.println("climbStairs(4)    = " + climbStairs(4));
        System.out.println("knapsack          = " + knapsack(7, new int[]{1,3,4,5}, new int[]{1,4,5,7}));
        System.out.println("lcs(\"abcde\",\"ace\") = " + lcs("abcde", "ace"));
        System.out.println("coinChange(11)    = " + coinChange(new int[]{1,2,5}, 11));
        System.out.println("editDistance      = " + editDistance("horse", "ros"));

        // climb-stairs dry-run (n=5):
        //   dp[1]=1 dp[2]=2
        //   i=3 → 3      i=4 → 5      i=5 → 8
        System.out.println("D09 PASS");
    }
}
```


### `D10GraphAlgorithms.java`

```java
/*
 * 10 · GRAPH ALGORITHMS  —  BFS / DFS / Dijkstra / topological sort / Union-Find
 *
 * THE FOUR WORKHORSES (memorize WHEN):
 *   BFS        → shortest path in UNWEIGHTED graph (queue, level counting)
 *   DFS        → reachability / connected components / cycles (stack or recursion)
 *   Topo sort  → ordering DEPENDENCIES (Kahn's: BFS on in-degree 0 nodes)
 *   Dijkstra   → shortest path WEIGHTED (min-heap of (dist, node))
 *   Union-Find → connectivity / dynamic edges (with path compression + rank)
 *
 * INTERVIEWER WILL ASK:
 *   Q: "BFS or DFS for shortest path?"  →  BFS explores level by level, so the
 *      first time you reach a node it is via a MINIMUM number of edges.
 *   Q: "Why does Dijkstra need a priority queue?"  →  greedy: always settle the
 *      closest unsettled node; without the heap, extracting the min is O(V).
 *   Q: "Why is BFS O(V+E) even with nested loops?"  →  every vertex enqueued
 *      once and every edge examined once → each edge is O(1) amortized.
 */
import java.util.*;

public class D10GraphAlgorithms {

    // ---- BFS: shortest path in an unweighted graph (grid of chars: 0 open, 1 blocked)
    public static int bfsShortest(int[][] grid, int[] src, int[] dst) {
        int R = grid.length, C = grid[0].length;
        int[][] dirs = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        Deque<int[]> q = new ArrayDeque<>();
        q.add(src);
        grid[src[0]][src[1]] = 1;                       // mark visited
        int steps = 0;
        while (!q.isEmpty()) {
            int n = q.size();
            for (int i = 0; i < n; i++) {
                int[] p = q.poll();
                if (p[0] == dst[0] && p[1] == dst[1]) return steps;
                for (int[] d : dirs) {
                    int nr = p[0] + d[0], nc = p[1] + d[1];
                    if (nr >= 0 && nr < R && nc >= 0 && nc < C && grid[nr][nc] == 0) {
                        grid[nr][nc] = 1;
                        q.add(new int[]{nr, nc});
                    }
                }
            }
            steps++;
        }
        return -1;
    }

    // ---- Union-Find with path compression + union by rank
    static class UnionFind {
        int[] parent, rank;
        UnionFind(int n) {
            parent = new int[n]; rank = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }
        int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]);   // path compression
            return parent[x];
        }
        void union(int a, int b) {
            int ra = find(a), rb = find(b);
            if (ra == rb) return;
            if (rank[ra] < rank[rb]) parent[ra] = rb;
            else if (rank[ra] > rank[rb]) parent[rb] = ra;
            else { parent[rb] = ra; rank[ra]++; }              // union by rank
        }
        boolean connected(int a, int b) { return find(a) == find(b); }
    }

    // ---- Topological sort (Kahn's algorithm, BFS on in-degree)
    public static List<Integer> topoSort(int n, List<List<Integer>> adj) {
        int[] indegree = new int[n];
        for (List<Integer> edges : adj)
            for (int v : edges) indegree[v]++;
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) if (indegree[i] == 0) q.add(i);
        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (int v : adj.get(u))
                if (--indegree[v] == 0) q.add(v);
        }
        return order;              // size < n → a cycle exists
    }

    // ---- Dijkstra: weighted shortest path from src
    public static int[] dijkstra(int n, List<List<int[]>> adj, int src) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) -> x[0] - y[0]);
        pq.add(new int[]{0, src});
        while (!pq.isEmpty()) {
            int[] top = pq.poll();
            int d = top[0], u = top[1];
            if (d != dist[u]) continue;                       // stale entry
            for (int[] e : adj.get(u)) {
                int v = e[0], w = e[1];
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.add(new int[]{dist[v], v});
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        // BFS on a grid: (0,0) → (2,2)
        int[][] grid = {
            {0, 0, 0},
            {1, 1, 0},
            {0, 0, 0}
        };
        assert bfsShortest(grid, new int[]{0, 0}, new int[]{2, 2}) == 4;
        System.out.println("BFS shortest path = " + 4);

        UnionFind uf = new UnionFind(6);
        uf.union(1, 2); uf.union(2, 3); uf.union(4, 5);
        assert uf.connected(1, 3) && !uf.connected(1, 4);
        uf.union(3, 4);
        assert uf.connected(1, 5);
        System.out.println("Union-Find connectivity ✓");

        // topo-sort for courses: 1 requires 0 ; 3 requires 1 ; etc.
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < 4; i++) adj.add(new ArrayList<>());
        adj.get(0).add(1); adj.get(1).add(2); adj.get(2).add(3);
        List<Integer> ord = topoSort(4, adj);
        assert ord.size() == 4;                                // no cycle
        System.out.println("topo order = " + ord);

        // Dijkstra
        List<List<int[]>> g = new ArrayList<>();
        for (int i = 0; i < 4; i++) g.add(new ArrayList<>());
        g.get(0).add(new int[]{1, 1}); g.get(0).add(new int[]{2, 4});
        g.get(1).add(new int[]{2, 2}); g.get(1).add(new int[]{3, 6});
        g.get(2).add(new int[]{3, 1});
        int[] d = dijkstra(4, g, 0);
        System.out.println("dijkstra dist to 3 = " + d[3]);
        assert d[3] == 4;                                      // 0→1→2→3 = 1+2+1

        System.out.println("D10 PASS");
    }
}
```


### `D11HeapProblems.java`

```java
/*
 * 11 · HEAP PROBLEMS  —  k-th largest / find median (two heaps)
 *
 * INTUITION:  a Min-Heap keeps the SMALLEST on top; a Max-Heap the LARGEST.
 *   "Top-K smallest"  →  Max-Heap of size K (evict the biggest to shrink).
 *   "Top-K largest"   →  Min-Heap of size K (evict the smallest to grow... no,
 *   keep K largest → Min-Heap, evict the top when size > K).
 *   Median stream     →  Max-Heap (lower half) + Min-Heap (upper half).
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Heap vs sort vs quickselect for k-th largest?"
 *      →  sort: O(n log n). heap: O(n + k log n) build then pop k times,
 *      or O(log n) per insert for streaming. quickselect: O(n) average.
 *   Q: "How does the two-heap median work?" → at most size-diff 1; the median
 *      is top of the larger heap (or average of both tops when equal).
 *   Q: "PriorityQueue in Java is a MIN-heap by default" → reverse with
 *      Comparator.reverseOrder() for max-heap.
 */
import java.util.*;

public class D11HeapProblems {

    // k-th largest in an array, using a Min-Heap of size k
    public static int kthLargest(int[] nums, int k) {
        PriorityQueue<Integer> min = new PriorityQueue<>();
        for (int v : nums) {
            min.add(v);
            if (min.size() > k) min.poll();        // drop smaller-than-kth items
        }
        return min.peek();
    }

    // find median from a data stream (two heaps)
    static class MedianFinder {
        PriorityQueue<Integer> lower, upper;       // max-heap lower, min-heap upper
        MedianFinder() {
            lower = new PriorityQueue<>(Comparator.reverseOrder());
            upper = new PriorityQueue<>();
        }
        void add(int v) {
            lower.add(v);
            upper.add(lower.poll());               // rebalance: keep halves equal
            if (upper.size() > lower.size()) lower.add(upper.poll());
        }
        double median() {
            if (lower.size() > upper.size()) return lower.peek();        // odd
            return (lower.peek() + upper.peek()) / 2.0;                  // even
        }
    }

    public static void main(String[] args) {
        assert kthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2) == 5;   // sorted: 6,5
        assert kthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4) == 4;
        System.out.println("kthLargest 2nd = " + 5);

        MedianFinder mf = new MedianFinder();
        for (int v : new int[]{5, 15, 1, 3}) mf.add(v);
        System.out.println("median = " + mf.median());
        assert Math.abs(mf.median() - 4.0) < 1e-9;   // sorted 1,3,5,15 → (3+5)/2=4

        MedianFinder m2 = new MedianFinder();
        m2.add(2); m2.add(1); m2.add(4);
        assert Math.abs(m2.median() - 2.0) < 1e-9;   // sorted 1,2,4 → 2
        System.out.println("D11 PASS");
    }
}
```


### `D12BitTricks.java`

```java
/*
 * 12 · BIT TRICKS  —  xor / lowbit / count set bits / power of two
 *
 * THE MAGIC PROPERTIES (know off-by-heart, with a mini-proof):
 *   a ^ a == 0        (everything cancels itself)
 *   a ^ 0 == a        (0 is the identity)
 *   a ^ b ^ a == b    (xor is associative → the odd-one-out trick)
 *   n & (n-1) clears the LOWEST set bit.
 *   n & (-n) ISOLATES the lowest set bit (two's complement negation).
 *
 * INTERVIEWER WILL ASK:
 *   Q: "How does n & (n-1) detect power-of-2?"  → a power of two has ONE bit;
 *      clearing it gives 0 → n>0 && (n & (n-1)) == 0.
 *   Q: "Counting set bits efficiently?"  → Brian Kernighan: n &= n-1 and count
 *      — O(number of set bits) not O(bits).
 *   Q: "Why does XOR solve 'single number'?" → every duplicate XORs to itself
 *      and cancels; only the singleton remains.
 */
import java.util.Arrays;

public class D12BitTricks {

    // single number — every elt appears twice except one
    public static int singleNumber(int[] nums) {
        int x = 0;
        for (int v : nums) x ^= v;      // pairs cancel to 0
        return x;
    }

    public static int countSetBits(int n) {     // Brian Kernighan
        int c = 0;
        while (n != 0) { n &= (n - 1); c++; }
        return c;
    }

    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    // lowest set bit: n & (-n)
    public static int lowbit(int n) { return n & (-n); }

    // count bits for 0..n (DP bit trick): dp[i] = dp[i >> 1] + (i & 1)
    public static int[] countBits(int n) {
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) dp[i] = dp[i >> 1] + (i & 1);
        return dp;
    }

    private static long add(int a, int b) {     // add without +
        while (b != 0) {
            int carry = a & b;
            a = a ^ b;                          // sum of bits without carries
            b = carry << 1;                     // shift carries left
        }
        return a;
    }

    public static void main(String[] args) {
        assert singleNumber(new int[]{4, 1, 2, 1, 2}) == 4;
        assert countSetBits(7) == 3;            // 111
        assert countSetBits(0) == 0;
        assert isPowerOfTwo(1) && isPowerOfTwo(16) && !isPowerOfTwo(12);
        assert lowbit(12) == 4;                 // 1100 → lowest bit 100
        assert lowbit(6) == 2;                  // 110 → 10
        int[] cb = countBits(5);
        assert cb[0] == 0 && cb[1] == 1 && cb[2] == 1 && cb[5] == 2;
        assert add(3, 5) == 8 && add(-2, 3) == 1;

        System.out.println("singleNumber([4,1,2,1,2]) = " + 4);
        System.out.println("countSetBits(7)   = " + countSetBits(7));
        System.out.println("lowbit(12)        = " + lowbit(12));
        System.out.println("countBits(0..5)   = " + Arrays.toString(cb));
        System.out.println("add(3,5)          = " + add(3, 5));

        // xor dry-run for [4,1,2,1,2]:
        //   x=4 → 4^1=5 → 5^2=7 → 7^1=6 → 6^2=4   ✓ the singleton survives
        System.out.println("D12 PASS");
    }
}
```

### `D13InsertInterval.java`

```java
/*
 * 13 · INSERT INTERVAL  —  the O(n) three-zone sweep
 *
 * Input is ALREADY sorted + non-overlapping. Insert newInterval and merge:
 *   1) BEFORE — copy intervals ending before new.start   (no overlap)
 *   2) MERGE  — absorb every interval whose start <= new.end
 *              new = [min(..., start), max(..., end)]
 *   3) AFTER  — append the merged interval, then the rest.
 *
 * KEY INSIGHT to state out loud: because intervals are sorted and disjoint,
 * the overlaps form ONE contiguous run — no interleaving possible. So a
 * single linear pass over the three zones is O(n); do NOT append+re-merge
 * (that's O(n log n) and shows you didn't exploit the sorted invariant).
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Why can't overlaps be split into two runs?"  → if X overlaps new,
 *      and new overlaps Y, continuity forces X and Y adjacent in sorted
 *      order; a gap between them would contradict non-overlap.
 *   Q: "Why compare intervals[i].end < new.start (strict) not <="?  →
 *      touching intervals [1,2],[3,5] are NOT overlapping; merge only when
 *      intervals[i].start <= new.end.
 */
import java.util.ArrayList;
import java.util.List;

public class D13InsertInterval {

    public static int[][] insert(int[][] intervals, int[] newI) {
        List<int[]> res = new ArrayList<>();
        int i = 0, n = intervals.length, s = newI[0], e = newI[1];

        while (i < n && intervals[i][1] < s) res.add(intervals[i++]);   // BEFORE

        while (i < n && intervals[i][0] <= e) {                         // MERGE run
            s = Math.min(s, intervals[i][0]);
            e = Math.max(e, intervals[i][1]);
            i++;
        }
        res.add(new int[]{s, e});                                       // the merged blob

        while (i < n) res.add(intervals[i++]);                          // AFTER

        return res.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        int[][] g1 = insert(new int[][]{{1,3},{6,9}}, new int[]{2,5});
        assert g1.length == 2 && g1[0][0] == 1 && g1[0][1] == 5 && g1[1][0] == 6 && g1[1][1] == 9;

        int[][] g2 = insert(new int[][]{{1,2},{3,5},{6,7},{8,10},{12,16}}, new int[]{4,8});
        // merge [3,5],[4,8],[6,7],[8,10] → [3,10]; keep [1,2],[12,16]
        assert g2.length == 3 && g2[0][0] == 1 && g2[0][1] == 2
            && g2[1][0] == 3 && g2[1][1] == 10 && g2[2][0] == 12 && g2[2][1] == 16;

        int[][] g3 = insert(new int[][]{}, new int[]{5,7});             // empty input
        assert g3.length == 1 && g3[0][0] == 5 && g3[0][1] == 7;

        int[][] g4 = insert(new int[][]{{1,5}}, new int[]{0,0});        // insert before
        assert g4.length == 2 && g4[0][0] == 0 && g4[0][1] == 0 && g4[1][0] == 1 && g4[1][1] == 5;

        int[][] g5 = insert(new int[][]{{1,5}}, new int[]{6,9});        // insert after
        assert g5.length == 2 && g5[0][0] == 1 && g5[0][1] == 5 && g5[1][0] == 6 && g5[1][1] == 9;

        System.out.println("insert([1,3],[6,9] + [2,5]) = [1,5][6,9]");
        System.out.println("insert([[1,2],[3,5],[6,7],[8,10],[12,16]] + [4,8]) = [1,2][3,10][12,16]");
        System.out.println("D13 PASS");
    }
}
```

### `D14LongestValidParentheses.java`

```java
/*
 * 14 · LONGEST VALID PARENTHESES  —  index-anchored stack + sentinel base
 *
 * Classic "isValid" pushes '(' and pops on ')'. For the LONGEST valid
 * substring we must also know WHERE each unmatched char sat. Seed the stack
 * with sentinel -1 so there is ALWAYS a baseline beneath the current run:
 *
 *   for i, c: '(' → push i        ')' → pop
 *       after pop: if stack empty → push i (new baseline)
 *                  else best = max(best, i - stack.peek())
 *
 *   stack.peek() is the index of the LAST UNMATCHED char, so
 *   i - stack.peek() = length of the valid run ending at i.
 *
 *   )()()) : s=-1
 *     i0 ')' pop(empty) → push 0 (base)        best 0
 *     i1 '(' push 1                            [0,1]
 *     i2 ')' pop 1 → base still 0 → best=2     [0]
 *     i3 '(' push 3                            [0,3]
 *     i4 ')' pop 3 → base 0 → best=4           [0]
 *     i5 ')' pop 0(empty) → push 5             best 4 ✓
 *
 * FOLLOW-UP (offer it): O(1)-space left-right counting — count '(' / ')';
 * reset both on a mismatch; do both directions to catch both imbalances.
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Why sentinel -1?"  → it's the index BEFORE position 0, so a match
 *      ending at i measures i - (-1) = i+1 (a full early run).
 *   Q: "Why index-anchored instead of char stack?" → after matching we need
 *      a REMOTE anchor (where the run last broke), not just the matched char.
 */
public class D14LongestValidParentheses {

    public static int longestValidParentheses(String s) {
        java.util.ArrayDeque<Integer> st = new java.util.ArrayDeque<>();
        st.push(-1);                                   // sentinel base
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') st.push(i);
            else {
                st.pop();                              // match — or pops sentinel
                if (st.isEmpty()) st.push(i);          // unmatched ')' → new base
                else best = Math.max(best, i - st.peek());
            }
        }
        return best;
    }

    // O(1) space variant: two passes, reset on imbalance.
    public static int longestValidParenthesesO1(String s) {
        int left = 0, right = 0, best = 0;
        for (int i = 0; i < s.length(); i++) {         // left → right
            if (s.charAt(i) == '(') left++; else right++;
            if (left == right) best = Math.max(best, 2 * right);
            else if (right > left) { left = 0; right = 0; }
        }
        left = right = 0;
        for (int i = s.length() - 1; i >= 0; i--) {    // right → left catches "(()"
            if (s.charAt(i) == '(') left++; else right++;
            if (left == right) best = Math.max(best, 2 * left);
            else if (left > right) { left = 0; right = 0; }
        }
        return best;
    }

    public static void main(String[] args) {
        assert longestValidParentheses("(())") == 4;
        assert longestValidParentheses(")()())") == 4;     // the LeetCode classic
        assert longestValidParentheses("(()") == 2;        // left-imbalanced
        assert longestValidParentheses(")(") == 0;
        assert longestValidParentheses("()(()") == 2;      // embedded valid run
        assert longestValidParentheses("") == 0;

        assert longestValidParenthesesO1("(()") == 2;      // the pass that catches this
        assert longestValidParenthesesO1(")()())") == 4;
        assert longestValidParenthesesO1("((()))") == 6;

        System.out.println("longestValidParentheses(\"(()\")  = " + 2);
        System.out.println("longestValidParentheses(\")()())\") = " + 4);
        System.out.println("longestValidParentheses(\"((()))\") = " + 6);
        System.out.println("D14 PASS");
    }
}
```

### `D15RegexMatching.java`

```java
/*
 * 15 · REGULAR EXPRESSION MATCHING  —  the "* ·" 2D DP (LeetCode 10)
 *
 * dp[i][j] = does text s[:i] match pattern p[:j]?  (dp[0][0] = true)
 * Scan the PATTERN (j is the driving axis):
 *
 *   if p[j-1] is a letter or '.'  → dp[i][j] = dp[i-1][j-1] && match(s[i-1], p[j-1])
 *   if p[j-1] == '*'  (preceded by c = p[j-2]):
 *        zero times:  dp[i][j]  |= dp[i][j-2]                       (skip c*)
 *        ≥1 times:    dp[i][j]  |= dp[i-1][j] && match(s[i-1], c)
 *
 * THE THREE TRAPS:
 *   1) empty prefixes — "a*b*" matches "" because each * can skip → dp[0][j]
 *      must be fillable; base row dp[0][0] = T only.
 *   2) '*' never leads a pairing — it always follows c, so j-2 is safe.
 *   3) the ≥1-times rule uses dp[i-1][j] (SAME column), stretching c* across
 *      many text chars — that's why "c*" matches "ccccc".
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Why not greedy single-pass?"  → the * can either skip or consume;
 *      the choice at each * affects every later state → overlapping
 *      subproblems → memoize the (i,j) state.
 *   Q: "Space optimize?"  → 1D row [j] recomputed each i (O(n)); note '*' needs
 *      dp[i-1][j] and dp[i][j-2], both reachable in one row pass.
 */
public class D15RegexMatching {

    public static boolean isMatch(String s, String p) {
        int m = s.length(), n = p.length();
        boolean[][] dp = new boolean[m + 1][n + 1];
        dp[0][0] = true;

        // empty-text base row: "a*b*" state fills via the j-2 skip rule
        for (int j = 2; j <= n; j++)
            if (p.charAt(j - 1) == '*') dp[0][j] = dp[0][j - 2];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                char pc = p.charAt(j - 1);
                if (pc == '*') {
                    char c = p.charAt(j - 2);                      // char before *
                    // zero times (skip)   OR   one+ times (stretch)
                    dp[i][j] = dp[i][j - 2]
                            || (boolMatch(s.charAt(i - 1), c) && dp[i - 1][j]);
                } else {
                    dp[i][j] = boolMatch(s.charAt(i - 1), pc) && dp[i - 1][j - 1];
                }
            }
        }
        return dp[m][n];
    }

    private static boolean boolMatch(char sc, char pc) {   // '.' = any single char
        return pc == '.' || sc == pc;
    }

    public static void main(String[] args) {
        assert !isMatch("aa", "a");            // a doesn't cover aa
        assert isMatch("aa", "a*");            // one a* covers both
        assert isMatch("ab", ".*");            // .* = any run
        assert isMatch("aab", "c*a*b");        // c* zero, a*b
        assert isMatch("mississippi", "mis*is*p*.") == false;
        assert isMatch("mississippi", "mis*is*ip*.");
        assert isMatch("", "a*b*");            // empty text, both star-skip
        assert isMatch("", "");

        System.out.println("isMatch(\"aa\", \"a*\")     = true");
        System.out.println("isMatch(\"ab\", \".*\")     = true");
        System.out.println("isMatch(\"aab\", \"c*a*b\") = true");
        System.out.println("isMatch(\"xaabyc\", \"xa*b.c\") = " + isMatch("xaabyc", "xa*b.c"));
        System.out.println("D15 PASS");
    }
}
```

### `D16LruCache.java`

```java
/*
 * 16 · LRU CACHE  —  design an O(1) get/put cache
 *
 * TWO ANSWERS (interviewers want the underlying idea, not the library):
 *   (1) Java built-in: LinkedHashMap with accessOrder=true + removeEldestEntry.
 *       Legal in interviews ("the production answer"), but ALWAYS offer (2).
 *   (2) Manual: HashMap<key, Node> + doubly-linked list. get → move to head;
 *       put → evict tail when full. Every op touches a Map entry + 2-3 pointer
 *       swaps → O(1) each. This is the "write a cache from scratch" answer.
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Why do you need a list at all if the map is O(1)?"  → the map gives
 *      O(1) RANDOM access; the list gives O(1) RECENCY order (which to evict).
 *      Map alone has no order; list alone has no lookup.
 *   Q: "Why doubly-linked not singly?"  → moving a node to the head needs its
 *      PREVIOUS pointer; singly-linked can't do that in O(1).
 *   Q: "Which end evicts?"  → tail = least-recently-used; head = most recent.
 */
import java.util.HashMap;
import java.util.Map;

public class D16LruCache {
    private static final int CAP = 2;
    private final Map<Integer, Integer> cache;

    public D16LruCache() {
        // accessOrder=true → every get()/put() bumps recency automatically
        cache = new java.util.LinkedHashMap<>(16, 0.75f, true) {
            protected boolean removeEldestEntry(Map.Entry<Integer, Integer> e) {
                return size() > CAP;
            }
        };
    }

    public int get(int key) {
        Integer v = cache.get(key);
        return v == null ? -1 : v;
    }

    public void put(int key, int value) {
        cache.put(key, value);
    }

    // ---- the from-scratch version using a manual doubly-linked list ----
    static class Node {
        int k, v; Node prev, next;
        Node(int k, int v) { this.k = k; this.v = v; }
    }

    static class ManualLRU {
        private final int cap;
        private final Map<Integer, Node> m = new HashMap<>();
        private final Node head = new Node(0, 0);   // dummy head
        private final Node tail = new Node(0, 0);   // dummy tail

        ManualLRU(int capacity) {
            cap = capacity;
            head.next = tail; tail.prev = head;
        }

        private void addHead(Node n) {
            n.next = head.next; n.next.prev = n;
            n.prev = head; head.next = n;
        }

        private void remove(Node n) {
            n.prev.next = n.next; n.next.prev = n.prev;
        }

        public int get(int key) {
            Node n = m.get(key);
            if (n == null) return -1;
            remove(n); addHead(n);           // touch → move to front
            return n.v;
        }

        public void put(int key, int value) {
            Node n = m.get(key);
            if (n != null) {
                n.v = value; remove(n); addHead(n);
            } else {
                n = new Node(key, value);
                m.put(key, n); addHead(n);
                if (m.size() > cap) {        // evict tail (least recent)
                    Node last = tail.prev;
                    remove(last); m.remove(last.k);
                }
            }
        }
    }

    public static void main(String[] args) {
        D16LruCache l = new D16LruCache();            // cap 2
        l.put(1, 1); l.put(2, 2);
        assert l.get(1) == 1;                          // [2,1]
        l.put(3, 3);                                   // evict 2
        assert l.get(2) == -1;
        assert l.get(3) == 3;
        l.put(4, 4);                                   // evict 1
        assert l.get(1) == -1 && l.get(3) == 3 && l.get(4) == 4;

        ManualLRU m = new ManualLRU(2);
        m.put(1, 1); m.put(2, 2);
        assert m.get(1) == 1;
        m.put(3, 3);
        assert m.get(2) == -1 && m.get(1) == 1 && m.get(3) == 3;

        System.out.println("LRU(cap=2): put 1,2 → get(1)=1 → put 3 ⇒ get(2)=-1, get(3)=3");
        System.out.println("ManualLRU: same result under custom DLL");
        System.out.println("D16 PASS");
    }
}
```

### `D17TreeProblems.java`

```java
/*
 * 17 · TREE PROBLEMS  —  depth, invert, validate BST, LCA, kth smallest
 *
 * The five that appear across every company. Core insight: a binary tree is
 * "root + left subtree + right subtree", so recursion with a running value is
 * the default. BST questions add the (lo, hi) bound view.
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Validate BST — why compare to (lo,hi) not just parent?"  → a node that
 *      is < its parent but > an ANCESTOR on the other branch is invalid;
 *      e.g. 5 as right child of 3, with root 10. Parent-only check misses it.
 *   Q: "Kth smallest in BST — why iterative inorder?"  → inorder is sorted;
 *      popping k times stops early (O(h+k), not O(n)).
 *   Q: "LCA — why does the first node with both subtrees matching win?"  →
 *      it's the deepest node separating p and q; anything above it still has
 *      both, anything below has at most one.
 */
public class D17TreeProblems {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static int maxDepth(TreeNode root) {
        return root == null ? 0 : 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    public static TreeNode invertTree(TreeNode root) {
        if (root == null) return null;
        TreeNode t = root.left; root.left = root.right; root.right = t;
        invertTree(root.left); invertTree(root.right);
        return root;
    }

    public static boolean isValidBST(TreeNode root) {
        return isBst(root, Long.MIN_VALUE, Long.MAX_VALUE);   // Long for -2^31..2^31-1 safety
    }

    private static boolean isBst(TreeNode n, long lo, long hi) {
        if (n == null) return true;
        if (n.val <= lo || n.val >= hi) return false;
        return isBst(n.left, lo, n.val) && isBst(n.right, n.val, hi);
    }

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) return root;
        TreeNode L = lowestCommonAncestor(root.left, p, q);
        TreeNode R = lowestCommonAncestor(root.right, p, q);
        if (L != null && R != null) return root;   // both sides → this is LCA
        return L != null ? L : R;
    }

    public static int kthSmallest(TreeNode root, int k) {   // BST → inorder sorted
        var st = new java.util.ArrayDeque<TreeNode>();
        TreeNode cur = root;
        while (cur != null || !st.isEmpty()) {
            while (cur != null) { st.push(cur); cur = cur.left; }
            cur = st.pop();
            if (--k == 0) return cur.val;
            cur = cur.right;
        }
        return -1;
    }

    public static boolean hasPathSum(TreeNode root, int sum) {
        if (root == null) return false;
        if (root.left == null && root.right == null) return root.val == sum;
        return hasPathSum(root.left, sum - root.val) || hasPathSum(root.right, sum - root.val);
    }

    public static void main(String[] args) {
        //         4
        //       /   \
        //      2     6
        //     / \   / \
        //    1   3 5   7
        TreeNode r = new TreeNode(4);
        TreeNode p = r.left = new TreeNode(2);  p.left = new TreeNode(1); p.right = new TreeNode(3);
        TreeNode q = r.right = new TreeNode(6); q.left = new TreeNode(5); q.right = new TreeNode(7);
        assert maxDepth(r) == 3;
        assert isValidBST(r);
        assert !isValidBST(new TreeNode(5) {{ left = new TreeNode(6); }});  // left > parent
        assert lowestCommonAncestor(r, p.left, p.right) == p;
        assert lowestCommonAncestor(r, p.left, q.right) == r;
        assert kthSmallest(r, 3) == 3;      // inorder 1,2,3,4,5,6,7
        assert hasPathSum(r, 7);            // 4+2+1
        assert !hasPathSum(r, 99);

        TreeNode inv = invertTree(new TreeNode(4){{ left = p; }});
        // after invert: the old left subtree (depth 3) moved to the RIGHT side
        assert inv.left == null && inv.right != null && maxDepth(inv) == 3;

        System.out.println("maxDepth(3-level tree) = 3");
        System.out.println("isValidBST ✓, kthSmallest(4-level, k=3) = 3, LCA(1,3) = 2");
        System.out.println("D17 PASS");
    }
}
```

### `D18SerializeTree.java`

```java
/*
 * 18 · SERIALIZE / DESERIALIZE BINARY TREE  —  preorder + null markers
 *
 * Encode any binary tree (not just BST) into a string and rebuild it.
 * Preorder with a null marker ('#') is the classic: every node writes itself,
 * then left, then right, writing # for a null child. Because preorder visits
 * the root before its subtree, scanning the token stream left→right rebuilds
 * the exact same structure with NO extra info.
 *
 *     1              "1,2,#,#,3,4,#,#,5,#,#"
 *    / \
 *   2   3
 *      / \
 *     4   5
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Why preorder, not inorder?"  → inorder of a tree is ambiguous to
 *      rebuild (no position info from a flat stream); preorder puts each root
 *      before its children so a cursor rebuilds deterministically.
 *   Q: "What null marker would you pick if values can be any string?"  →
 *      a sentinel that cannot appear in data (e.g. "null"), or escape
 *      data values; standard practice is reserve a token + count nodes.
 *   Q: "Space?"  → 2n+1 tokens, O(n). Time O(n).
 */
import java.util.ArrayDeque;

public class D18SerializeTree {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        ser(root, sb);
        return sb.toString();
    }

    private static void ser(TreeNode n, StringBuilder sb) {
        if (n == null) { sb.append("#,"); return; }
        sb.append(n.val).append(',');
        ser(n.left, sb);
        ser(n.right, sb);
    }

    public static TreeNode deserialize(String data) {
        ArrayDeque<String> q = new ArrayDeque<>(java.util.Arrays.asList(data.split(",")));
        return de(q);
    }

    private static TreeNode de(ArrayDeque<String> q) {
        String t = q.poll();
        if (t == null || t.equals("#") || t.isEmpty()) return null;
        TreeNode n = new TreeNode(Integer.parseInt(t));
        n.left = de(q);
        n.right = de(q);
        return n;
    }

    private static String flat(TreeNode n) {   // preorder helper for the assert
        StringBuilder sb = new StringBuilder();
        ser(n, sb);
        return sb.toString();
    }

    public static void main(String[] args) {
        TreeNode r = new TreeNode(1);
        r.left = new TreeNode(2);
        r.right = new TreeNode(3);
        r.right.left = new TreeNode(4);
        r.right.right = new TreeNode(5);

        String enc = serialize(r);
        assert enc.equals("1,2,#,#,3,4,#,#,5,#,#,");
        TreeNode back = deserialize(enc);
        assert flat(back).equals(enc);                       // round-trip identity

        assert serialize(null).equals("#,");
        assert deserialize("#,") == null;
        assert flat(deserialize("")).equals("#,");

        TreeNode single = deserialize("42,#,#,");
        assert single.val == 42 && single.left == null && single.right == null;

        System.out.println("serialize(1,2,3,4,5)  = \"1,2,#,#,3,4,#,#,5,#,#,\"");
        System.out.println("deserialize round-trip = identical preorder");
        System.out.println("D18 PASS");
    }
}
```

### `D19GridAndGraph.java`

```java
/*
 * 19 · GRID & GRAPH CLASSICS  —  islands, max area, clone graph, word ladder
 *
 * The four graph questions that recur: count islands (flood fill), max island
 * area, clone a possibly-cyclic graph, and shortest transform ("word ladder").
 * They share the same skeleton: pick a traversal (BFS for levels/steps, DFS for
 * reachability/area), track visited, pass state (component id, area, distance).
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Why can you 'sink' the island (mark '0') instead of a visited set?"
 *      → the grid cells ARE the graph nodes; destroying an island permanently
 *        excludes it from later counts — O(1) space, no parallel structure.
 *   Q: "Clone Graph — why the map from original→clone BEFORE recursing?"
 *      → graphs are cyclic; memoizing the clone as you first meet a node stops
 *        infinite recursion and reuses one clone per original.
 *   Q: "Word Ladder — why BFS not DFS?"  → each step adds one letter; the
 *        first time you reach target via BFS is the FEWEST steps (unweighted
 *        shortest path = level count).
 */
import java.util.*;

public class D19GridAndGraph {

    // ---- Number of Islands (grid flood fill, DFS) ----
    public static int numIslands(char[][] g) {
        int n = 0, R = g.length, C = g[0].length;
        for (int i = 0; i < R; i++)
            for (int j = 0; j < C; j++)
                if (g[i][j] == '1') { n++; sink(g, i, j); }
        return n;
    }

    private static void sink(char[][] g, int i, int j) {
        if (i < 0 || j < 0 || i >= g.length || j >= g[0].length || g[i][j] != '1') return;
        g[i][j] = '0';
        sink(g, i + 1, j); sink(g, i - 1, j); sink(g, i, j + 1); sink(g, i, j - 1);
    }

    // ---- Max Area of Island ----
    public static int maxAreaIsland(int[][] g) {
        int best = 0;
        for (int i = 0; i < g.length; i++)
            for (int j = 0; j < g[i].length; j++)
                if (g[i][j] == 1) best = Math.max(best, area(g, i, j));
        return best;
    }

    private static int area(int[][] g, int i, int j) {
        if (i < 0 || j < 0 || i >= g.length || j >= g[i].length || g[i][j] != 1) return 0;
        g[i][j] = 0;
        return 1 + area(g, i + 1, j) + area(g, i - 1, j) + area(g, i, j + 1) + area(g, i, j - 1);
    }

    // ---- Clone Graph (may be cyclic) ----
    static class Node {
        int val;
        List<Node> neighbors = new ArrayList<>();
        Node(int v) { val = v; }
    }

    public static Node cloneGraph(Node src) {
        return cg(src, new HashMap<>());
    }

    private static Node cg(Node n, Map<Node, Node> seen) {
        if (n == null) return null;
        if (seen.containsKey(n)) return seen.get(n);      // cycle guard + reuse
        Node copy = new Node(n.val);
        seen.put(n, copy);
        for (Node nb : n.neighbors) copy.neighbors.add(cg(nb, seen));
        return copy;
    }

    // ---- Word Ladder (shortest transform, BFS levels) ----
    public static int ladderLength(String begin, String end, List<String> wordList) {
        Set<String> words = new HashSet<>(wordList);
        if (!words.contains(end)) return 0;
        ArrayDeque<String> q = new ArrayDeque<>();
        q.add(begin);
        int steps = 1;
        while (!q.isEmpty()) {
            int sz = q.size();
            for (int k = 0; k < sz; k++) {
                String cur = q.poll();
                char[] cs = cur.toCharArray();
                for (int i = 0; i < cs.length; i++) {
                    char orig = cs[i];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == orig) continue;
                        cs[i] = c;
                        String nxt = new String(cs);
                        if (nxt.equals(end)) return steps + 1;
                        if (words.remove(nxt)) q.add(nxt);
                    }
                    cs[i] = orig;
                }
            }
            steps++;
        }
        return 0;
    }

    public static void main(String[] args) {
        assert numIslands(new char[][]{
            {'1','1','0','0'}, {'1','1','0','0'}, {'0','0','1','0'}, {'0','0','0','1'}
        }) == 3;

        assert maxAreaIsland(new int[][]{
            {0,0,1,0,0,0,0,1,0,0,0,0,0},
            {0,0,0,0,0,0,0,1,1,1,0,0,0},
            {0,1,1,0,1,0,0,0,0,0,0,0,0},
            {0,1,0,0,1,1,0,0,1,0,1,0,0},
            {0,1,0,0,1,1,0,0,1,1,1,0,0},
            {0,0,0,0,0,0,0,0,0,0,1,0,0},
            {0,0,0,0,0,0,0,1,1,1,0,0,0},
            {0,0,0,0,0,0,0,1,1,0,0,0,0}
        }) == 6;

        Node a = new Node(1), b = new Node(2), c = new Node(3);
        a.neighbors.add(b); a.neighbors.add(c); b.neighbors.add(a); c.neighbors.add(a);
        Node ca = cloneGraph(a);
        assert ca != a && ca.val == 1 && ca.neighbors.size() == 2
            && ca.neighbors.get(0) != b && ca.neighbors.get(0).neighbors.get(0) == ca;

        assert ladderLength("hit", "cog",
            List.of("hot","dot","dog","lot","log","cog")) == 5;   // hit→hot→dot→dog→cog

        System.out.println("numIslands(4x4) = 3, maxAreaIsland = 6");
        System.out.println("cloneGraph(cyclic) distinct ✓, ladderLength(hit→cog) = 5");
        System.out.println("D19 PASS");
    }
}
```

### `D20Intervals.java`

```java
/*
 * 20 · INTERVALS  —  merge, can-attend-all, and min meeting rooms
 *
 * The interval family runs on ONE idea: SORT BY START (or end) to turn
 * "overlap" into a linear-order check. Merge = walk sorted and extend the
 * current [s,e] when next.start <= e. Meeting Rooms = any overlap → false
 * (compare to previous end). Meeting Rooms II = the CHRONOLOGICAL sweep:
 * sort starts and ends separately, two pointers; each new start that has no
 * freed room allocates one.
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Merge Intervals — why is sort+scan O(n log n) and optimal?"  → after
 *      sorting by start, overlaps are contiguous: any interval starting ≤ the
 *      current end merges. Sorting is the information-theoretic floor for
 *      detecting arbitrary overlaps.
 *   Q: "Meeting Rooms II — why min-heap, not just 'max overlap'?"  → heap of
 *      end-times: when a meeting starts, free the rooms whose end ≤ start
 *      (pop), then assign. Answer = max heap size. The sweep is the O(n log n)
 *      alternative interviewers accept. State both.
 */
import java.util.Arrays;
import java.util.PriorityQueue;

public class D20Intervals {

    public static int[][] merge(int[][] iv) {
        Arrays.sort(iv, (x, y) -> Integer.compare(x[0], y[0]));
        java.util.List<int[]> out = new java.util.ArrayList<>();
        int s = iv[0][0], e = iv[0][1];
        for (int i = 1; i < iv.length; i++) {
            if (iv[i][0] <= e) e = Math.max(e, iv[i][1]);   // overlaps → extend
            else { out.add(new int[]{s, e}); s = iv[i][0]; e = iv[i][1]; }
        }
        out.add(new int[]{s, e});
        return out.toArray(new int[0][]);
    }

    public static boolean canAttendAll(int[][] iv) {
        Arrays.sort(iv, (x, y) -> Integer.compare(x[0], y[0]));
        for (int i = 1; i < iv.length; i++)
            if (iv[i][0] < iv[i - 1][1]) return false;   // start < prev END → clash
        return true;
    }

    public static int minMeetingRooms(int[][] iv) {
        Arrays.sort(iv, (x, y) -> Integer.compare(x[0], y[0]));
        PriorityQueue<Integer> ends = new PriorityQueue<>();   // end-times of active rooms
        int rooms = 0;
        for (int[] m : iv) {
            while (!ends.isEmpty() && ends.peek() <= m[0]) ends.poll();  // free rooms
            ends.offer(m[1]);
            rooms = Math.max(rooms, ends.size());
        }
        return rooms;
    }

    public static void main(String[] args) {
        int[][] merged = merge(new int[][]{{1,3},{2,6},{8,10},{15,18}});
        assert merged.length == 3 && merged[0][0] == 1 && merged[0][1] == 6
            && merged[1][0] == 8 && merged[1][1] == 10 && merged[2][0] == 15 && merged[2][1] == 18;

        assert canAttendAll(new int[][]{{0,30},{5,10},{15,20}}) == false;
        assert canAttendAll(new int[][]{{7,10},{2,4}}) == true;

        assert minMeetingRooms(new int[][]{{0,30},{5,10},{15,20}}) == 2;
        assert minMeetingRooms(new int[][]{{7,10},{2,4}}) == 1;
        assert minMeetingRooms(new int[][]{{0,10},{10,20},{15,25}}) == 2;   // [10,20] vs [15,25]

        System.out.println("merge([[1,3],[2,6],[8,10],[15,18]]) = [1,6][8,10][15,18]");
        System.out.println("canAttendAll(overlap) = false; minMeetingRooms = 2");
        System.out.println("D20 PASS");
    }
}
```

### `D21TopKMedian.java`

```java
/*
 * 21 · TOP-K & MEDIAN  —  the "small heap" and "two-heap" patterns
 *
 * Top-K Frequent: count all, then keep a MIN-heap of the k largest counts
 * (pop whenever size > k → the smallest is ejected). O(n log k), better than
 * O(n log n) sort. The fine point is comparing heap entries by the FREQUENCY
 * counted in the map, not by the value itself.
 *
 * Median Finder: two heaps — a MAX-heap of the smaller half, a MIN-heap of the
 * larger half. Keep sizes balanced (±1). peek median from the larger top. Each
 * add() ~ O(log n). This is THE streaming-median answer ("find median of a
 * growing data stream") and ALSO 'Sliding Window Median' with lazy removals.
 */
import java.util.*;

public class D21TopKMedian {

    // ---- Top K Frequent Elements ----
    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int v : nums) cnt.merge(v, 1, Integer::sum);

        PriorityQueue<Integer> heap = new PriorityQueue<>(                            // MIN-heap by count
            (a, b) -> Integer.compare(cnt.get(a), cnt.get(b)));
        for (int key : cnt.keySet()) {
            heap.offer(key);
            if (heap.size() > k) heap.poll();        // eject the least-frequent
        }
        int[] res = new int[k];
        for (int i = 0; i < k; i++) res[i] = heap.poll();
        return res;
    }

    // ---- Find Median from Data Stream (two heaps) ----
    static class MedianFinder {
        private final PriorityQueue<Integer> lo = new PriorityQueue<>(Collections.reverseOrder()); // max-heap: smaller half
        private final PriorityQueue<Integer> hi = new PriorityQueue<>();                            // min-heap: larger half

        public void addNum(int v) {
            lo.offer(v);
            hi.offer(lo.poll());                    // rebalance largest-of-lo → hi
            if (lo.size() < hi.size()) lo.offer(hi.poll());   // sizes differ by ≤1
        }

        public double findMedian() {
            return lo.size() > hi.size() ? lo.peek() : (lo.peek() + hi.peek()) / 2.0;
        }
    }

    public static void main(String[] args) {
        int[] tk = topKFrequent(new int[]{1,1,1,2,2,3}, 2);
        Arrays.sort(tk);
        assert tk.length == 2 && tk[0] == 1 && tk[1] == 2;
        int[] tk2 = topKFrequent(new int[]{1}, 1);
        assert tk2[0] == 1;

        MedianFinder mf = new MedianFinder();
        mf.addNum(5);  assert mf.findMedian() == 5.0;
        mf.addNum(15); assert mf.findMedian() == 10.0;
        mf.addNum(1);  assert mf.findMedian() == 5.0;
        mf.addNum(3);  assert mf.findMedian() == 4.0;
        mf.addNum(10); assert mf.findMedian() == 5.0;

        System.out.println("topKFrequent([1,1,1,2,2,3], 2) = [1, 2]");
        System.out.println("Median(data 5,15,1,3,10) = 5.0 (streaming two-heap)");
        System.out.println("D21 PASS");
    }
}
```

### `D22StringPatterns.java`

```java
/*
 * 22 · STRING WINDOW & PALINDROME CLASSICS  —  min window, longest palindrome
 *
 * Minimum Window Substring (the hardest sliding window): expand right until all
 * required chars present, then shrink left while validity holds, tracking the
 * best window. "required" is a count-map; a single 'have' counter (distinct
 * chars satisfied) avoids an O(26) check per step.
 *
 * Longest Palindromic Substring: EXPAND AROUND CENTER — each index (and each
 * gap between indices) is a potential center; grow outward while mirrored
 * chars match. O(n²) time, O(1) space, often beats the DP table in interviews.
 *
 * Group Anagrams: canonical key = sorted letters; group by key. O(K · L log L).
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Min window — how does 'have/matched' stay correct without rescans?"
 *      → need[c] counts how many MORE of c the window must add. When need[c]
 *        hits 0 that char is satisfied → matched++. Shrinking the left only
 *        breaks a char (matched--) if its need was 0 (exactly satisfied).
 *        The invariant survives because counts are adjusted incrementally.
 *   Q: "Longest palindrome — why two centers per index?"  → a palindrome of
 *        even length has NO middle character: its center is the GAP between
 *        two chars. Odd palindromes center on a char. Check both.
 *   Q: "Fixed-size chars — why arrays over HashMap?"  → ASCII needs int[128],
 *        O(1) hot-path, no boxing. Only switch to maps for Unicode/arbitrary
 *        keys.
 */
import java.util.*;

public class D22StringPatterns {

    // ---- Minimum Window Substring: smallest window of s containing all of t ----
    public static String minWindow(String s, String t) {
        int[] need = new int[128];
        for (char c : t.toCharArray()) need[c]++;
        int have = 0;
        for (int f : need) if (f > 0) have++;          // distinct chars required
        int matched = 0, l = 0, bestL = 0, bestLen = Integer.MAX_VALUE;

        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r);
            need[c]--;                                  // consumed one requirement
            if (need[c] == 0) matched++;                // window NOW satisfies this char
            while (matched == have) {                   // everything present → shrink
                if (r - l + 1 < bestLen) { bestLen = r - l + 1; bestL = l; }
                char cl = s.charAt(l);
                if (need[cl] == 0) matched--;           // was exactly satisfied → broken
                need[cl]++;
                l++;
            }
        }
        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestL, bestL + bestLen);
    }

    // ---- Longest Palindromic Substring (expand around center) ----
    public static String longestPalindrome(String s) {
        int best = 0, at = 0, n = s.length();
        for (int c = 0; c < n; c++) {
            for (int odd : new int[]{1, 0}) {            // odd: center=c; even: gap c|c+1
                int l = c, r = c + odd;
                while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) { l--; r++; }
                int len = r - l - 1;
                if (len > best) { best = len; at = l + 1; }
            }
        }
        return s.substring(at, at + best);
    }

    // ---- Group Anagrams ----
    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> g = new HashMap<>();
        for (String s : strs) {
            char[] cs = s.toCharArray(); Arrays.sort(cs);
            g.computeIfAbsent(new String(cs), k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(g.values());
    }

    public static void main(String[] args) {
        assert minWindow("ADOBECODEBANC", "ABC").equals("BANC");
        assert minWindow("a", "a").equals("a");
        assert minWindow("a", "aa").equals("");
        assert minWindow("aa", "aa").equals("aa");
        assert minWindow("a", "b").equals("");
        assert minWindow("bba", "ab").equals("ba");

        assert longestPalindrome("babad").equals("bab") || longestPalindrome("babad").equals("aba");
        assert longestPalindrome("cbbd").equals("bb");
        assert longestPalindrome("a").equals("a");
        assert longestPalindrome("ab").equals("a") || longestPalindrome("ab").equals("b");

        List<List<String>> ga = groupAnagrams(new String[]{"eat","tea","tan","ate","nat","bat"});
        assert ga.size() == 3
            && ga.stream().anyMatch(x -> x.contains("eat") && x.contains("tea") && x.contains("ate"))
            && ga.stream().anyMatch(x -> x.contains("tan") && x.contains("nat"))
            && ga.stream().anyMatch(x -> x.get(0).equals("bat"));

        System.out.println("minWindow(\"ADOBECODEBANC\",\"ABC\") = \"BANC\"");
        System.out.println("longestPalindrome(\"babad\") = \"bab\"/\"aba\", groupAnagrams → 3 groups");
        System.out.println("D22 PASS");
    }
}
```

### `D23WordBreak.java`

```java
/*
 * 23 · WORD BREAK  —  DP with a trie for "can the string be segmented?"
 *
 * s can be segmented into dictionary words iff some prefix is a word AND the
 * suffix is segmentable. State: dp[i] = segmentable(s[:i]) (prefix of length i).
 * Recurrence: dp[i] = OR over word w in dict of (s endsWith w at i and dp[i-len]).
 *
 * Two implementations interviewers accept:
 *   (1) DP + HashSet of words: dp[i] = any(j<i && dp[j] && s[j:i] in set).
 *   (2) DP + TRIE: walk the trie from each dp[j]==true start, mark dp[k]=true
 *       for every word-end reached — prunes when a prefix isn't in the dict.
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Why can't greedy (take the first matching word) work?"  → word choice
 *      interacts across the string ('catsanddog' → 'cats','and','dog', but
 *      'catsan'... ) — your FIRST pick can block a later split. That 'choice
 *      interacts with future state' signature means DP.
 *   Q: "What if dictionary is huge (100k words)?"  → trie search is O(len of
 *      longest prefix match), not O(len(dict)); per-char branching only.
 */
import java.util.*;

public class D23WordBreak {

    // ---- Trie ----
    static class Trie {
        static class Node { Node[] next = new Node[26]; boolean isWord; }
        final Node root = new Node();

        void insert(String w) {
            Node n = root;
            for (char c : w.toCharArray()) {
                if (n.next[c - 'a'] == null) n.next[c - 'a'] = new Node();
                n = n.next[c - 'a'];
            }
            n.isWord = true;
        }
    }

    // DP over a hash set (simple, O(n²·L) worst with Set.contains(O(L)))
    public static boolean wordBreakSet(String s, List<String> dict) {
        Set<String> set = new HashSet<>(dict);
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;
        for (int i = 1; i <= s.length(); i++)
            for (int j = 0; j < i; j++) {
                if (dp[j] && set.contains(s.substring(j, i))) { dp[i] = true; break; }
            }
        return dp[s.length()];
    }

    // DP + trie (fast on huge dictionaries): from every dp[j]==true index,
    // walk the trie marking every reachable word-end as dp=true.
    public static boolean wordBreakTrie(String s, List<String> dict) {
        Trie t = new Trie();
        for (String w : dict) t.insert(w);

        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;
        for (int j = 0; j < s.length(); j++) {
            if (!dp[j]) continue;
            Trie.Node n = t.root;
            for (int i = j; i < s.length(); i++) {
                n = n.next[s.charAt(i) - 'a'];
                if (n == null) break;                  // no prefix — prune
                if (n.isWord) dp[i + 1] = true;
            }
        }
        return dp[s.length()];
    }

    // follow-up: return ONE valid segmentation ("cats and dog")
    public static List<String> wordBreakPath(String s, List<String> dict) {
        Set<String> set = new HashSet<>(dict);
        return path(s, 0, set, new HashMap<>());
    }

    private static List<String> path(String s, int j, Set<String> set, Map<Integer, List<String>> memo) {
        if (memo.containsKey(j)) return memo.get(j);
        if (j == s.length()) return List.of("");
        for (int i = j + 1; i <= s.length(); i++) {
            String w = s.substring(j, i);
            if (set.contains(w)) {
                for (String rest : path(s, i, set, memo)) {
                    List<String> res = new ArrayList<>();
                    res.add(w + (rest.isEmpty() ? "" : " " + rest));
                    return memo.merge(j, res, (a, b) -> a);   // first found path
                }
            }
        }
        return memo.computeIfAbsent(j, k -> List.of());
    }

    public static void main(String[] args) {
        List<String> dict = List.of("leet", "code");
        assert wordBreakSet("leetcode", dict);
        assert !wordBreakSet("leete", dict);
        assert wordBreakTrie("leetcode", dict);
        assert !wordBreakTrie("catsandog", List.of("cats","dog","sand","and","cat"));
        assert wordBreakTrie("catsanddog", List.of("cats","dog","sand","and","cat"));

        List<String> p = wordBreakPath("catsanddog", List.of("cats","dog","sand","and","cat"));
        assert p.contains("cats and dog") || p.contains("cat sand dog");

        System.out.println("wordBreak(\"leetcode\", [leet,code]) = true");
        System.out.println("wordBreak(\"catsanddog\") trie = true; path = \"cats and dog\"");
        System.out.println("D23 PASS");
    }
}
```

### `D24DesignProblems.java`

```java
/*
 * 24 · DESIGN PROBLEMS — MinStack O(1), two-heap median, prefix trie search
 *
 * "Design questions" are DSA in disguise: each one is a real data structure you
 * must build with stated complexities. MinStack: keep a parallel stack of
 * running minimums so getMin() is peek — O(1), O(n) space. Add & Search Words:
 * a Trie where '.' is a WILDCARD — the search becomes a backtracking walk of
 * the trie instead of a linear scan. Two-heap median is in D21; here we extend
 * the same muscle to a streaming Top-K counter.
 *
 * INTERVIEWER WILL ASK:
 *   Q: "MinStack — why a second stack and not just store min in each node?"
 *      → both are valid; a parallel stack is the cleaner vocabulary. The real
 *        trick: push min(v, currentMin) so every pop() restores the previous
 *        min without rescanning.
 *   Q: "Wildcard '.' in a trie search — why backtracking?"  → '.' can match ANY
 *        child; you must try ALL children and OR the results — an exponential
 *        worst case, tamed by the trie's pruning (failed subtrees are skipped).
 *   Q: "Why a trie over a HashSet for word search with wildcards?"  → a set can
 *        only answer exact lookups; matching "a.c" needs pattern traversal,
 *        which a trie supports node-by-node. That's the whole 'add & search'
 *        problem.
 */
import java.util.*;

public class D24DesignProblems {

    // ---- MinStack: push/pop/top/getMin all O(1) ----
    static class MinStack {
        private final Deque<Integer> st = new ArrayDeque<>();
        private final Deque<Integer> min = new ArrayDeque<>();

        public void push(int v) {
            st.push(v);
            min.push(min.isEmpty() ? v : Math.min(v, min.peek()));
        }
        public void pop() { st.pop(); min.pop(); }
        public int top() { return st.peek(); }
        public int getMin() { return min.peek(); }
    }

    // ---- Add & Search with wildcard: trie where '.' matches any char ----
    static class WordDictionary {
        static class Node { Node[] next = new Node[26]; boolean isWord; }
        private final Node root = new Node();

        public void addWord(String w) {
            Node n = root;
            for (char c : w.toCharArray()) {
                if (n.next[c - 'a'] == null) n.next[c - 'a'] = new Node();
                n = n.next[c - 'a'];
            }
            n.isWord = true;
        }

        public boolean search(String w) {
            return match(root, w, 0);
        }

        private boolean match(Node n, String w, int i) {
            if (i == w.length()) return n.isWord;
            char c = w.charAt(i);
            if (c == '.') {
                for (Node ch : n.next)
                    if (ch != null && match(ch, w, i + 1)) return true;
                return false;
            }
            Node ch = n.next[c - 'a'];
            return ch != null && match(ch, w, i + 1);
        }
    }

    // ---- Streaming top-k counter (min-heap of size k, seen-count driven) ----
    static class TopKCounter {
        private final int k;
        private final Map<String, Integer> cnt = new HashMap<>();
        private final PriorityQueue<String> heap;

        TopKCounter(int k) {
            this.k = k;
            heap = new PriorityQueue<>((a, b) -> Integer.compare(cnt.get(a), cnt.get(b)));
        }

        public void add(String item) {
            cnt.merge(item, 1, Integer::sum);
            if (!heap.contains(item)) heap.offer(item);
            // re-build is O(n) — fine for a demo; a real impl uses lazy deletion
            PriorityQueue<String> tmp = new PriorityQueue<>((a, b) -> Integer.compare(cnt.get(a), cnt.get(b)));
            tmp.addAll(heap);
            while (tmp.size() > k) tmp.poll();
            heap.clear(); heap.addAll(tmp);
        }

        public List<String> topK() {
            List<String> out = new ArrayList<>(heap);
            out.sort((a, b) -> Integer.compare(cnt.get(b), cnt.get(a)));
            return out;
        }
    }

    public static void main(String[] args) {
        MinStack ms = new MinStack();
        ms.push(-2); ms.push(0); ms.push(-3);
        assert ms.getMin() == -3;
        ms.pop();                      // -3 out
        assert ms.top() == 0;
        assert ms.getMin() == -2;

        WordDictionary wd = new WordDictionary();
        wd.addWord("bad"); wd.addWord("dad"); wd.addWord("mad");
        assert !wd.search("pad");
        assert wd.search("bad");
        assert wd.search(".ad");       // '.' wildcard match
        assert wd.search("b..");
        assert !wd.search("b.da");

        TopKCounter tkc = new TopKCounter(2);
        tkc.add("a"); tkc.add("b"); tkc.add("a"); tkc.add("c");
        List<String> top = tkc.topK();
        assert top.size() == 2 && top.get(0).equals("a");   // a(2), then b/c(1)

        System.out.println("MinStack: getMin after push(-2,0,-3) = -3; after pop = -2");
        System.out.println("WordDictionary: \"b..\" matches \"bad\"; \".ad\" true; \"pad\" false");
        System.out.println("TopKCounter(2): [a, b| c]");
        System.out.println("D24 PASS");
    }
}
```
