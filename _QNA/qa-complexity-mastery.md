<details>
<summary><b>The interviewer will ask about Complexity Mastery — amortized analysis & tight bounds</b></summary>

**Q: "Prove to me that your O(n) solution with an inner while-loop is actually O(n)."**
A: "The inner `while` doesn't restart from scratch each time — every element can be *removed* at most once, and the pointer only advances. So across the whole run the inner loop executes ≤ n times total, not n times per outer iteration. Sliding window and two-pointer rely on this exact argument."

**Q: "What is the difference between best, average, and worst case? Which do we report?"**
A: "Worst case is what we report — it's the guarantee. Best case (already sorted) misleads. Average case (e.g. quicksort O(n log n)) is useful practically but the worst case O(n²) is what we must tolerate."

**Q: "Explain the master theorem for divide-and-conquer recurrences."**
A: "For T(n) = a·T(n/b) + O(n^d): if d > log_b(a), T = O(n^d); if d == log_b(a), T = O(n^d log n); if d < log_b(a), T = O(n^(log_b a)). Merge sort: a=2, b=2, d=1 → d==log_b(a) → O(n log n)."

**Q: "Why do we drop constants and lower-order terms?"**
A: "Big-O describes *growth rate*, not timer values. 3n and 100n both double when n doubles. Constants are machine-specific; the growth class is portable, which is exactly what interviewers compare."

**Q: "What does Ω and Θ mean and when would you use them?"**
A: "Ω is a lower bound (best case growth), Θ is a tight bound (matched upper + lower). Θ(n) means the runtime is *both* O(n) and Ω(n) — it's what you claim when you can prove the algorithm must touch every input."

</details>