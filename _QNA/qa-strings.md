<details>
<summary><b>The interviewer will ask about Strings — the immutability trap & character tricks</b></summary>

**Q: "Strings are immutable in Java — what does that mean for performance?"**
A: "Every + or substring creates a NEW String object (copy). Concatenating n times in a loop is O(n²) total work. Use StringBuilder — it's a mutable buffer with O(1) average append. This is a top-3 Java interview question."

**Q: "How do you count character frequencies efficiently?"**
A: "An int[26] (for lowercase letters) or int[128] (ASCII) — O(1) space constant, O(n) time. No HashMap needed for small alphabets, and it's faster. `freq[s.charAt(i) - 'a']++`. This is the single most-used string trick."

**Q: "How do you check if two strings are anagrams without sorting?"**
A: "Count frequencies into an int[26]; increment for s, decrement for t; all must be 0. O(n) time, O(1) space (constant alphabet) — better than sort's O(n log n)."

**Q: "What's the difference between ==, .equals, and .compareTo on Strings?"**
A: "`==` compares object references, not content — a classic bug. `.equals()` compares content. `.compareTo()` gives a lexicographic ordering (negative/zero/positive). Never use `==` for string content."

**Q: "Why is a given string anagram group easy with a HashMap?"**
A: "Because anagrams share a *canonical key*. Sort each string ('eat' → 'aet') OR count chars into an int[26] and use that array as the key (as a List). Group by key into a map of lists. That's group-anagrams — the canonical hash-map-on-a-key problem."

**Q: "Longest palindromic substring — what's the intuitive approach?"**
A: "Expand around center: every palindrome has a center (single char or pair); expand outward while characters match. O(n²) time, O(1) space — and it's easier to explain and dry-run than the O(n) Manacher's algorithm, which interviewers rarely require."

</details>