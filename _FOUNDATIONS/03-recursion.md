# 03 · Recursion — the gateway to trees, backtracking, and DP

> Almost every "hard" FAANG problem is recursion wearing a disguise. If you can draw a recursion tree and trust the stack, trees/backtracking/DP become *mechanical*.

---

## 1. INTUITION — what is recursion really?

Recursion = **a function that calls itself** to solve a *smaller version of the same problem*. The key mental shift:

> You **don't** think about *how* the smaller call is computed. You **assume** it returns the correct answer, then define the current step in terms of it. That leap of trust is the whole trick.

Two mandatory parts:
1. **Base case** — the smallest input where you return directly (no recursion). *Without it: infinite loop / stack overflow.*
2. **Recursive case** — make the problem smaller + trust the answer.

---

## 2. THE THREE-STEP RECURSION TEMPLATE (usable on everything)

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

## 3. HOW to draw the recursion tree (the interview superpower)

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

## 4. The call-stack dry run (this is what "trust the stack" means)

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

## 5. Recursion patterns you'll meet constantly

| Pattern | Shape | Example |
|---------|-------|---------|
| **Linear (1 branch)** | depth n, O(n) calls | factorial, string reversal, `pow` |
| **Divide & conquer (2 branches, halves input)** | depth log n, n·log n total | merge sort, binary search tree ops |
| **Exponential (2 branches, decrement input)** | 2ⁿ nodes | naive fibonacci |
| **Backtracking (tree with undo)** | choices per node | permutations, subsets, N-Queens |
| **Tree/graph recursion** | one call per node | max depth, DFS, pre/in/post |

---

## 6. WHEN to reach for recursion (decision signals)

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

## 7. The BIG mistakes (rot here)

| Mistake | Fix |
|---------|-----|
| Missing/weak base case | Always write `if (small justification) return X` first |
| Infinite recursion | Every recursive call must *strictly reduce* input size (stride toward base) |
| Not using the returned value | `fact(n): fact(n-1)` without the `* n` throws away the answer |
| Assuming fibonacci is O(n) without memo | Recursion tree shows 2ⁿ — that's the motivation for DP (Week 9) |
| Forgetting stack space | State "plus O(h) call stack" whenever working a tree |

---

## 8. Interview talk-track (recursion questions)

> *"This is naturally recursive because a tree is `[root + left-subtree + right-subtree]` — each subtree is the same problem, just smaller. My base case is a null node returning 0. For the general case I trust `maxDepth(left)` and `maxDepth(right)`, and the answer is 1 + the max of the two. For complexity: each node is visited once, so O(n) time and O(h) call-stack space, where h is the tree height."*

---

## 9. Practice ladder (all from the question bank)

1. `factorial`, `pow(a,b)` (both approaches), `sum of array`
2. Reverse a string / linked list, recursively
3. Tree: `maxDepth`, `invertTree`
4. Divide-conquer: `merge sort`, `quick sort`
5. `Generate Parentheses` (recursion + pruning)
6. Fibonacci with memo → DP preview

---

**Next:** [`../_DATA-STRUCTURES/01-arrays.md`](../_DATA-STRUCTURES/01-arrays.md) · **Back to:** [README](../README.md)