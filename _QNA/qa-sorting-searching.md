<details>
<summary><b>The interviewer will ask about Sorting & Searching — the big six</b></summary>

**Q: "Walk me through merge sort and its stable O(n log n)."**
A: "Divide until 1-element runs; merge two sorted runs with a temp buffer in O(n) per level; there are log n levels; n·log n total. It's STABLE (equal keys keep original order) because the left run's equal element is emitted first. Worst case is still O(n log n) — that's its guarantee over quicksort."

**Q: "Quicksort — why is worst case O(n²) but average O(n log n)?"**
A: "If the pivot is always the min/max (already-sorted input + naive pivot), partitions are 1 and n-1 → n levels → O(n²). With a random (or median-of-three) pivot the expected split is balanced → O(n log n) average. 'Why not quicksort in Java?' → because worst case, that's why Java uses a tuned dual-pivot + Timsort hybrids."

**Q: "Java's Arrays.sort — what algorithm does it use and why that hybrid?"**
A: "Primitives → Dual-Pivot Quicksort (may use insertion for tiny ranges). Objects → TimSort (merge + insertion hybrid) because it's STABLE and near O(n) on nearly-sorted input — important since sorting objects with equal keys must preserve order. Knowing this shows real Java depth."

**Q: "Counting sort — when does O(n) become possible?"**
A: "When values are SMALL-RANGE non-negative INTEGERs. Count frequencies into a k-sized array, then write values back in order → O(n + k), beating comparison sorts' Ω(n log n) floor. k ≤ O(n) is the sweet spot, else the count array itself dwarfs the input."

**Q: "When is linear search right instead of binary?"**
A: "When the data is unsorted, tiny (n small — constant overhead beats log), or accessed once. Binary search requires sortability and pays O(n log n) to sort first, so one-off lookups on small unsorted data favor scan. But on repeated lookups, sort once + binary search each time wins."

**Q: "The Ω(n log n) lower bound — what's the argument?"**
A: "A comparison sort is a binary decision tree; n! possible orderings need log₂(n!) ≈ n log n leaves/decisions. Non-comparison sorts (counting, radix, bucket) escape it by exploiting value structure instead of comparisons — that's the 'why can counting sort be O(n)' summary."

</details>