<details>
<summary><b>Company-specific questions interviewers from each FAANG will ask</b></summary>

**Q: (Google) "Model this unfamiliar story-problem as a graph and solve it."**
A: "I explicitly name NODES and EDGES before choosing the algorithm — Google's on-sites are modeling-heavy. I'd say 'each X is a node, an edge exists when Y; this is reachability, so BFS/DFS in O(V+E)', and only then code. Naming the model first is the answer."

**Q: (Amazon) "Give me a follow-up on this tree problem — and what if inputs are huge?"**
A: "Amazon chains follow-ups. I'd re-derive: iterative version (explicit stack), space-reduced version (drop the visited set where possible), and the streaming variant ('what if data arrives as a stream?'). Ending with 'and if n is 10^9, I need O(n log n) or better' shows scale-awareness."

**Q: (Meta) "Solve it fast — 20 minutes, wants the pattern immediately."**
A: "I skip preamble and name the pattern in one line ('this is sliding window + a count map'), then implement cleanly. Meta rewards speed and pattern fluency, so I'd give the O(1)-space version conclusions early rather than the O(n) brute force as a long opener."

**Q: (Microsoft) "DP problem — what would a hindsight-based (greedy) solution miss?"**
A: "Microsoft loves the 'would you have known this is DP?' question. I answer with the two signals — overlapping subproblems and optimal substructure — and prove brute-force can't be greedy by counterexample. Showing WHY each greedy fails is what separates DP fluency."

**Q: (Apple) "Practical/mutable problem — implement against a device-like API."**
A: "I lean on interfaces and immutable copies, name the exact Java collections (StringBuilder not string-concat, ArrayDeque not Stack), and mention real resource bounds (memory footprint of the structure). Apple's interviews reward clean production-leaning Java more than exotic tricks."

**Q: "How do you adapt the same fixed talktrack to all five companies?"**
A: "The skeleton stays (restate → example → brute → optimal → dry-run), but the EMPHASIS shifts: Google = modeling, Amazon = follow-ups & scale, Meta = speed & pattern-naming, Microsoft = DP reasoning, Apple = production-grade Java. Saying that sentence itself shows senior preparation."

</details>