<details>
<summary><b>The interviewer will ask you to dry-run — and judges how you do it</b></summary>

**Q: "Show me your dry-run process with a trace table."**
A: "Every variable is a COLUMN, every state change is a ROW. I process the small example end-to-end, updating columns, and name the invariant each row preserves. For recursion I draw the call stack (enter → compute → return) instead. The act of building the table — before running code — is what they're scoring."

**Q: "Your loop is O(n) — verify with a concrete n."**
A: "I count pointer movements (each element enters once, leaves once → ≤ 2n), which is the defacto proof of linearity. For recursion I count nodes in the recursion tree and name the base case's depth bound."

**Q: "What if the happy path passes but your edge case fails?"**
A: "That's normal — I run the edge-case trace (empty input returns early; single element short-circuits; equal elements exercise the no-duplicate skip). A proven dry-run that survives those three tells the interviewer I'm thorough, not just fast."

**Q: "Dry-run this recursive function — show the stack."**
A: "I push frames for each recursive call naming its arguments, unwind on the base case, and return values up the stack. The key discipline: I never skip the BASE case when tracing — that's where most 'it should be right' mistakes hide."

**Q: "Why do you dry-run BEFORE running the code?"**
A: "Because dry-run is a correctness PROOF by hand, not a debugging step. If I can't hold the invariant in a trace, the code won't hold it either. It also forces me to commit to semantics (what does this variable mean?) before keystrokes."

</details>