<details>
<summary><b>The interviewer will ask about Pattern Recognition — spotting the tool under 30 seconds</b></summary>

**Q: "How do you know when to use a sliding window vs two pointers?"**
A: "Sliding window = a *contiguous range* that must satisfy a property while extending/shrinking (subarray, substring, 'at most K'). Two pointers = comparisons *across* a sorted order (closest pair, container with most water, three-sum). If it says 'contiguous' or 'window', it's sliding; if it says 'sorted' or 'pair/triplet', it's two pointers."

**Q: "When should you reach for binary search even though the input isn't sorted?"**
A: "Whenever the answer is a number and the predicate 'is X feasible/monotone?' is a monotone staircase. E.g., 'minimum capacity so that I can ship in ≤ D days'. More capacity never hurts → monotone → binary search on the answer."

**Q: "'Find all ways / all subsets' — what's your immediate instinct?"**
A: "Backtracking. 'Generate ALL' is the trigger word. If I also see overlapping sub-calls with min/max/count, it's likely DP. If the number of possibilities is astronomically large but n is tiny (≤ 20), backtracking with pruning is intended."

**Q: "How do you choose between a HashSet, HashMap, and a heap for duplicates/top-k?"**
A: "Existence check → HashSet. Value → mapped value (counts, indices, groups) → HashMap. 'k-th / top-k smallest-largest' → heap. Frequency-counting is usually HashMap first, then a heap for extraction."

**Q: "What five patterns cover the majority of FAANG problems?"**
A: "(1) Hash-map/store-what-you-see, (2) two-pointers, (3) sliding-window, (4) binary-search-on-answer, (5) backtracking/DP for optimization. Recognize those five and you've categorized most of what you'll meet."

</details>