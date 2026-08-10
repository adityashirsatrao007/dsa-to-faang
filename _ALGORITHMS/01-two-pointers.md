# 01 · Two Pointers — pairing, searching, and in-place in sorted space

> Two pointers is the **most frequently used linear-time trick in interviews**. It converts many O(n²) pair-searches into O(n). If a problem mentions a **sorted array**, pairs/triplets, or in-place operations — reach for two pointers first.

---

## 1. INTUITION — the power of exploiting order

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

## 2. WHY it's O(n) — the correctness/derivation story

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

## 3. THE BIG THREE two-pointer problems

### 3.1 Two Sum (sorted) → above. O(n), O(1).
### 3.2 Container With Most Water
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

### 3.3 Three Sum (find all triplets = 0)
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

## 4. When sorted-ness is NOT given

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

## 5. The "same-direction pointers" variant (in-place / subarray)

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

## 6. Signal table — when to say "two pointers"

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

## 7. Interview talk-track (full)

> "Sorted array + two-sum → I'll run two pointers from both ends. At each step the sum tells me whether the left is too small or the right is too big, so I can safely discard one. That eliminates one element per iteration, making it O(n) with O(1) space. Let me trace `[-4,-1,0,2,3,9]`: -4+9=5, too big, move right..."

---

**Excalidraw:** [`../_DIAGRAMS/sliding-window.excalidraw`](../_DIAGRAMS/sliding-window.excalidraw) · **Next:** [`02-sliding-window.md`](02-sliding-window.md)