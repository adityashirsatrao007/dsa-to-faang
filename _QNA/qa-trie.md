<details>
<summary><b>The interviewer will ask about Tries — prefix matching in O(length)</b></summary>

**Q: "What problem does a trie solve that a hash map doesn't?"**
A: "Prefix queries. A HashMap can answer 'is 'cat' present?' in O(1), but 'find all words STARTING with 'ca'' requires scanning every key. A trie answers prefix questions in O(L) — the length of the prefix — because each level matches one character along a shared path."

**Q: "Walk through the three operations and their complexity."**
A: "Insert, search, and startsWith all walk the char-by-char path: O(L) time each, L = word length. Space is O(number of nodes × alphabet) — the price of sharing prefixes. Search-exact and search-prefix differ only in a terminal flag check."

**Q: "How would you implement word autocomplete?"**
A: "Walk the trie to the prefix node, then DFS from there collecting all terminal descendants, ranking by frequency (each node can store a count). The autocomplete cost is O(prefix) + results — no re-scanning the dictionary."

**Q: "Trie vs HashMap of prefixes?"**
A: "A HashMap of every prefix is technically possible but bloats memory (every word adds L prefixes). A trie shares prefixes structurally — space-efficient AND naturally ordered. Most interviewers want the trie because it shows structure-awareness."

**Q: "When would you NOT use a trie?"**
A: "For exact single-word lookups — a HashMap is O(1) and simpler. For tiny dictionaries — overkill. Tries shine specifically when prefix behavior (autocomplete, spell checks, word-search-in-grid) is the question."

</details>