# 06 · Heaps & Priority Queues — Top-K, median, scheduling

> Heap questions are about two things: **"what's the k-th smallest/largest"** and **"continually pick the best item"**. Once you see those signals you should reach for a heap — and you must be able to say *why* its ops are O(log n).

---

## 1. INTUITION — what does a heap buy you?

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

## 2. Complexity table (with derivations)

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

## 3. WHEN to use a heap — the signal table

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

## 4. 0 → OPTIMAL: "Kth Largest Element in an Array"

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

## 5. The two-heap "Find Median" pattern (classic FAANG)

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

## 6. Common heap pitfalls

| Pitfall | Reality |
|---------|---------|
| Python `heapq` is **min-heap only** | negate values for a max-heap |
| Heap of tuples compares first element | use `(key, item)` or custom comparator |
| Forgetting to `pop` when over k | heap grows unbounded → must pop each insert |
| Saying "build is O(n log n)" | `heapify` is O(n); building by n inserts is O(n log n) |
| Object keys need comparator in some languages | pass key= or comparator, know it for Java `PriorityQueue` |

---

## 7. Heap problem ladder (question bank)

1. Kth Largest / Smallest Element
2. Top K Frequent Elements (count dict + heap)
3. K Closest Points to Origin (max-heap size k)
4. Kth Largest in a Stream (min-heap size k)
5. Find Median from Data Stream (two heaps)
6. Merge K Sorted Lists (heap of heads)
7. Task Scheduler / Meeting Rooms II (greedy + heap)
8. Reorganize String (heap by frequency)

---

## 8. Interview talk-track

> "I need the k largest, updated incrementally, so I'll keep a min-heap capped at size k. Every insert costs O(log k), evicting the smallest keeps only candidates that matter, and the root is my answer: O(n log k) time, O(k) space. If memory is the concern I can say quickselect gives O(n) average with O(1) extra space; the heap is simpler to reason about, though."

---

**Practice:** question-bank heaps section · **Next:** [`07-trees.md`](07-trees.md)