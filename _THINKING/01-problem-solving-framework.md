# 01 · Problem-Solving Framework (S.H.A.R.P.) — never go blank again

> This is THE most important skill in the repo. Not "how to code" — **how to start thinking** when you see a problem. Interviewers judge the journey as much as the answer. Run S.H.A.R.P. out loud and you will look like a stronger candidate than the person who silently mumbles "let me try something."

---

## The framework — six moves in fixed order

```
S  State the problem back + clarify constraints
H  Hash out examples (normal, edge, empty)
A  Articulate a brute force first (with its complexity)
R  Reason where the waste is (the bottleneck)
P  Produce the optimized approach (an "aha" that removes the waste)
T  Test with a dry run → derive final complexity → code cleanly
```

Run them **in order, out loud**, every single problem. Speed isn't the goal in the first 10 minutes — the framework is the speed.

---

## 1. S — STATE + CLARIFY (first 2 minutes)

You earn your first marks by *proving you understood the problem*. Say:

> "Let me restate: I need to find the longest contiguous subarray whose sum ≤ K, and return its length. Is that right?"

**Clarification checklist (ask these before writing anything):**
- Input sizes? `n` up to how many? (`10³` vs `10⁶` changes the allowed complexity — say *"10 above 10⁵ rules out O(n²)"*.)
- Sorted? Duplicates? Negative numbers? Zero? Unicode/ASCII?
- Return value: index vs value vs count? Any format requirement?
- Edge cases: empty input, single element, all-equal?

**What NOT to ask:** things trivially answered by examples, yes/no wars, or anything the interviewer already stated. Asking 3 quality clarifying questions is ideal.

---

## 2. H — HASH OUT EXAMPLES (draw them)

Write 3+ examples on the whiteboard before coding:

```
Example 1 (happy path): [2,1,5,2,3,2], K=7  →  window [2,1,5]=8 no, [1,5,2]=8... let me find max valid.
Example 2 (edge):       [] → 0
Example 3 (edge):       [7,7,7], K=7 → 1
Example 4 (trap):       [1,2,3], K=1 → 1     (window of one element)
```

**The trap example** is the one that exposes off-by-one bugs. Mention to the interviewer: *"I want to test the case where a single element is the whole answer, and the empty case."*

---

## 3. A — ARTICULATE THE BRUTE FORCE (this is expected, not shameful)

> "The naive solution is to check every subarray: there are n(n+1)/2 of them; for each I sum its elements, giving O(n²) — or O(n³) if I recompute each sum. So **O(n²) time, O(1) space**."

**Why mention brute first:** it sets a baseline, proves you can measure work, and makes the optimization *visible* (interviewers grade the delta). *Never* jump straight to optimal without naming brute force — an impulse that reads as "memorized solution."

---

## 4. R — REASON ABOUT THE BOTTLENECK

> "The waste is re-summing subarrays from scratch. After moving from window [2,1,5] to [1,5,2], I re-add three elements that I already summed before."

Name the pain in one crisp line — this is the "R" that separates framework-followers from problem-solvers.

---

## 5. P — PRODUCE THE OPTIMAL APPROACH

Tie the fix to a known pattern:

> "Instead of re-summing, I'll keep a sliding window: extend right, and while the sum exceeds K, shrink from left. Each element is added once and removed at most once, so it's **O(n)** time, **O(1)** space, replacing the O(n²) brute."

**Pattern cues** (full table in `02-pattern-recognition.md`):
- Contiguous subarray + constraint → window / prefix-sum.
- Pair sums / sorted → two pointers / hash.
- "Minimum X such that…" → binary search on answer.
- Generate all → backtracking.
- Count/optimize with overlap → DP.

**Offer alternatives honestly:** *"A prefix-sum array with binary search also works — O(n log n). But the window is O(n), so I prefer it."* — shows breadth.

---

## 6. T — TEST + DRY RUN + COMPLEXITY

1. **Dry run** with the trace table (see `_INTERVIEW/02-dry-run-technique.md`): a column per variable, one row per state change, from the happy path through the trap.
2. **State complexity with derivation**: *"O(n) time — right visits n, left visits at most n. O(1) space — two pointers."*
3. **Test edge cases** explicitly: empty, single, all-equal, max-value.

**Final talk-track for the whole problem (a full 45-second answer):**
> "Restating: max length subarray with sum ≤ K. Naive is O(n²). But since it's contiguous, a sliding window keeps a running sum — extend right, shrink left while invalid. Amortized: each index enters and leaves once, O(n) time O(1) space. Dry run: … so the answer is 5. Edge case single element gives 1 — correct."

---

## 7. The 5 minutes that decide your score

Interviewers internally grade like this (see `04-interviewer-psychology.md`):
- **Communication:** did they frame the approach out loud, or code silently?
- **Approach quality:** did they reason from brute → optimal with complexity at each step?
- **Correctness:** does the dry run cover edge cases?
- **Code quality / testing:** clean names, no magic values, handled the trap case.

**The trap you must avoid:** falling silent. Silence looks like a blank. Fill it with the framework — *"Let me think about what the brute force cost is while I gather examples."* Even a slow-but-talking candidate beats a silent-fast one on communication points.

---

## 8. Full worked S.H.A.R.P. — "Two Sum"

1. **S:** "Return indices of two numbers that sum to target. Can the same element be used twice? (No.) Sorted? Up to 10⁴ numbers." 
2. **H:** Examples: `[2,7,11,15],9 → [0,1]`; empty `[]`; `[3,3],6 → [0,1]` (distinct indices).
3. **A:** "Brute: for each i, scan j>i — n(n-1)/2 pairs → O(n²) time, O(1) space."
4. **R:** "For each element, finding its complement is the repeated O(n) scan."
5. **P:** "Store visited values in a hash map (value→index). For each x, check `target - x` in the map in O(1): one pass → O(n) time, O(n) space."
6. **T:** Dry run `[2,7,11,15]` — at x=7, complement 2 found. Complexity: O(n) + O(n). Edge: empty → loop exits.

---

## Practice protocol

For every problem you solve from the bank, *type out* the six S.H.A.R.P. steps (30 seconds) before coding. Do it even when solo — it becomes automatic, and automatic is what you want in the interview chair.

---

**Next:** [`02-pattern-recognition.md`](02-pattern-recognition.md) · **Back to:** [README](../README.md)