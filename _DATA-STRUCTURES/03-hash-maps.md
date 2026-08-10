# 03 · Hash Maps & Sets — the #1 interview weapon

> If you learn one thing from this repo before everything else: **hash maps are why "O(n log n)" problems become "O(n)"**. Google/Meta/Microsoft all lean on "use a dictionary to avoid re-scanning."

---

## 1. INTUITION — what problem does a hash map solve?

**The re-scan problem.** Arrays only know *value at an index*. When you need *"is X present?"* or *"what value did I see for key K?"*, scanning is O(n). A hash map answers both in **O(1) average** by *indexing on the key*.

> Mental model: *hash map = array whose "index" is computed from the value itself via a hash function.*

```
key ──hash()──▶ index in bucket array ──▶ slot holds (key, value)
"apple" ──▶ 12 ──▶ ["apple": 3]
"banana" ─▶ 5  ──▶ ["banana": 7]
```

**Collisions** (two keys → same index) are handled by chaining (linked list per bucket) or open addressing. That's why it's O(1) *average*, O(n) *worst*.

---

## 2. Complexities — and the derivation behind each

| Operation | Average | Worst | Why |
|-----------|---------|-------|-----|
| Insert | O(1) | O(n) | hash + store; worst = massive collision |
| Lookup | O(1) | O(n) | same |
| Delete | O(1) | O(n) | same |
| Iterate all | O(n) | O(n) | must visit buckets |

**Derivation talk:** *"The hash function runs in O(k) where k is key length — usually treated as constant. The average bucket has ~1 element (load factor), so the lookup is O(1). Worst case, adversarial keys all collide, degrading to O(n) — that's why production maps re-balance or use binary buckets."*

**Memory:** O(n) for the hash table (n entries × overhead), plus key/value sizes.

---

## 3. THE BIG THREE interview dict patterns

### Pattern A — "store what you've seen" (Two Sum, duplicates)
```python
def twoSum(nums, target):
    seen = {}
    for i, x in enumerate(nums):
        if target - x in seen:
            return [seen[target - x], i]
        seen[x] = i
```
- O(n) time (one pass), O(n) space.
- **Dry run** `nums=[2,7,11,15], target=9`:
  | i | x | complement 9-x | in seen? | store |
  |---|----|---------------|----------|-------|
  | 0 | 2 | 7 | no | {2:0} |
  | 1 | 7 | 2 | yes {2:0} | return [0,1] |

### Pattern B — "counting frequencies" (Top-K, anagrams, majority)
```python
cnt = {}
for x in arr: cnt[x] = cnt.get(x, 0) + 1
# then: sort by count, or heap for top-k, or check count > n/2
```

### Pattern C — "group by a key" (Group Anagrams, group by remainder, indices)
```python
groups = {}
for s in strs:
    key = ''.join(sorted(s))   # anagrams share sorted form
    groups.setdefault(key, []).append(s)
```

---

## 4. WHEN to reach for hash vs alternatives

| Need | Choice | Why |
|------|--------|-----|
| "Seen before / complement / duplicate" | `set`/`dict` | O(1) membership |
| "Count of each element" | `dict` | O(1) increment |
| "Fastest raw iteration + O(1) space" | sort + pointers | n log n but no extra memory |
| "Top K" | dict count → heap | counting needs the map anyway |
| "Anagram grouping" | dict keyed by sorted/ count signature | canonical form |
| Very few possible values | **array** index (e.g. 26 lowercase, 0..255) | O(1), smaller constant |

> **Smart trade-off to verbalize:** *"For two sum I could sort and use two pointers, which uses O(1) space but O(n log n) time. With a hash map we get O(n) time at the cost of O(n) memory. For interview purposes, hash map."* This is the space-time trade-off discussion they love.

---

## 5. 0 → OPTIMAL: "Longest Consecutive Sequence"

**Problem:** length of the longest run of consecutive numbers (order in array irrelevant).

- **v0 Brute:** for each element, extend both directions counting. Worst O(n²). *Derivation: for each of n starts, look up to n.next steps.*

- **v1 Sort:** sort → scan for consecutive runs. **O(n log n)** time, O(1)/O(n) space.

- **v2 Optimal — set + only start of runs:**
```python
def longestConsecutive(nums):
    s = set(nums); best = 0
    for x in s:
        if x - 1 not in s:                 # x starts a run
            length = 0
            while x + length in s:
                length += 1
            best = max(best, length)
    return best
```
**Why O(n) despite the inner while:** we only start the while from the *beginning of a run* (`x-1 not in set`). Each element is visited once as a start; the total work across all runs is exactly n. *Amortized argument again — the inner scans total O(n).*

**Dry run** `[100,4,200,1,3,2]`:
| x | x-1 in set? | while walk | length | best |
|---|-------------|------------|--------|------|
| 100 | no (99∉) | 100 →100 | 1 | 1 |
| 4 | yes(3∈) skip | — | — | 1 |
| 200 | no (199∉) | 200 | 1 | 1 |
| 1 | no (0∉) | 1→2→3→4 | **4** | **4** |
| 3 | yes(2∈) skip | — | — | 4 |
| 2 | yes(1∈) skip | — | — | 4 |
Answer **4**.

**Complexity talk:** *"Inserting all into a set is O(n). Then for each element that starts a run I extend; the total extensions can't exceed n because runs are disjoint. So O(n) time, O(n) space."*

---

## 6. Common hash pitfalls (interview-real)

| Mistake | Reality |
|---------|---------|
| "O(1) forever" | It's average; collisions → O(n). Say "expected O(1)". |
| Mutating a dict while iterating | iterator errors — iterate over `list(d.items())` |
| Using hash to hold duplicate values | keys must be unique; store lists/indices |
| `String` as key = hashing the whole string | mention: hashing is amortized by caching (Java caches hash). |
| Forgetting negative/zero in count maps | initialize with `.get(x,0)` pattern |

---

## 7. Interview talk-track

> "I need to check complements without rescanning, so I'll store each visited value in a hash map keyed by value with its index. Lookup and insert are expected O(1), so this is a single O(n) pass using O(n) space. The trade-off vs sorting is time vs memory — for this size I'll take the hash map. Dry run: ..."

---

**Practice:** question bank hash section · **Next:** [`04-linked-lists.md`](04-linked-lists.md)