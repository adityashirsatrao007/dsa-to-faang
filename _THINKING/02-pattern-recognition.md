# 02 · Pattern Recognition Map — "which tool do I reach for?"

> This is the **decision tree** version of the whole repo. Study both the tree and the signal-word tables. In an interview, you should be able to point at which branch your problem falls under within 30 seconds.

---

## THE MASTER DECISION TREE

```
I read the problem. Ask, in order:

1) Is it about CONTINUOUS CONTIGUOUS range?      -> Sliding window / Prefix sums
   ( "subarray", "substring", "window", "segment", "contiguous", "at most K" )
2) Is it about PAIRS/TRIPLETS SUMMING or ORDER?  -> Hash map or Two pointers
   ( "two sum", "3 sum", "closest", "duplicate", "pair", "sorted" )
3) Is there a "minimum X such that f(X)"?        -> Binary search on answer
   ( "capacity", "days", "speed", "split into", "smallest one with" )
4) Is it "find FIRST/LAST position" on sorted?   -> Binary search (bounds)
5) Is it "generate ALL ..."?                     -> Backtracking
   ( "all subsets", "permutations", "arrangements", "N-Queens", "possible" )
6) Is it a LINKED structure (list, tree, graph)? -> dedicated algorithm
7) Is it "k-th / top-k / smallest-largest"?      -> Heap (or quickselect)
8) Is it "overlapping subproblems + optimize"?   -> DP
   ( "min/max cost/ways", "choose/not choose", "subsequence" )
9) Does it need REFLEX on small count?           -> Bit manipulation / math
```

```mermaid
flowchart TD
    A[Read the problem] --> Q1{Range is CONTIGUOUS?}
    Q1 -- yes --> W[Sliding Window / Prefix Sum]
    Q1 -- no --> Q2{Pair or triplet sums + order?}
    Q2 -- yes --> T[Two Pointers or Hash Map]
    Q2 -- no --> Q3{Minimum X such that f(X)?}
    Q3 -- yes --> B[Binary Search on Answer]
    Q3 -- no --> Q4{Generate ALL possibilities?}
    Q4 -- yes --> BT[Backtracking]
    Q4 -- no --> Q5{Linked structure?}
    Q5 -- yes --> L[LinkedList / Tree / Graph algorithm]
    Q5 -- no --> Q6{Top-K or k-th smallest?}
    Q6 -- yes --> H[Heap]
    Q6 -- no --> Q7{Subproblems overlap + optimize}
    Q7 -- yes --> DP[Dynamic Programming]
    Q7 -- no --> M[Bit tricks / Math / Misc]
```

---

## Signal-word tables (quick-reference)

### Hash map
| You see | Reach for |
|---------|-----------|
| "complement", "seen before", "frequency", "anagram", "duplicate", "distinct", "group by" | dict / set / counter |

### Two pointers
| You see | Reach for |
|---------|-----------|
| "sorted", "pairs", "triplets", "nearest", "container", "in-place", "remove duplicates", "palindrome" | opposite or same-direction pointers |

### Sliding window
| You see | Reach for |
|---------|-----------|
| "subarray", "substring", "contiguous", "window", "longest with at most K", "minimum window", "anagram in string" | fixed or variable window |

### Binary search
| You see | Reach for |
|---------|-----------|
| "sorted", "first/last occurrence", "rotated", "peak", "minimum X so that", "capacity/within days", "k-th" | classic / bounds / answer search |

### Backtracking
| You see | Reach for |
|---------|-----------|
| "generate all", "all combinations/permutations", "board", "N-Queens", "word search", "subsets" | decision-tree recursion + undo |

### DP
| You see | Reach for |
|---------|-----------|
| "min/max cost, ways, profit", "choose/not choose", "subsequence", "knapsack", "grid paths", "longest common" | 4-step DP machine |

### Heap
| You see | Reach for |
|---------|-----------|
| "top K", "k-th largest/smallest", "median of stream", "merge K sorted", "frequent", "closest" | min/max heap of size k |

### Graph
| You see | Reach for |
|---------|-----------|
| "connected", "prerequisites/order", "shortest path", "islands", "reachable", "dependency", "courses", "transformation (word ladder)" | BFS / DFS / topo / Dijkstra / union-find |

---

## The trio of "upgrades" interviews love (memorize each)

1. **O(n²) → O(n):** sliding window or two pointers (the "amortized: each element touched ≤ twice" argument).
2. **O(n) time + O(n) space → O(n) + O(1):** overwrite in place / two vars / pointer juggling.
3. **Exponential → polynomial:** DP via "overlapping subproblems canceled by memoization."

---

## Anti-patterns (when NOT to use the tool)

| Tempting tool | Why it's wrong | Correct tool |
|---------------|----------------|--------------|
| Binary search on random/shuffled | no monotonic property | hash / isO(n) scan |
| Greedy for coin change [1,3,4] | greedy fails (6 → 3+3 beats 4+1+1) | DP |
| Two pointers on unsorted pairs | no direction | hash map |
| Backtracking for "shortest" only | exponential; better BFS/DP | BFS / DP |
| DP when no overlap | plain recursion is enough | — |
| Sorting when indices matter | O(n log n) loses original order | hash map keeps indices |

---

## How to practice the map

1. For each problem in the bank: **read only the first sentence**, bet on the pattern, then verify.
2. Log every bet — after solving, review: did I predict the pattern? If not, what word should have tipped me? Add it to the table.
3. Drill the reverse direction too: *given a pattern name, list its 5 canonical problems* (recall without internet).

---

**Excalidraw:** [`../_DIAGRAMS/pattern-decision.excalidraw`](../_DIAGRAMS/pattern-decision.excalidraw) · **Next:** [`../_INTERVIEW/01-how-to-answer.md`](../_INTERVIEW/01-how-to-answer.md)