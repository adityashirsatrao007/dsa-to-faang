# 01 · How to Answer — talk-track, structure, STAR, and the closing pitch

> This module is the "how to answer to the interviewer" deliverable. It gives the exact 5-minute routine for a coding round, the STAR formula for behavioral rounds, and the 2-minute closing pitch. Combine with the S.H.A.R.P. framework from `_THINKING/01`.

---

## Part 1 · The interviewer is scoring 4 axes (memorize this)

| Axis | Weight | What they're watching |
|------|--------|-----------------------|
| **Approach** | high | Do you derive (brute → optimal), not recite? |
| **Communication** | high | Are you talking out loud, structuring the reasoning? |
| **Coding correctness** | high | Correct + clean + handled edge cases |
| **Complexity analysis** | medium-high | Can you derive time/space with a "why"? |

Speak to all four and you score all four.

---

## Part 2 · The exact 45-minute coding interview routine

```
0:00-0:02  Clarify the problem (S.H.A.R.P. S)
0:02-0:05  Solve by hand on examples (H)
0:05-0:10  Propose brute force + complexity (A + R)
0:10-0:15  Propose optimal + WHY removes the waste (P)
0:15-0:30  Write clean code (name things, no magic numbers)
0:30-0:35  Dry run on your examples with a trace table (T)
0:35-0:40  Edge cases + iterate if they push you
0:40-0:45  Recap + clean complexity summary
```

**Golden rule: never start coding before the optimal approach is agreed with the interviewer.** Say *"Shall I code this up?"* — it signals collaboration, not lone-wolf behavior.

---

## Part 3 · The talk-track formula (every coding answer)

Fill this template — it works for every problem:

```
1. RESTATE:    "Let me make sure I understand — I need to ... "
2. COMPLEXITY: "The naive brute force does X, so it's O(___)."
3. BOTTLENECK: "The waste is that it re-does ___."
4. OPTIMAL:    "If I ___ (pattern name), that ___, so it's O(___)."
5. DRY RUN:    "Let me trace [example] → ... it gives ___."
6. WRAP UP:    "So final complexity is O(___) time, O(___) space. 
                And I tested the empty case/all-equal case."
```

**A complete 30-second answer (Two Sum):**
> "Restating — return indices of two numbers summing to target. Naive is O(n²) over pairs. The waste is re-scanning for a complement each time; if I keep a hash map of seen values, complement lookup is O(1), so it's O(n) time, O(n) space. Dry run: with [2,7,11,15] and target 9 ... we find 2, answer [0,1]. Edge: empty array → loop exits, returns nothing."

---

## Part 4 · When the interviewer gives a hint — respond like this

| They say | You say (structure) |
|----------|---------------------|
| "Is there a way to avoid the inner loop?" | "Right — the inner scan is redundant. What if we keep a running window…" |
| "What if the data were sorted?" | "Then I could use binary search / two pointers to narrow the space…" |
| "Can you do it with O(1) space?" | "I can reuse the input array in place instead of copying with a paired overwrite." |
| "What's the complexity again?" | Derive out loud, don't just restate: "each element touches ... , so O(...)." |

**Rule: hints are not failures.** Treat any hint as an invitation to think aloud faster. Never say "oh I knew that" or get defensive.

---

## Part 5 · STAR for behavioral rounds (the answer format)

**STAR** = Situation → Task → Action → Result. Every behavioral answer follows it:

> "When I led the NYC taxi pipeline (Situation), my task was to process 3M trips daily under budget (Task). I built an Airflow+dbt pipeline with incremental loads and a DuckDB fallback (Action), cutting runtime 60% and staying within compute budget (Result). I'd reuse the same 'incremental over full' thinking here."

**Company-value tint:** Amazon LPs → "Customer Obsession", Google → "Impact/Scalability", Meta → "Move Fast", Microsoft → "Growth/collaboration". Match the story angle to the company. Full LP library: `05-behavioral.md`.

**The formula for one behavior:**
```
STAR + Data (the number) + Lesson (the "so I now think X")
```

---

## Part 6 · The closing pitch (last 2 minutes)

The exact "5 questions to ask" openings that score:

1. **Role-research:** "What does success look like for this role in the first 6 months?"
2. **Team-growth:** "What's the team's roadmap this year, and where would this position push hardest?"
3. **Engineering-culture:** "How do you balance shipping speed with designing for scale here?"
4. **Personal-fit:** "What would you want a new teammate to bring that's hard to find?"
5. **Feedback-window:** "What's one thing I could strengthen if I were to reapply?"

Avoid: salary first, "did I pass?", yes/no questions, nothing (lack of curiosity reads poorly).

---

## Part 7 · The 5 biggest talk-track mistakes

| Mistake | Fix |
|---------|-----|
| Go silent while solving | Narrate: "I'll consider... the idea is to..." |
| Code before agreement | Ask "shall I implement this approach?" |
| Jump to optimal without brute force | Always name the naive cost first |
| Skip the dry run | Trace at least 3 cases out loud |
| Mumble complexity | Derive: "because each step halves / each element counted once" |

---

## Example: full transcript-quality simulation (Longest Substring)

> "Restating: longest *substring* (contiguous) with all unique chars. Brute force tries all substrings — n² of them, and checking uniqueness is another O(n) → O(n³). The triplication is the waste. I'll use a sliding window with a map of char→last index: extend right, and when a char repeats inside the window, move left just past its last occurrence. Both pointers move at most n times → O(n) time, O(n) space, and for lowercase ASCII it's effectively O(1) working-set. Dry run: 'abcabcbb' ... so best is 3 ('abc'). Edge single char → 1. That matches expectation — done."

---

**Next:** [`02-dry-run-technique.md`](02-dry-run-technique.md)