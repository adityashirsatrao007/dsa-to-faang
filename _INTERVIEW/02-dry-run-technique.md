# 02 · The Dry-Run Technique — trace tables that score points

> Interviewers weight a **well-executed dry run** nearly as much as the code itself. It proves you didn't just memorize — you understand what the algorithm actually does. This module teaches THE trace-table format and how to use it to catch bugs live.

---

## 1. WHY dry runs decide interviews

When you dry-run, you are doing three things interviewers reward:
1. **Verifying correctness** — catching off-by-one/index bugs before they eat 10 minutes.
2. **Proving understanding** — a memorized solution produces a dry run that breaks; an understood one produces a clean trace.
3. **Communicating the algorithm** — the trace *is* the explanation.

**The rule:** always dry run on **your own chosen examples** (not the sample from the prompt) and finish on an **edge case** (empty, single, all-equal, max-value).

---

## 2. THE TRACE-TABLE FORMAT (use this everywhere)

A trace table is a table with:
- one **column per variable** the algorithm mutates,
- one **row per state change** (per loop iteration / recursion step),
- a note column explaining *why* the change happened.

Example — Two Sum on `[3,2,4], target=6` with a hash map:

| i | x | complement (6-x) | seen? | action |
|---|-----|-------------------|-------|--------|
| 0 | 3 | 3 | no | seen[3]=0 |
| 1 | 2 | 4 | no | seen[2]=1 |
| 2 | 4 | 2 | yes @idx1 | return [1, 2] |

The final answer `[1,2]` is *readable from the table* — that's the point.

---

## 3. TRAIN YOUR CHART on the classic algorithm — Binary Search

Trace `binarySearch([1,3,5,7,9], 7)`:

| lo | hi | mid = lo+(hi-lo)//2 | arr[mid] | decision |
|----|----|---------------------|----------|----------|
| 0 | 4 | 2 | 5 | 5<7 → lo=3 |
| 3 | 4 | 3 | 7 | ==7 → return 3 |

Count of rows = number of iterations, which *is* the complexity argument. Point that out: *"Three iterations for 5 elements — log₂(5) ≈ 2.3, so consistent with O(log n)."*

---

## 4. DRY RUN TEMPLATE FOR RECURSION — the call-stack trace

For recursion, trace both the *stack building* and *unwinding*. Example `gcd(48,18)`:

| call | a | b | a%b | returns |
|------|---|---|-----|---------|
| gcd(48,18) | 48 | 18 | 12 | calls gcd(18,12) |
| gcd(18,12) | 18 | 12 | 6 | calls gcd(12,6) |
| gcd(12,6) | 12 | 6 | 0 | calls gcd(6,0) |
| gcd(6,0) | 6 | 0 | — | **returns 6** (base) |

Unwind: everything returns 6. Answer 6, and row count = 4 ≈ log₁₀-scale steps → consistent with O(log).

**For tree recursion (e.g., maxDepth):** draw the tree, label each node visited in order, and show the return value bubbling up. This is exactly what your `03-recursion` module trains.

---

## 5. THE EDGE-CASE DRILL (always finish with these)

After the happy-path trace, run one or more of:

| Case | Example | What it catches |
|------|---------|-----------------|
| Empty | `[]` or `null` | early-return/base-case handling |
| Single element | `[x]` | off-by-one initializations |
| All equal | `[2,2,2,2]` | window-logic / duplicates |
| Extremes | min/max ints, negative numbers | overflow, sign bugs |
| Reverse order | `[5,4,3,2,1]` | direction assumptions |

Say it out loud: *"Let me also check the empty array — my first loop won't execute and returns the default, so 0. Good."*

---

## 6. How to catch YOUR OWN bug during a dry run

If a trace gives a wrong result:
1. **Say what happened** — *"The window shrinked too far at i=3, left passed right — there's my bug."*
2. **Isolate the offending row** — the step where an invariant breaks.
3. **Fix forward** — adjust and resume the trace from that row (do NOT restart silently; narrate the repair).

**The interviewer's mental note:** a candidate who catches and fixes a bug cleanly, out loud, often scores *higher* than a perfect-answer candidate who never tested.

---

## 7. FULL DEMO — dry run of "Max Subarray (Kadane)" end-to-end

Problem: `[-2, 1, -3, 4, -1, 2, 1, -5, 4]` → answer 6.

Algorithm: `cur = max(x, cur+x)`, `best = max(best, cur)`.

| x | cur before | cur = max(x, cur+x) | best |
|---|-----------|---------------------|------|
| -2 | 0 | -2 | -2 |
| 1 | -2 | 1 | 1 |
| -3 | 1 | -2 | 1 |
| 4 | -2 | 4 | 4 |
| -1 | 4 | 3 | 4 |
| 2 | 3 | 5 | 5 |
| 1 | 5 | 6 | 6 |
| -5 | 6 | 1 | 6 |
| 4 | 1 | 5 | **6** |

Answer 6 = subarray `[4,-1,2,1]`. Then, out loud: *"Trace ends at 6, and I derived O(n) because cur/best are single values; space O(1)."*

---

## 8. Dry-run checklist (put at top of every practice solution)

```
[ ] Happy path traced (3+ rows)
[ ] Edge case traced OR reasoned in one line
[ ] Every variable has a column
[ ] Final answer visible in the table
[ ] Complexity sentence attached
```

---

**Next:** [`03-company-breakdown.md`](03-company-breakdown.md)