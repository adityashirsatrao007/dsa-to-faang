# 04 · Interviewer Psychology — how you're scored, hints, silence

> Interviews are a **game with knowable rules**. The interviewer is scoring a signal, not judging a personality. Understand the scoring, decode their hints, and manage the room. This module is the "mind game" layer on top of the DSA.

---

## 1. The real scoring rubric (what a "Strong Hire" looks like)

Leaked/known rubric tiers across companies (paraphrased):

| Rating | Signal they saw |
|--------|-----------------|
| **Strong Hire** | Derived brute→optimal *independently*, justified each step, clean code, no leaks, traversed edge cases, handled the follow-up well. |
| **Hire** | Optimal or near-optimal solution with light guidance; solid communication; one small bug found by dry run. |
| **Lean Hire** | Correct solution with some hints; complexity stated not derived; code mostly clean. |
| **Lean No-Hire** | Needed heavy hand-holding; stuck silently; couldn't explain complexity. |
| **No-Hire** | Wrong approach, no brute force, blocked, or negative signals (demeaning, rude, dishonest). |

**The key realization:** two candidates can write the *same* correct code and get different ratings — the difference is **communication + derivation + testing**.

---

## 2. Decoding interviewer hints (what each hint really means)

| Intervie-w you hear | Real decode | Your move |
|---------------------|-------------|-----------|
| "What's the time complexity of that inner loop?" | Your O(n²)-looking code has a hidden amortization OR a hidden cost. | Re-derive the inner loop's total work out loud. |
| "What if the input were sorted?" | There's a cheaper approach (two pointers / binary search). | Propose it. |
| "Is there a data structure that helps?" | A hash map / heap / deque to kill a scan. | Propose it. |
| "Can you clarify the assumption ... ?" | You're about to code a false assumption. | Restate; ask. |
| "That's correct, let me extend it..." | They liked it; the follow-up raises the bar. | Say: "Happy to extend." Then ask "does X change anything?" |
| Silence for 20-30s | They're evaluating OR waiting for you to think out loud. | Fill it: "I'm considering three options: ..., ..., and ... ." |

**Hint policy:** never feel defeated by a hint — hints are *breadcrumbs to the optimal path*, and taking them well is a positive signal (shown in the rubric: "with light guidance" is still a Hire).

---

## 3. Silence — the #1 killer. Here's the exact fill-in script

Never let the room go quiet. Use **the thinking-out-loud loop**:

```
1. "Let me restate the goal."
2. "The naive version is... cost is O(...) because ..."
3. "The bottleneck is ... "
4. "One idea: use a hash map / window / sort. Let me check it against an example."
5. If stuck: "I'm exploring whether the window approach keeps the invariant — 
    let me trace the small case."
```

Even *saying you're stuck and trying something* scores higher than silent correctness. Non-blocking statements reset the clock: *"I'm going to enumerate candidates in my head; speak in 20 seconds."*

---

## 4. They test "do you really know it?" — 4 probe questions to rehearse

Interviewers probe the same 4 things at every seniority:

1. **"Why is that O(___), precisely?"** → You must *derive* (halving, amortization, each element once, recursion tee). 
2. **"Can you do it in-place / O(1) space?"** → Offer the reuse/pointer-rewrite variant; state the time cost trade.
3. **"What if duplicate values / negative numbers / 10^7 elements?"** → Say the impact: "duplicates — I handle by ...; 10⁷ forces O(n), so window >> O(n²)."
4. **"Tell me the trade-off of approach A vs B."** → Give both axes: "A is O(n log n) but O(1) space; B is O(n) time, O(n) space. I'd pick B for this size, A if memory is the constraint."

Rehearse these turns — they appear, untouched, in most interviews.

---

## 5. Behavioral rounds are evaluated the same way

- They look for **specific, personal, measured** stories (STAR with numbers), not vague "I worked in a team."
- They test **self-awareness** — mention a failure AND the lesson.
- They probe **conflict + ownership** — have a story where you took responsibility.

---

## 6. Common candidate traps (self-sabotage)

| Trap | How it reads | Fix |
|------|--------------|-----|
| "I've seen this exact problem" | memorization — bad signal | "This looks like the sliding-window pattern because of 'contiguous'." |
| Rushing to code | no process | S.H.A.R.P. first. |
| Over-explaining code | wastes the clock | code clean, then trace. |
| Getting defensive on a hint | low coachability | "Ah, good point — so I can shift left only? Let me try..." |
| Negativity about previous employers | red flag | keep it neutral-positive. |
| Not asking questions at the end | low interest | 2-3 prepared role questions. |
| Arguing a bad complexity answer | — | correct yourself gracefully. |

---

## 7. Reading the room mid-interview

| Sign | Meaning | Adjust |
|------|---------|--------|
| Nodding / writing actively | engaged, on track | keep narrating |
| Typing/not looking (virtual) | may be taking notes OR distracted | keep voice steady, pause briefly |
| "Good. Let's move on." | they're satisfied | don't linger; move to test/edge |
| Asking 2nd question rapidly | they want depth/speed | speed up, tighten explanations |
| Giving a hint | you're off-path | take the hint, re-derive |

**End-of-round ritual:** summarize your answer, state final complexity, ask *"Is there anything you'd like me to reconsider?"* — shows coachability and closes the loop.

---

## 8. Final psychological prep (the night before)

- **Sleep > last-minute grind.** (Real data: rough nights cost more points than skipped problems.)
- Rehearse the SHARP sequence 3× out loud before bed — ritual lowers nerves.
- Pre-decide your "if I freeze" script: *"Let me restate … my naive is … so …"* — no thinking required under stress.

---

**Next:** [`05-behavioral.md`](05-behavioral.md)