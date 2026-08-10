<details>
<summary><b>The interviewer will ask about the Problem-Solving Framework (S.H.A.R.P.)</b></summary>

**Q: "How do you approach a problem you've never seen?"**
A: "I never code first. I (1) ask clarifying questions about input size and edge cases, (2) draw examples by hand, (3) state a brute force — even O(n²) — to prove I understand the problem, (4) find the bottleneck, (5) only then propose the optimal approach, and (6) dry-run it on my examples before writing. That order has never failed me."

**Q: "Why do you brute-force first? Isn't that a sign of weakness?"**
A: "The brute force proves I understand the problem's mechanics, gives a correctness baseline, and — critically — it exposes the *bottleneck* I need to remove. Every optimal solution is a brute force plus one insight; the interviewer is scoring the insight."

**Q: "Walk me through Two Sum as a full example of your framework."**
A: "State: can I use the same element twice? Handle the O(n²) pairs, then notice: when I'm at an element I don't need to search backward — I just need to remember *if I've seen its complement*. A HashMap turns the inner O(n) scan into O(1). O(n) time, O(n) space."

**Q: "What clarifying questions are worth asking in the first two minutes?"**
A: "Input size (dictates possible complexity), negative numbers / zeros, duplicates, sorted or not, empty inputs, and memory limits. Each answer can change the intended solution — ask before you start."

**Q: "You found the optimal solution — how do you check it under pressure?"**
A: "Dry-run on my drawn examples, including an edge case (empty, single, all-equal), and state the complexity aloud *before* writing code. If I get stuck, I verbalize what I'm thinking — silence reads as panic."

</details>