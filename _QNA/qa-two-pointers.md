<details>
<summary><b>The interviewer will ask about Two Pointers — pairing & searching in sorted space</b></summary>

**Q: "Why do two pointers give O(n) for pair-sum problems?"**
A: "In a SORTED array, if left+right < target the only way to grow the sum is to move left up (everything below left plus this right is too small); if > target, move right down. Each pointer moves n times total → O(n), and the correctness comes from never needing to re-examine a rejected direction."

**Q: "When do you use two pointers vs a hash map?"**
A: "Two pointers exploits SORTEDNESS and needs O(1) space; hash map trades space for generality (works unsorted). If the input is sorted — or you're allowed to sort it — two pointers is the elegant answer. If it must stay unsorted and space is fine — hash map."

**Q: "Container With Most Water — why move the shorter side?"**
A: "Area = min(hL, hR) · (distance). If you move the taller side, the width shrinks and the min-height can only shrink or stay → area can never improve. Moving the shorter side at least gives the height a chance to grow. That monotonic-trap reasoning is the proof to state."

**Q: "Three Sum — how do you handle duplicates?"**
A: "Sort, fix one index, run two pointers on the rest, then SKIP consecutive equal values after each move — both the fixed index and the two pointers — so identical triplets aren't emitted twice. Sorting + skipping is the whole 'no duplicates' story."

**Q: "Can I use two pointers if the array is NOT sorted?"**
A: "Not for pair-sum in one pass — the direction argument requires order. Either sort first (O(n log n), fine if no index-purity requirement) or fall back to a hash map. Know which problems REQUIRE original indices (Two Sum I) — sorting breaks that."

**Q: "What are the same-direction two-pointer problems?"**
A: "Remove Duplicates In Place, or any 'written index' compaction where both pointers move left→right and the writer trails the reader. Same-direction = subarray/compaction; opposite-direction = sum/pair comparisons."

</details>