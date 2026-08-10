<details>
<summary><b>The interviewer will ask about Stacks & Queues + Monotonic Stack</b></summary>

**Q: "When is a stack the right data structure?"**
A: "LIFO — whenever the thing to resolve is the MOST-RECENT pending item: matching parentheses, undo, function calls, 'next greater/smaller' (a recent element blocks/matches a closer one). A queue (FIFO) is for processing in arrival order: BFS, task scheduling, sliding buffers."

**Q: "What is a monotonic stack and when do you use it?"**
A: "A stack whose elements are kept in sorted order (ascending or descending). It answers 'the NEXT greater/smaller element for each index' in O(n): when a new element breaks the order, it *resolves* everything on top. 'Next Greater Element', 'Daily Temperatures', 'Largest Rectangle in Histogram'."

**Q: "Why is the monotonic stack O(n) even though it looks nested?"**
A: "Every element is pushed once and popped at most once. The while-loop's total work across the ENTIRE run is O(n) — not O(n) per element. This amortized argument is exactly what interviewers probe."

**Q: "Min Stack — how do you support getMin in O(1) alongside push/pop?"**
A: "Keep a SECOND stack tracking the current minimum: on push, push min(v, current top). Then getMin() is simply peek on the min stack — O(1), no scanning. This 'track an extra state in parallel' trick generalizes."

**Q: "Implement a Queue using two stacks?"**
A: "Keep one stack for pushes. On pop/peek, if the second stack is empty, pour ALL of the first into it (reversing order) — now the top is the front. Each element is moved at most once, so amortized O(1)."

**Q: "Why is 'balanced parentheses' a stack problem and not a counter?"**
A: "A single counter can't remember *which kind* of bracket is pending — nesting needs the order. The stack stores the expected closers, so a reaching character can be compared against the most recent expectation in O(1)."

</details>