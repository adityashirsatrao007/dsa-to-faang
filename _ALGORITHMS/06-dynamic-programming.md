# 06 · Dynamic Programming — the hard one, made mechanical

> DP is the #1 fear, the #1 Microsoft/Google differentiator, and the #1 topic where candidates "freeze." This module gives you a **fixed 4-step machine** that turns any DP problem into filling a table. Once you can do brute-force recursion, DP is just *"stop recomputing."*

---

## 1. INTUITION — DP is recursion minus the waste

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

## 2. THE 4-STEP DP MACHINE (works on ~every problem)

```
Step 1  DEFINE:  what does dp[i] (or dp[i][j]) MEAN?  (the state)
Step 2  RECURSE: the transition — dp[i] = f(dp[smaller])
Step 3  BASE:    the smallest states' values
Step 4  ORDER:   how to fill (top-down memo OR bottom-up loop) + answer location
```

**Everything else is decoration.** State on the board exactly these four sentences before coding — interviewers *love* this.

---

## 3. WORKED EXAMPLE 1 — Climbing Stairs (1D)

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

## 4. WORKED EXAMPLE 2 — House Robber (decision DP)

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

## 5. THE BIG THREE FAMILIES (know the recurrence by heart — not the code)

### 5.1 Knapsack (0/1)
- State: `dp[i][w]` = max value using first i items and capacity w.
- Recurse: `dp[i][w] = max(dp[i-1][w], dp[i-1][w - weight[i]] + value[i])` (skip or take).
- Answer: `dp[n][W]`. Time O(nW).
- **Subset Sum** is the same with values = weights and target value → boolean table.

### 5.2 Longest Common Subsequence
- State: `dp[i][j]` = LCS length of `s[:i], t[:j]`.
- Recurse: if `s[i-1]==t[j-1]`: `1 + dp[i-1][j-1]`; else `max(dp[i-1][j], dp[i][j-1])`.
- Answer `dp[m][n]`. Time O(mn).

### 5.3 Edit Distance
- State: `dp[i][j]` = min edits to convert `word1[:i]` to `word2[:j]`.
- Recurse: if equal chars → `dp[i-1][j-1]`; else `1 + min(insert(dp[i][j-1]), delete(dp[i-1][j]), replace(dp[i-1][j-1]))`.
- Answer `dp[m][n]`. Time O(mn).

### 5.4 Longest Increasing Subsequence (two flavors)
- O(n²) DP: `dp[i] = 1 + max(dp[j]) for j<i with nums[j]<nums[i]`.
- O(n log n) greedy + binary search: patience sorting — keep `tails` array; binary search for insertion point. **(The upgrade they ask for.)**

---

## 6. MEMOIZATION vs TABULATION — when to use which

| | Memoization (top-down) | Tabulation (bottom-up) |
|--|------------------------|------------------------|
| Code style | recursive + dict cache | loop + table/array |
| Reads like | the recurrence (natural) | may skip unreachable states |
| Space | call stack + cache | table (sometimes no stack) |
| Better when | unclear order, sparse states, complex recurrence | guaranteed full table, want O(1)-ish space |

**The 3-pass drill the recruiter loves to hear:**
> *"I'll go brute-force recursion → memoized (top-down) → tabulated (bottom-up, space-optimized). The memo version is O(n) after the exponential; the tabulated version avoids the call stack, and I can often drop the table to two rows or two variables."*

---

## 7. 0 → OPTIMAL: Coin Change (complete proof ladder)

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

## 8. DP problem recognition cheat-sheet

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

## 9. Interview talk-track (DP full)

> "I'll use DP. First define state: dp[i] is the minimum coins for amount i. Transition: to make amount i, pick a last coin c, so dp[i] = min over c of (dp[i-c]+1). Base: dp[0]=0. Order: ascending amount, because dp[i-c] references smaller amounts. That's O(amount·coins) time and O(amount) space. I could also memoize top-down — same complexity. Let me dry-run 9 with coins [2,5]: dp[9]=dp[7]+1=... 9=5+2+2 → 3."

---

**Excalidraw:** [`../_DIAGRAMS/dp-grid.excalidraw`](../_DIAGRAMS/dp-grid.excalidraw) · **Next:** [`07-graph-algorithms.md`](07-graph-algorithms.md)