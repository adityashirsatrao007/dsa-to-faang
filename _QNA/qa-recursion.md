<details>
<summary><b>The interviewer will ask about Recursion — the gateway skill</b></summary>

**Q: "Walk me through your recursion — what's the base case and why is it correct?"**
A: "The base case is the smallest input that returns directly without recursing. I trust the recursive call to return the correct answer for a *smaller* input, then combine it for the current input. For factorial: base = 1, recursive = n·fact(n-1)."

**Q: "What happens if there's no base case?"**
A: "Infinite recursion — the call stack grows until StackOverflowError. In production Java that's a crash; in an interview it signals you skipped the most important part."

**Q: "Draw the recursion tree for fib(4)."**
A: "If you can draw it, you can explain memoization: fib(4) calls fib(3) and fib(2); fib(3) calls fib(2) and fib(1)... The *same* fib(2) appears multiple times → that duplication is O(2^n). Caching each result turns it into O(n)."

**Q: "Iteration or recursion for a tree problem?"**
A: "Recursion mirrors the tree's structure (subtrees are just smaller trees), so it's more readable and maps to the problem. Use iteration only when stack depth is a real risk (very deep trees) or you're asked for an iterative version."

**Q: "Tail recursion — what is it and does Java optimize it?"**
A: "When the recursive call is the *last* operation and nothing needs the returned value, the frame could be reused. Java does NOT do tail-call optimization by default, so deep tail recursion still risks a stack overflow — prefer an explicit loop there."

**Q: "How much stack space does recursion use?"**
A: "O(depth). Depth is the longest call chain (tree height, or n for successive halving in loops). That's why depth-limited recursion is fine but n-deep recursion on n=1e6 is not."

</details>