<details>
<summary><b>The interviewer will ask about Heaps & Priority Queues</b></summary>

**Q: "Why is a heap 'the k-th element structure'?"**
A: "A Min-Heap always exposes its SMALLEST element at the top in O(1), and insert/remove are O(log n). For 'k-th largest', keep a MIN-heap of size k: each new element either belongs in the top-k (push, evict the smallest if size > k) or doesn't. The heap top after the scan IS the k-th largest — and you only paid O(log k) per element instead of a full sort."

**Q: "Java PriorityQueue — min-heap or max-heap?"**
A: "MIN-heap by default (smallest polled first). For a max-heap use `new PriorityQueue<>(Comparator.reverseOrder())`. Know this cold — using the wrong order is a silent bug."

**Q: "Heap vs sort vs quickselect for k-th largest?"**
A: "Sort: O(n log n) always. Heap of size k: O(n log k) — good when k is small or data streams. Quickselect: O(n) average — best when k is large relative to n. An interviewer asking this wants you to weigh k against n."

**Q: "Find the median of a data stream — how?"**
A: "Two heaps: a MAX-heap for the lower half, a MIN-heap for the upper half, keeping sizes within 1. The median is the top of the larger heap (odd count) or the average of both tops (even). Insert = O(log n), median = O(1)."

**Q: "Top K frequent elements — the two-step pattern?"**
A: "(1) HashMap<Integer,Integer> frequency, (2) keep a MIN-heap of size k sorted by frequency, or use bucket sort on counts. The 'count with a map, extract top-k with a heap' combo is one of the most repeatable patterns in coding interviews."

**Q: "What are heaps bad at?"**
A: "Finding arbitrary elements (O(n) — no index), ordering (O(n) traversal isn't sorted), and 'k-th smallest' is fine but quickselect beats it for big k. Also heaps don't support efficient 'decrease-key' in Java's PriorityQueue — mention that if probing Dijkstra."

</details>