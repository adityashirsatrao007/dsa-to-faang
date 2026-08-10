<details>
<summary><b>The interviewer will ask about Backtracking — explore everything with pruning</b></summary>

**Q: "What is backtracking really?"**
A: "DFS over a decision tree: choose, recurse, UNDO. The undo (removing the choice) is the entire idea — it returns the state to how it was so the next sibling branch starts clean. Without the undo you get a corrupted shared path."

**Q: "Why must you copy the path — and WHERE?"**
A: "The path list is shared and mutated. You must add a COPY at the 'done' moment (leaves), not pass the live list downstream. Otherwise every output slot points to the same evolving object and the result is all-empty or all-final."

**Q: "Give the time complexities — subsets, permutations, N-Queens."**
A: "Subsets: O(n·2ⁿ) — 2ⁿ leaves, each snapshotted (copy O(n)). Permutations: O(n·n!). N-Queens: O(n!) worst with pruning — each row tries up to n, then n-1, etc. Say both the leaves count AND the copy cost — interviewers check you see why the ·n is there."

**Q: "How do you handle DUPLICATES in input for permutations/subsets?"**
A: "Sort first, then in the loop: `if (i > 0 && nums[i] == nums[i-1] && !used[i-1]) continue;` — only take the FIRST copy of any equal value per branch. The `!used[i-1]` guard is what blocks the sibling-duplicate while allowing the same value in different positions."

**Q: "N-Queens — how do you check a placement in O(1)?"**
A: "Track three boolean sets: occupied COLUMNS, ↘ diagonals (row+col key), and ↙ anti-diagonals (row-col+n key, offset to stay non-negative). A queen is safe iff all three are free. No board scanning — O(1) per candidate."

**Q: "How is backtracking different from DP when both explore states?"**
A: "Backtracking EXPLORES — generates every arrangement, prunes only obviously-dead branches; output is a collection of solutions. DP COMPUTES — reuses overlapping sub-results to return one optimized number (min/max/count) without enumerating. DP collapses the tree; backtracking walks it."

</details>