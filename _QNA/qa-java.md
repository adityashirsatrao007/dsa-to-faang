<details>
<summary><b>The interviewer will ask Java-specific questions during coding rounds</b></summary>

**Q: "What Java collections do you reach for and why?"**
A: "HashMap for store-what-you've-seen (O(1) get/put), HashSet for membership, Deque<ArrayDeque> for both stack and queue (prefer over java.util.Stack — it's thread-safe-synchronized and legacy), PriorityQueue as the heap (min-heap by default). Naming ArrayDeque-over-Stack unprompted is a great signal."

**Q: "HashMap vs ConcurrentHashMap — when would concurrency matter?"**
A: "HashMap is not thread-safe. ConcurrentHashMap has finer-grained locks and lock-free reads — for multi-threaded access. In interviews, mention 'if this ran in parallel I'd use ConcurrentHashMap; for these constraints HashMap suffices.' Amazon especially likes the scale-probing answer."

**Q: "Why is StringBuilder faster than string + string?"**
A: "Strings are immutable: each '+' allocates a fresh char[] and copies both operands — repeated + is O(n²). StringBuilder mutates an internal buffer — appends are amortized O(1). In any loop building a string, swap + for StringBuilder before writing anything."

**Q: "What is autoboxing and when does it bite?"**
A: "Java wraps primitives into their wrapper objects automatically (int → Integer). It bites: in Collections (which need objects), in generics like PriorityQueue<Integer> (heap-allocated objects, cache-hostile vs int[]), and in loops that unbox repeatedly. If the interviewer says 'memory-sensitive', reach for int[] over Integer[]."

**Q: "How do NULLs behave in the collections you used?"**
A: "HashMap and HashSet allow one null key / null elements; PriorityQueue and Deque(ArrayDeque) do NOT allow null (null is used as a sentinel for empty). Saying 'I won't feed nulls here, so that's fine' pre-empts a classic trap."

**Q: "How do you make your method generic-safe / avoid raw types?"**
A: "Always parameterize: List<String>, Map<Integer, Boolean>. Raw types compile but lose type safety — the compiler's unchecked warning is the clue. Also know wildcards: List<? extends Fruuuit> for reading, List<? super Apple> for writing (PECS). Showing PECS mastery is a senior-volunteer flex."

**Q: "What about stack overflow with deep recursion in Java?"**
A: "Default thread stack is ~512KB-1MB; recursion at ~10k+ depth can overflow regardless of correctness. Mentioning 'I'd switch to an iterative form with an explicit stack for very deep trees' signals production experience — and that you know Java has no automatic tail-call optimization."

</details>