# 05 · Greedy Algorithms — local choice, global optimum

> Greedy = at every step make the **best immediate choice**, and hope it composes into the global optimum. It only works when the problem has the **greedy-choice property** (a local best leads to a global best) — knowing *when* it applies is the real skill.

---

## 1. INTUITION — the greedy bet

```
Don't be greedy: consider ALL futures, pick the combo (DP/shortest-path)
Be greedy: pick the locally-best NOW, and PROVE nothing better is lost
```

Classic example — **coin change with denominations [25, 10, 5, 1]** (US coins): to make 36 cents, always take the largest coin ≤ remaining: 25, 10, 1 → 3 coins. Greedy works here because larger denominations are multiples of smaller ones.

BUT the **same problem fails with [1, 3, 4]** for change of 6: greedy picks 4 + 1 + 1 = 3 coins, but the optimum is 3 + 3 = 2 coins. **This single example is the difference between greedy and DP** — if greedy picks a denomination that blocks a better two-coin combo, greedy was wrong.

> **When greedy works:** the local decision *cannot* be part of a worse outcome. Interviewers ask "why would greedy give the optimal answer?" — answer with the greedy-choice / exchange argument, or switch to DP.

---

## 2. How to recognize a greedy problem (signals)

| Signal | Greedy? |
|--------|---------|
| "choose intervals that don't overlap" | sort by end → always pick earliest-ending | 
| "maximum number of sessions/jobs" | earliest-finishing-first |
| "minimum number of platforms/rooms" | timeline sweep with sorting |
| "jump to reach the end — min jumps" | interval jump reach extension |
| "can you reach / max profit each step" | pure tracking (no future needed) |
| "candy / replish gas station" | local net balance + global proof |
| "Huffman / task scheduler / meetings" | priority + frequency greedy |
| "partition with smallest remaining capacity" | sort + two pointers greedy fills |
| Non-multiple coin change | **NOT greedy** → DP |

---

## 3. The two proof mindsets (sound senior during interviews)

1. **Greedy-choice property:** at each step, an optimal solution contains the greedy choice. (So choosing it never hurts.)
2. **Exchange argument:** take an optimal solution; swap in your greedy choice; show the result is *no worse*, therefore an optimal solution exists containing the greedy choice.

**Example spoken (interval scheduling):**
> "Sort by end time and always pick the interval that finishes earliest. Take any optimal schedule; the earliest-finishing interval can replace its first interval without causing overlap — because it ends no later. So there's an optimal schedule containing the greedy first pick, and I can recurse on the rest. Hence greedy is optimal."

That exact reasoning — *exchange argument* — impresses interviewers.

---

## 4. The classic greedy set (0 → optimal)

### 4.1 Interval scheduling (maximum non-overlap)
```python
intervals.sort(key=lambda x: x[1])       # sort by END
count, last_end = 0, float('-inf')
for s, e in intervals:
    if s >= last_end:
        count += 1; last_end = e
return count
```
**O(n log n)** (sort dominates) + O(n) scan → O(n log n), O(1) space.

### 4.2 Jump Game I & II
**I (can you reach the end?):**
```python
reach = 0
for i in range(len(nums)):
    if i > reach: return False
    reach = max(reach, i + nums[i])
return True
```
**II (minimum jumps):** keep `end` of current jump and `farthest`:
```python
jumps = farthest = end = 0
for i in range(len(nums)-1):
    farthest = max(farthest, i + nums[i])
    if i == end:
        jumps += 1
        end = farthest
return jumps
```
Complexities O(n), O(1). **Why greedy:** the future of a chosen jump only improves with `farthest`; no future state matters → local coverage max is safe.

**Dry run Jump Game II** `[2,3,1,1,4]`:
| i | nums[i] | farthest | i==end? | jumps | end |
|---|---------|----------|---------|-------|-----|
| 0 | 2 | 2 | yes(0) | 1 | 2 |
| 1 | 3 | 4 | no | 1 | 2 |
| 2 | 1 | 4 | yes(2) | 2 | 4 |
| 3 | 1 | 4 | no | 2 | 4 |
Return **2**.

### 4.3 Gas Station
```python
def canCompleteCircuit(gas, cost):
    total = cur = start = 0
    for i in range(len(gas)):
        total += gas[i] - cost[i]
        cur += gas[i] - cost[i]
        if cur < 0:
            start = i + 1; cur = 0
    return start if total >= 0 else -1
```
**Why the `cur<0 → restart` is valid:** a station can't be reached from an earlier start if the deficit accumulates; since total ≥ 0 guarantees a solution exists, the post-failure start is it. O(n), O(1).

### 4.4 Assign Cookies / maximum profit by deadline
Both sort one/both arrays and greedily match the smallest feasible. O(n log n).

---

## 5. Complexity summary (derived)

| Problem | Time | Space | Derivation |
|---------|------|-------|-----------|
| Interval scheduling | O(n log n) | O(1) | sort + linear scan |
| Jump Game I/II | O(n) | O(1) | single pass, two vars |
| Gas Station | O(n) | O(1) | single pass |
| Task Scheduler | O(n) | O(26) | frequency + idle math |
| Huffman / K-merge | O(n log n) | O(n) | heap per step |

**Common theme:** greedy scans are almost always O(n) or O(n log n) (if sorting first). Say the sort line: *"Sorting by the right key first, then a linear pass — total O(n log n)."*

---

## 6. Interview talk-track (greedy)

> "I'll sort intervals by end time and greedily pick the earliest-finishing one that doesn't overlap — because any optimal solution can be shown (by exchange) to contain my first pick, and the problem then recurses on the rest. So greedy is optimal here. That's O(n log n) for the sort plus O(n) for the scan."

> *(if asked "is greedy correct?")*: "Yes, because the greedy-choice property holds: picking the earliest finish never blocks an optimal schedule — I can prove it by swapping. If that property didn't hold, I'd reformulate as DP."

---

**Next:** [`06-dynamic-programming.md`](06-dynamic-programming.md)