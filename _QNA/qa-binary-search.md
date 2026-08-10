<details>
<summary><b>The interviewer will ask about Binary Search — the extensions beyond sorted</b></summary>

**Q: "Why does binary search only need O(log n) comparisons?"**
A: "Each step discards HALF the remaining search space. From n to 1 it takes ⌈log₂ n⌉ halvings. Doubling the input adds exactly one comparison — that log-step count is what makes it the classic 'predictable time' algorithm."

**Q: "What's the off-by-one rule that keeps your binary search bug-free?"**
A: "Use `int mid = lo + (hi - lo) / 2` — NOT `(lo + hi) / 2` which overflows for large bounds — and keep a *clear invariant*: for the lower-bound shape, `lo` stays 'not good', `hi` stays 'good', loop until `lo + 1 == hi`. Whenever a search feels buggy, it's usually a violated invariant."

**Q: "Binary search works on unsorted input — when?"**
A: "When you're searching on the ANSWER and the predicate is monotone: 'is capacity X feasible?' Once X works, any X+k works. Capacity/speed/days/koko-bananas cities all fit. The input (weights) stays unsorted; it's the predicate that's sorted. That's the 'binary search on answer' superpower."

**Q: "Lower bound vs upper bound — what do they return?"**
A: "Lower bound: FIRST index where the predicate turns true (first element ≥ x). Upper bound: ONE past the LAST true (first element strictly > x). Together they give the range of equal elements: [lowerBound(x), upperBound(x))."

**Q: "Search in a rotated sorted array — what makes it work?"**
A: "One half is always fully sorted. Check which side the midpoint is on by comparing mid against hi (or lo); decide which side may contain the target from the sorted half's bounds. The 'one half must be sorted' insight keeps binary search valid through the rotation."

**Q: "Why don't you just do a linear scan since the array might be small?"**
A: "Because the question is about growth: doubling the input adds one step for binary search but doubles the scan. Even small arrays you should state O(log n) to show you recognize the pattern — interviewers reward pattern recognition over micro-optimization."

</details>