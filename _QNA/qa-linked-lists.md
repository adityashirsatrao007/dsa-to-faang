<details>
<summary><b>The interviewer will ask about Linked Lists — pointer chess</b></summary>

**Q: "Why use a dummy/sentinel head?"**
A: "Removing (or inserting before) the FIRST node ordinarily needs a special case for `head`. A dummy node means every operation works identically — you operate on dummy.next and read dummy.next at the end. It deletes a whole class of edge-case bugs."

**Q: "Slow/fast pointer — why does it find the middle?"**
A: "Fast moves 2 steps, slow moves 1. When fast reaches the end (k steps), slow has covered k steps = half the list — the middle. Same trick finds the n-th from the end (offset) and detects cycles (they meet if a cycle exists)."

**Q: "Reverse a linked list — why do you save next first?"**
A: "`cur.next = prev` destroys the forward link; the next iteration needs the ORIGINAL cur.next to advance. If you don't snapshot `next` before rewiring, you lose the rest of the list. That single save-before-break is the most-asked micro-rule."

**Q: "Iterative vs recursive reversal — trade-offs?"**
A: "Iterative: O(1) extra space, three-pointer dance. Recursive: more elegant, but O(n) call-stack space and can overflow on long lists. Give iterative first, mention recursive is the O(n)-space follow-up."

**Q: "How do you detect a cycle AND find where it starts?"**
A: "Floyd's tortoise-hare finds the *meeting point* (proves a cycle exists). Then reset slow to head and advance BOTH one step at a time — they meet at the cycle's entry. Distance from head to entry = distance from the meeting point to entry. Say the proof; crediting Floyd's algorithm lands well."

**Q: "Merging two sorted lists — iterative answer??"**
A: "Dummy head + a 'mergeTo' pointer. At each step attach the smaller current head and advance its list. O(lenA + lenB). This is Amazon's recursive-vs-iterative favorite."

</details>