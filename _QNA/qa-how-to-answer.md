<details>
<summary><b>The interviewer will ask you to demonstrate HOW you answer — the talktrack itself</b></summary>

**Q: "Walk me through your approach before you start coding."**
A: "I restate the problem in my own words, confirm constraints (input size, edge cases), draw one example, state a brute force and its cost to prove understanding, then present the optimal approach with its complexity, and only then open the editor. (This is S.H.A.R.P. in action — see Phase 2.)"

**Q: "Why did you choose Java for this solution?"**
A: "Java's standard library matches the patterns: HashMap for store-what-you-see, PriorityQueue (min-heap) for top-k, Deque/ArrayDeque for stack & queue, and O(1) random-access arrays. I'll mention the class I'd use and its complexities as I go — e.g. 'I'll use a PriorityQueue as a min-heap, so poll() gives the smallest in O(log n).'"

**Q: "What would you do if your code has a bug in the dry run?"**
A: "I talk through the trace table aloud, find the state transition that contradicts my invariant, fix it, and re-run the same trace — not just the failing case. Admitting 'my invariant was X, this row breaks it' scores better than silent debugging."

**Q: "Are there edge cases you'd test?"**
A: "Always three: empty input, single element, and the largest/all-identical input. Then the problem-specific traps (negatives, duplicates, overflow on sums). Naming those categories is itself a talking point."

**Q: "What's your plan for the last two minutes of the round?"**
A: "I offer to walk the interviewer through the code line-by-line, restate complexity, and clearly ask if they want me to test any particular case. That 'closing pitch' leaves a final organized impression even under time pressure."

</details>