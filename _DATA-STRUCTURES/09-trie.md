# 09 · Trie (Prefix Tree) — prefix matching in O(length)

> Tries are niche but appear at Google/Microsoft once you hit enough problems. They make **prefix queries** O(L) instead of scanning every word. Autocomplete, spell-check, word-search games, IP routing.

---

## 1. INTUITION — what problem does a trie solve?

You have n words, each length L. "How many words start with a prefix P?"

- Brute: scan all n words checking each prefix → **O(n × L)**.
- Trie: walk the prefix path once → **O(L)**.

Cost: **space** — one node per character in the union of words (worst O(total chars)).

```
            (root)
         /   |   \
        a    b    c
       /     |     \
      p      a      a
      |      |      |
      p      t     t
      |      |      |
      le*   ter*   (cp) → "cat" ends here (leaf marks a word end)
"apple"*  "batter"*
```

Each node = one character + children map + `is_word` flag (and optionally a count).

---

## 2. The three core ops (complexity derived)

| Op | Complexity | Derivation |
|----|-----------|-----------|
| insert(word) | O(L) | traverse/create L nodes |
| search(word) | O(L) | walk L nodes, end at word marker |
| startsWith(prefix) | O(L) | walk L nodes; existence of path |
| space | O(total chars) | each distinct char position = node |

**Implementation (the classic):**
```python
class Trie:
    def __init__(self):
        self.child = {}
        self.end = False
    def insert(self, w):
        node = self
        for ch in w:
            node = node.child.setdefault(ch, Trie())
        node.end = True
    def search(self, w):
        node = self._walk(w)
        return node is not None and node.end
    def startsWith(self, p):
        return self._walk(p) is not None
    def _walk(self, s):
        node = self
        for ch in s:
            if ch not in node.child: return None
            node = node.child[ch]
        return node
```
Dry run `insert("cat")`: root→c(new)→a(new)→t(new,end). `insert("car")`: root→c(exists)→a(exists)→r(new,end). Stored: `{c:{a:{t:end, r:end}}}`.

**Time:** O(L) per op; building trie of n words = O(total chars). **Space:** O(total distinct chars across nodes).

---

## 3. WHEN vs alternatives

| Need | Trie | Alternative |
|------|------|-------------|
| Prefix has/query | trie O(L) | hash set can't do prefixes |
| All words with prefix | trie DFS from node | sort + binary search lower_bound |
| Anagrams/word count | hash map (easier) | trie for autocomplete |
| Levenshtein/is an edit away | trie + DFS | DP on each word (O(n·L·L)) |
| Word search on board | **trie + backtracking** = Word Search II | check each word separately (slow) |

**The Word Search II pattern (the classic trie interview):** build trie of dictionary words, then DFS the board; at each cell walk the trie. When a word-end node is reached, add to result. Trie prunes dead branches from the search — that's the payoff.

---

## 4. 0 → OPTIMAL: "Auto-complete / K words with prefix"

Thinking ladder:
1. **v0 Linear:** for each word, check `word.startswith(prefix)` → O(n·L), and sort results.
2. **v1 Trie + DFS collect:** walk to prefix node O(L), then DFS collect all word-end descendants, sort by count. O(L + |results| · L).
3. **v2 Trie collecting during insert** — store ranked top-k at each node (heavy)… usually overkill; mention the trade: *"I can store the top answers in each node but that multiplies insert cost; better to collect on demand."*

**Interview answer to give:** *"Insert all words in a trie, O(total chars). To autocomplete, walk the prefix O(L), then DFS the subtree to gather words O(k·L) where k is the number of matches. Total O(L + k·L), much better than re-scanning n words."*

---

## 5. Interview talk-track

> "I'll use a trie because we need shared-prefix queries, not exact lookups. Insert is O(word length) per word. A prefix query walks to the node for the prefix in O(prefix length), then a DFS gathers all completions. Space is the total characters across all words, shared where prefixes overlap."

---

**Next:** [`10-union-find.md`](10-union-find.md)