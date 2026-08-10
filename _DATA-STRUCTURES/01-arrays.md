# 01 · Arrays — the canvas for ~60% of problems

> Arrays are the #1 data structure in interviews. Two reasons: nearly every problem is given as an array, and arrays teach the *manipulation instincts* (in-place, prefix sums, two pointers, sorting-based) that power everything else.

---

## 1. INTUITION — why are arrays everywhere?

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

## 2. DEFINITION — the mental model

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

## 3. TIME COMPLEXITY DERIVATIONS (the ones they actually ask)

### 3.1 "Trapping / max water / sliding" patterns
Scan left-to-right with an accumulating variable — **single pass → O(n)**, O(1) space if in-place.

### 3.2 Sort-then-scan
```java
Arrays.sort(arr);            // O(n log n)
for (int i...) { ... }       // O(n)
// total = max(O(n log n), O(n)) = O(n log n)
```
Justification talk: *"sorting dominates; the linear scan after is cheaper, so n log n."*

### 3.3 Brute-force all pairs
```java
for (i) for (j=i+1)  →  n(n-1)/2 pairs  →  O(n²)   (arithmetic series)
```

### 3.4 Every subarray
```java
for (i) for (j=i;i..n)  →  n(n+1)/2  →  O(n²)
```
Then "reduce to O(n)" is *the* interview moment — via sliding window, prefix sums, or two pointers.

**Why "O(n)" is nearly always achievable with a hint:** because each element gets *touched twice at most* in the optimal patterns (window add/remove, left/right pointers). Quantify it in interviews: *"right touches each element once; left also touches each at most once → 2n → O(n)."* That's the amortized argument from the complexity-mastery module.

---

## 4. WHEN to use what (decision table for array problems)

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

## 5. 0 → OPTIMAL: show the evolution for "Maximum Subarray (Kadane)"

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

## 6. Classic array problems with "aha" (from the bank)

1. **Two Sum** — hash map to remember seen. (Brute O(n²) → hash O(n))
2. **Best Time to Buy & Sell Stock** — track min-so-far; max profit as you iterate.
3. **Product of Array Except Self** — two passes: running prefix product then suffix. O(n) time, O(1) *extra* space (reuse answer array).
4. **Contains Duplicate** — set/sort.
5. **Move Zeroes** — two-pointer overwrite, keep order.
6. **Merge Intervals** — sort then merge adjacency.
7. **Rotate Array** — reverse whole, reverse parts (O(n), O(1)).

---

## 7. Interview talk-track (general array problem)

> "Naively I'd look at every subarray — there are n(n+1)/2 of them, so O(n²). But because we only care about a *running* property, I can keep a window/prefix and move in one pass. Each element is touched at most twice, so O(n) time, O(1) space. Let me dry-run: start cur=0, at index 2 ..."

---

**Practice:** [`_INTERVIEW/06-company-question-bank.md#arrays`](../_INTERVIEW/06-company-question-bank.md) · **Next:** [`02-strings.md`](02-strings.md)