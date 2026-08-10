# 02 · Sliding Window — contiguous subarray/substring solved in O(n)

> If you see **"contiguous subarray"** or **"longest substring"** with some property, sliding window is almost always the answer. After hash maps, it is the single most tested pattern — Meta, Google, and Amazon all lean on it.

---

## 1. INTUITION — why the window is so powerful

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

## 2. THE ANATOMY (the template to know cold)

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

## 3. WHY variable-window is O(n) — the amortized argument (memorize this phrase)

> *"The right pointer advances n times. The left pointer only ever moves right, and at most n total — every element enters once and leaves once. So even though there's a `while` inside, total work is O(n), not O(n^2)."*

That's the exact reasoning that converts an "O(n^2)-looking" solution into the O(n) answer interviewers reward.

---

## 4. 0 -> OPTIMAL with dry run: "Longest Substring Without Repeating Characters"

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

## 5. THE FAMILY — signals and variants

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

## 6. Common mistakes (interview-real)

| Mistake | Fix |
|---------|-----|
| Resetting window from scratch each time | that's O(n^2) again — you lose the point |
| Shrinking more than needed (breaking the counter) | shrink with a `while` until valid again |
| Using `for` while not knowing left can move back | left never moves back — an invariant to state |
| Array vs map for char counts | use array[26] when char alphabet known |
| Forgetting amortized justification | say "left moves n times total" |
| Recomputing window sum | keep running `state`; update O(1) per step |

---

## 7. Interview talk-track

> "This is a variable sliding window over contiguous substrings. Naively all substrings is O(n^2). Instead I extend right, and if the window becomes invalid I shrink left until valid, which is safe because the left pointer never goes backward — amortized O(n). I keep a running count and a last-seen map. Dry run: ..."

---

**Excalidraw:** [`../_DIAGRAMS/sliding-window.excalidraw`](../_DIAGRAMS/sliding-window.excalidraw) · **Next:** [`03-binary-search.md`](03-binary-search.md)