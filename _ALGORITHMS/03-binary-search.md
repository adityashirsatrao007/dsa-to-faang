# 03 · Binary Search — the 1-in-1000 classic

> The #1 "trick" algorithm. It appears in pure form ("search in sorted array"), disguised form ("rotated array"), and as *binary search on the answer* ("find the minimum X such that predicate(X) is true"). Master both the mechanics AND the generality.

---

## 1. INTUITION — what makes binary search O(log n)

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

## 2. The canonical implementation (avoid the classic bugs)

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

## 3. The 4 binary-search "shapes" — WHEN each applies

### 3.1 Vanilla: exact target → return index. *(above)*

### 3.2 Lower bound / first true transition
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

### 3.3 Upper bound / last true
Mirror of above: `if pred(mid): lo = mid else: hi = mid-1`; returns `lo`. *(last true)*

### 3.4 Search in rotated sorted array — the famous one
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

## 4. The superpower: binary search on the ANSWER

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

## 5. WHEN binary search is the right tool — signal table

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

## 6. Interview talk-track

> "Sorted array and a target — I use binary search because each comparison halves the candidate range: after k steps the range is n/2^k, so k = log2(n). I'll keep lo/hi pointers and test the middle. To avoid overflow I compute `mid = lo + (hi-lo)//2`. Let me dry-run on ..."

> *(answer-search)*: "The answer is a monotonic cap size, so I binary-search the answer: for a candidate speed I run a single-pass feasibility check. That's O(n) per check times O(log max) candidate guesses."

---

**Excalidraw:** [`../_DIAGRAMS/binary-search.excalidraw`](../_DIAGRAMS/binary-search.excalidraw) · **Next:** [`04-backtracking.md`](04-backtracking.md)