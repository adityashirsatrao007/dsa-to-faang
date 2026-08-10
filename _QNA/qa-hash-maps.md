<details>
<summary><b>The interviewer will ask about Hash Maps & Sets — the #1 interview weapon</b></summary>

**Q: "Why is HashMap.get O(1) — how does hashing work?"**
A: "Your key's hashCode() maps to a bucket. If collisions are rare, you jump straight to the bucket — no scanning. Worst case (all keys collide) degrades to O(n), but a good hash function spreads entries, so it's O(1) amortized."

**Q: "HashMap vs TreeMap vs LinkedHashMap — when is each right?"**
A: "HashMap: fastest, no order. TreeMap: keys *sorted* (Red-Black tree), O(log n) ops — for range queries. LinkedHashMap: *insertion order* preserved — for LRU cache. Say this with use cases; it shows Java fluency."

**Q: "HashSet vs HashMap — what's the difference?"**
A: "HashSet stores only keys (backed by a HashMap with a dummy value) — for membership. HashMap stores key→value pairs. Decide: do you need just 'have I seen X?' or 'what value maps to X?'"

**Q: "How do you make a class usable as a HashMap key?"**
A: "Override equals() AND hashCode() consistently — equal objects MUST have equal hash codes, or lookups break. In interviews, prefer immutable keys (Integer, String) and avoid this trap entirely."

**Q: "When would a hash map NOT be the right answer?"**
A: "When you also need order (use a sorted structure or array), when keys are a tiny known set (int[26] beats HashMap), or when memory is extremely tight. Also beware: hash maps blow up space — for a sorted array, two pointers give the same time with O(1) space."

**Q: "Palindrome permutation — 'can these characters form a palindrome?'"**
A: "Count frequencies. A palindrome allows at most ONE character with an odd count. If the odd-count total ≤ 1, it's a permutation of a palindrome. Pure frequency reasoning — a favourite warm-up."

</details>