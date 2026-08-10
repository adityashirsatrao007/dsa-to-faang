# 02 · Complexity Mastery — proofs, amortized analysis, tighter bounds

> Level 2 of complexity. This is what separates "runs fast" from "can *prove* it's fast." FAANG loops love one question: *"But why is it O(n) if there's a loop inside a loop?"* Here's the math to answer it with confidence.

---

## 1. Amortized Analysis — "the inner loop is bounded, trust me"

Several classic O(n)-looking problems have an inner `while` that still total O(n):

### Array list append (dynamic array)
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

### The classic "two pointers, inner while" pattern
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

## 2. Tighter bounds: Ω, Θ, and "average vs worst"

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

## 3. Complexity of the standard library (know these cold)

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

## 4. Space-time trade-offs (a top-scoring conversational topic)

The classic interview follow-up: *"Can you trade space for speed?"* Practice these:

| Problem | Time | Space | The trade |
|---------|------|-------|-----------|
| Subarray sum = k | O(n) time, O(1) space brute O(n²) | hash map O(n) | Store prefix sums in a map → O(n) time at O(n) cost |
| Two Sum | brute O(n²) | map O(n) | store seen values |
| Find duplicates | HashSet O(n) | O(n) | vs sort O(n log n) O(1) |
| Longest substring w/o repeats | sliding window O(n) | char array O(26/128) | O(1) bounded |

> Talk-track: *"If we add a hash set we use O(n) extra memory, but that lets us drop from O(n²) to O(n) time. That's the standard space–time trade. I'll take the hash set unless you'd prefer in-place."*

---

## 5. Recursion stack depth — the hidden space cost

Any recursion uses the call stack. Depth of recursion = space.

- `factorial(n)` recursive: depth n → **O(n)** space (plus the frame each). Iterative: O(1).
- Balanced BST operations: depth log n → O(log n) space.
- **Choosing iterative vs recursive can be *the* deciding follow-up.** If they ask "can you do it iteratively?", the hidden question is often "do you know the recursion costs O(h) stack?".

---

## 6. How to make complexity discussions sound senior

1. **Always separate "time" and "extra space"** in your answer. *"Time O(n log n). Extra space O(n) for the merge buffers."*
2. **Name worst vs average** when they differ. *"Worst-case O(n²) if pivot is sorted input; average O(n log n)."*
3. **Re-derive the multiplier** — don't just state it. *"Sorting first costs n log n, then the two-pointer scan is n, so total n log n."*
4. **Offer the trade-off forward**: *"If memory is a concern I can sort in place with O(1) space, but that makes it O(n log n) instead of O(n)."*

---

## 7. Self-test (rank these)

1. Sum of `1 + 2 + ... + n` → **Θ(n)** (n(n+1)/2 has n² term? NO — it's n(n+1)/2 ≈ n²/2 → Θ(n²)! Careful: the *loop* is O(n); the *sum of that series* is O(n²). Classic trap.)
2. `for(i=0;i<n;i+=5)`  → **O(n)** (5 is constant)
3. `while(x>0){x/=2}` → **O(log n)**
4. Binary value raised to a power with fast exponentiation → **O(log n)**
5. Two-pass over array of size n → **O(n)**
6. `for i in n: for j in n: if cond: break` → still **O(n²)** worst

---

**Next:** [`03-recursion.md`](03-recursion.md) · **Back to:** [README](../README.md)