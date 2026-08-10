<details>
<summary><b>The interviewer will ask about Greedy — when a local choice is globally optimal</b></summary>

**Q: "How do you know a problem is greedy?"**
A: "A local rule that provably doesn't hurt the future: 'always pick the earliest-ending interval', 'always take the heaviest first'. If a local choice can NEVER make the global result worse, greedy is safe. If choices interact (they block each other), it's likely DP instead."

**Q: "What's the proof mindset for greedy — exchange argument?"**
A: "Show that any optimal solution can be *transformed* into one containing your greedy choice without hurting it. E.g. for interval scheduling: the earliest-finishing interval leaves the maximum remaining time, so any optimal schedule can swap in this interval and still be optimal. That 'can swap in the greedy choice' proof is the gold standard."

**Q: "DP vs greedy — give a single-line decision you use."**
A: "'If my first pick can lock me out of a better configuration, it's DP; if every pick stands alone and helps, it's greedy.' Interval scheduling is greedy because the earliest end dominates; 0/1 knapsack is DP because picking a high-value item can exclude a better set."

**Q: "Jump Game II — why is the greedy 'reach-based' correct?"**
A: "Track the farthest index reachable from the CURRENT level of jumps. Each jump extends 'farthestReachFromLevel'; when the level's end is reached, you MUST take a jump to the new maximum — and no strategy can beat the furthest reach because it's a superset of all options. The greedy leaps, not steps."

**Q: "Gas Station — the 'if total gas ≥ total cost, a start exists' trick?"**
A: "(1) If cumulative gas − cumulative cost over the whole circuit is negative → no start exists. (2) Otherwise, the start is the station AFTER the point where the running deficit bottoms out — starting there, the deficit never again goes negative. That single-pass trick is a classic greedy."

**Q: "When is greedy WRONG that people try anyway?"**
A: "Whenever a choice excludes a better one later — 'pick the heaviest item' fails for knapsack (two light items can beat one heavy one); 'pick the closest fuel stop' can fail. If you can name one counterexample to the local rule, it's not greedy — it's DP."

</details>