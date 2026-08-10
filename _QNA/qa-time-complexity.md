<details>
<summary><b>The interviewer will ask these about Time & Space Complexity — open all, know the answers cold</b></summary>

**Q: "What's the time complexity of your solution and why?"**
A: State the final complexity FIRST, then derive it from the work being done. "It's O(n) because each of the n elements is processed a constant number of times — the inner `while` only advances the index, so the total is bounded by n." Don't just name-drop Big-O; prove you know *where the work comes from*.

**Q: "You said O(n log n) — derive it."**
A: "The algorithm halves the problem (log n levels) and does O(n) work per level, so n · log n total. Merge sort is the canonical example." Being able to *derive* (not memorize) is the whole point of this module.

**Q: "What's the difference between O(n), O(n log n) and O(n²) in real terms?"**
A: "For n = 1e6: O(n) is instant, O(n log n) is ~20M ops (fine), O(n²) is 1e12 ops (hours). The rule of thumb: keep operations under ~1e8."

**Q: "What is amortized O(1) — give an example?"**
A: "A dynamic array (ArrayList). Most appends cost 1, but when the array doubles, one append copies all existing elements. Across n appends the copies total 1+2+4+...+n/2 = n-1, so each append is *amortized* O(1), even though a single append can be O(n)." (This is the exact Stack Overflow question interviewers reuse.)

**Q: "Is O(2^n) acceptable for a 2-billion-item input?"**
A: "No — at ~25 items you've already blown the 1e8 budget. But with heavy pruning or if n is provably tiny (n ≤ 20), backtracking can still be the intended answer."

**Q: "Space complexity — why does recursion use O(h) not O(n)?"**
A: "Each stack frame holds a constant amount, but only the active call chain exists at once. That's the tree depth h (worst case n for a skew tree). Iterative versions drop it to O(1)."

</details>