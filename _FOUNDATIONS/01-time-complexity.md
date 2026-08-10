# 01 · Time & Space Complexity — from scratch, with derivations

> The single most important page in this repo. Every FAANG loop asks some version of: **"What's the time complexity of your solution? Why?"** If you can derive it, you never memorize it.

---

## 1. INTUITION — what are we doing?

Complexity answers one question: **how does my runtime grow when the input grows?** We don't want an exact second-count (depends on machine). We want a *growth rate*.

- Input size `n = 1,000` → maybe 0.001s.
- `n = 10,000,000` → is it 0.01s (good) or 10,000s hours (bad)?
- Complexity predicts the *second* number from the *first*, independent of hardware.

**Why interviewers obsess over it:** a candidate who says "it's O(n²) because each of the two loops runs n times" proves they understand *where the work comes from*. A candidate who can't explain it can't optimize, and can't reason about production load.

---

## 2. DEFINITION — what is Big-O, exactly?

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

## 3. DERIVATION — the 6 ways complexity is born (this is the gold)

You can derive almost every algorithm's complexity from these six generators:

### 3.1 Consecutive blocks → add
```java
for(...) {...}        // O(n)
for(...) {...}        // O(n)
// Total: O(n) + O(n) = O(2n) = O(n)
```

### 3.2 Nested loops (independent) → multiply
```java
for (i = 0; i < n; i++)          // n iterations
  for (j = 0; j < n; j++)        // n iterations each
    work;                        // n*n = n²
// O(n²)
```

### 3.3 Nested loops (dependent ranges) → sum, not product
```java
for (i = 0; i < n; i++)
  for (j = i; j < n; j++)    // j runs n-i times
    work;
// Total iterations = n + (n-1) + ... + 1 = n(n+1)/2 = O(n²)
```
> Derived by **arithmetic series**: `Σ_{i=1..n} i = n(n+1)/2` ≈ `n²/2` → `O(n²)`.

### 3.4 Halving → logarithm
```java
while (n > 1) { n = n / 2; }
// each step halves n; steps = log₂(n) → O(log n)
```
Binary search, popping from heaps, balanced-tree height. **Whenever the search space divides in half each step, it's `log`.**

### 3.5 Doubling loop counter → logarithm
```java
for (i = 1; i < n; i *= 2) work;   // 1, 2, 4, 8, ... → O(log n)
```

### 3.6 Recursion → count nodes in the **recursion tree**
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

## 4. The Growth Chart (memorize this shape)

```
# ops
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

## 5. SPACE COMPLEXITY — same rules, for memory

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

## 6. Common pitfalls (what interviewers catch)

| Mistake | Correct |
|---------|---------|
| "Two nested loops = **always** O(n²)" | Only if both ranges scale with n. Inner `while(j<n && cond) j++` amortizes to O(n) total. |
| "`s.substring(a,b)` is O(1)" | It's O(length) — copying. State it. |
| "Sorting is O(n log n)" but using `Arrays.sort()` on objects | TimSort could be O(n) on nearly-sorted; mention average case. |
| Forgetting recursion stack in space | Add "plus O(h) call-stack for recursion". |
| Saying "O(2n)" | Formal: 2n = O(n). Keep it O(n). |
| Confusing big-O (upper bound), big-Ω (lower), big-Θ (tight) | Interviewer usually asks "runtime"; giving Θ where possible is a flex. |

---

## 7. INTERVIEW TALK-TRACK (exact words)

> *"This is a single pass — left advances n times and right advances n times, total 2n operations, so **O(n) time**. We use only two integer pointers, so **O(1) extra space**."*

> *"The merge step is O(n) per level; there are log₂(n) levels because we keep halving the array, so the total is **n·log(n)**. Master theorem with a=2, b=2, d=1 confirms it."*

> *"Naively the recursion tree has 2ⁿ nodes, but with memoization each subproblem is solved once — Fibonacci becomes **O(n)** time and **O(n)** space for the memo array."*

---

**Next:** [`02-complexity-mastery.md`](02-complexity-mastery.md) (proofs, amortized analysis, tighter bounds)
**Back to:** [README](../README.md) · [Roadmap](../_ROADMAP/01-roadmap.md)