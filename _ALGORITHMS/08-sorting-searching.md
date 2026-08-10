# 08 · Sorting & Searching — know the big six, and their derivations

> Sorting is the free power-up: *"sort first, then scan."* You must know Merge Sort and Quick Sort *by hand* (interviewers ask for both, recursively and iteratively), plus when counting sort applies. Searching = binary search (already covered) + hashing (covered).

---

## 1. The sorting family — complexity and when each wins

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

## 2. Merge Sort — full dry run + complexity proof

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

## 3. Quick Sort — pivot, partition, and the worst case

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

## 4. Count sort — the O(n+k) that surprises everyone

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

## 5. Searching quick recap (link in)

| Search | Data | Complexity |
|--------|------|-----------|
| Linear | unsorted array | O(n) |
| Binary | sorted array | O(log n) |
| Hash lookup | hash map | O(1) avg |
| BST search | balanced tree | O(log n) |
| Interpolation | uniformly-distributed sorted | avg O(log log n) (rare) |

**The two-line principle:** *unsorted → hash or sort-then-scan; sorted → binary search; small domain → counting.*

---

## 6. Interview talk-track (sorting question)

> *"Let me sort first: merge sort gives guaranteed O(n log n) with O(n) space; quick sort is average O(n log n), in-place, but worst-case O(n²) so I'd randomize the pivot. After sorting, the scan is linear — total O(n log n). If values fit a small range I can beat than with counting sort at O(n+k)."*

---

**Next:** [`09-bit-manipulation.md`](09-bit-manipulation.md)