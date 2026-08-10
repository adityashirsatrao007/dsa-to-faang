<details>
<summary><b>The interviewer will ask about Sliding Window — contiguous subarrays in O(n)</b></summary>

**Q: "Why is the sliding window O(n) when there's a while-loop inside a for-loop?"**
A: "Because `left` only ever moves FORWARD — each element is added once (right passes it) and removed at most once (left passes it). Total work ≤ 2n, not n². This amortized answer is the number-one thing interviewers probe on this pattern."

**Q: "When do you know sliding window applies?"**
A: "Contiguous range + a window property to satisfy (sum, distinct chars, 'at most K'). Trigger words: subarray, substring, contiguous segment. The moment you hear 'contiguous subarray matching a condition' you should be thinking window."

**Q: "Fixed window vs variable window?"**
A: "Fixed: constant size K — sliding sum/average, just add right, subtract left. Variable: any size satisfying a condition — grow right while valid, shrink left while invalid. 'Longest substring without repeating chars' is variable; 'max sum of K-size subarray' is fixed."

**Q: "Why does the window only shrink from the LEFT?"**
A: "Because the window is an interval [left, right] — to remove any element while keeping contiguity you can only drop the leftmost (or the right, right before extending). The 'shrink left' step is what restores validity without disturbing the right edge."

**Q: "What's the trick for 'at most K characters/transforms' + longest?"**
A: "The window is valid if the number of *different* characters (or mismatches) ≤ K. On adding right, if the distinct-count exceeds K, move left forward, decrementing counts, until valid again. The invariant 'valid window' plus 'longest' is the classic pair."

**Q: "Why does Kadane (max subarray) feel like a sliding window but isn't?"**
A: "Kadane drops the left pointer entirely — it restarts the window at the current position when the running sum goes negative, effectively 'if bestEnd + v < v, start fresh'. Slightly different shape, same O(n) amortized spirit."

</details>