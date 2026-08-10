<details>
<summary><b>The interviewer will ask about Dynamic Programming — the hard one made mechanical</b></summary>

**Q: "How do you know a problem is DP?"**
A: "Two signals: (1) OVERLAPPING subproblems — the same small call recalculated many times; (2) OPTIMAL substructure — the optimal answer contains optimal answers to subproblems. Trigger words: min/max/cost/ways + choose/not-choose + subsequence. If the recursion tree of the brute force has repeated nodes, it's DP."

**Q: "Walk through your 4-step DP process."**
A: "(1) Define the state precisely — what does dp[i] mean? (nothing else. (2) Write the recurrence — how is dp[i] built from earlier states? (3) Fill base cases by hand. (4) Choose bottom-up tabulation or top-down memoization. Every DP I solve follows exactly those four steps — no pattern-spaghetti."

**Q: "Memoize vs tabulate — which and why?"**
A: "Memoization (top-down): inherit the recursion, only computes REACHABLE states, easier to get right; costs call-stack space and per-call overhead. Tabulation (bottom-up): no stack, easy to compress to 'previous row' or two variables (O(1) space for stairs), often faster. Start memo for correctness, switch to tabulation when space matters."

**Q: "Why can climbing stairs be O(1) space?"**
A: "dp[i] only ever needs dp[i-1] and dp[i-2] — two rolling variables, not an n-sized array. Most 1-D DPs that only look back a CONSTANT window compress this way; 2-D DPs usually compress to the previous ROW. That 'drop the table' step is a huge signal of seniority."

**Q: "0/1 knapsack — why loop the capacity BACKWARD?"**
A: "Because each item may be used at most once. Backward (W → weight) ensures dp[w - wt[i]] was computed WITHOUT this item — no reuse. Looping forward would let the same item be grabbed repeatedly → that's the UNBOUNDED knapsack. The direction of the inner loop IS what distinguishes the two."

**Q: "How is 'coin change (fewest coins)' an unbounded knapsack?"**
A: "Coins can be reused without limit — so the inner loop runs FORWARD (each coin applies to higher amounts again). Amount is the capacity, coin is the item, cost is '1 coin', and dp[a] = min over coins of dp[a - coin] + 1. Naming the knapsack variant (unbounded) on sight is a top-differentiator."

**Q: "Edit distance — what do the three operations map to in the table?"**
A: "dp[i][j] = edit distance for a[:i] vs b[:j]. If chars match: dp[i-1][j-1]. Else 1 + min of: delete (dp[i-1][j]), insert (dp[i][j-1]), replace (dp[i-1][j-1]). The state is the two prefix lengths; the recurrence is the three operations. Memorize the recurrence, not the code."

</details>