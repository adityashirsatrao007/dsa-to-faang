# 02 · Strings — char-level mechanics that win rounds

> Strings are arrays in disguise, with three twists: characters, dictionary-based pattern matching, and the **immutability cost** (concat = copy!). Every FAANG cycle has at least one string problem — often with hidden amortization traps.

---

## 1. INTUITION — the three real differences from arrays

1. **Each element is a char** (so 26 lowercase / 256 ASCII / Unicode — decide with the interviewer).
2. **Strings are immutable in Java/Python** — modifying = building a new string. `s + ch` in a loop is **O(n²)**. *This is the #1 string bug.* Use StringBuilder/`list(str)`.
3. **Substring = copy** — `s.subString(i, j)` copies `j-i` chars → O(length). So repeated substring extraction can silently inflate complexity.

**The three string superpowers used in interviews:**
- Char frequency counting with an **array of size 26** (is it an anagram?)
- Sliding window over characters (longest substring with property)
- String building / toggling / run-length compression

---

## 2. THE CHAR-COUNTING ARRAY (most-used trick)

```python
def isAnagram(s, t):
    if len(s) != len(t): return False
    cnt = [0]*26
    for c in s: cnt[ord(c) - ord('a')] += 1
    for c in t:
        cnt[ord(c) - ord('a')] -= 1
        if cnt[ord(c) - ord('a')] < 0: return False
    return True
```
- O(n) time, **O(1)** space (the array is fixed at 26 → constant). *Say it: "O(1) space because 26 is a constant no matter how long s is."*

**Signal words:** "anagram", "same characters", "frequency", "permutation of", "can be same letter counts".

---

## 3. String algorithm families (with complexity derivations)

| Family | Question signal | Go-to | Complexity |
|--------|-----------------|-------|-----------|
| **Palindromes** | "palindrome", "palindromic substring" | Two pointers expand outward / DP | O(n) / O(n²) |
| **Anagrams/permutations** | "anagram", "permutation in" | freq array + sliding window | O(n), O(1) |
| **Longest substring w/o repeats** | "without repeating chars" | sliding window + last-seen map | O(n) |
| **Subsequence (order, gaps ok)** | "subsequence", LCS | DP | O(n·m) |
| **Substring (contiguous)** | "substring in" | window / string algorithms | varies |
| **Pattern/prefix matching** | "startsWith", "word break" | Trie | O(len) |
| **Compression/encoding** | "compress", "encode", "run-length" | single pass | O(n) |
| **Edit distance** | "min edits", "one edit away" | DP | O(n·m) |

---

## 4. 0 → OPTIMAL: "Longest Substring Without Repeating Characters"

**Problem:** longest substring with all unique chars.

**v0 Brute:** try all substrings, check uniqueness with a set. `n² substrings × O(n) check` → **O(n³)**. *Derivation: triple work — positions i, j, and scanning — so n³.*

**v1 Better (still O(n²)):** for each start i, extend j while no repeat, tracking max. Still quadratic.

**v2 Optimal — sliding window + last-seen:**
```python
def lengthOfLongestSubstring(s):
    seen = {}              # char -> its last index
    left = 0
    ans = 0
    for right, ch in enumerate(s):
        if ch in seen and seen[ch] >= left:
            left = seen[ch] + 1        # jump window past the repeat
        seen[ch] = right
        ans = max(ans, right - left + 1)
    return ans
```
**Why correct:** window `s[left..right]` always unique; when `ch` repeats inside the window, shift `left` just past its old occurrence so uniqueness is restored.

**Dry run** `"abcabcbb"`:

| right | ch | seen before + within window? | left | window | ans |
|-------|----|------------------------------|------|--------|-----|
| 0 | a | no | 0 | a | 1 |
| 1 | b | no | 0 | ab | 2 |
| 2 | c | no | 0 | abc | 3 |
| 3 | a | yes @0 ≥ left(0) → left=1 | 1 | bca | 3 |
| 4 | b | yes @1 ≥ left(1) → left=2 | 2 | cab | 3 |
| 5 | c | yes @2 ≥ left(2) → left=3 | 3 | abc | 3 |
| 6 | b | yes @4 ≥ left(3) → left=5 | 5 | b | 3 |
| 7 | b | yes @6 ≥ left(5) → left=7 | 7 | b | 3 |

Answer **3** ("abc"). **Time O(n)**, space O(min(n, alphabet)).

---

## 5. The immutable-string trap (you WILL be asked)

> "Why is building a string with `+` in a loop slow?"
> *"In Java/Python strings are immutable; every `+` allocates a new string copying the whole previous content. Doing that n times is 1+2+⋯+n = O(n²) total. StringBuilder amortizes by using a mutable buffer — O(n)."*

**Classic follow-up:** "Implement it in place (on a char array)" — that's why interviewers give you `char[]` or ask "can you avoid the copy?"

---

## 6. String problems from the bank (signal → approach table)

| Problem | Signal | Approach |
|---------|--------|----------|
| Valid Palindrome | "alphanumeric, ignore case" | two pointers, skip non-alnum |
| Reverse String | "in-place" | swap with two pointers |
| Longest Palindromic Substring | "palindromic substring" | expand center (O(n²), O(1)) |
| Group Anagrams | "anagram groups" | sort each word → key |
| Longest Common Prefix | "common prefix" | vertical scan / binary search |
| Valid Parentheses | "brackets" | stack (see stack module) |
| Decode String | "n[string]" | stack (build nested) |
| Implement strStr / indexOf | "find needle" | KMP O(n+m) (rarely required; sliding ok) |

---

## 7. Interview talk-track (string question)

> "I'll treat it as an array of characters and use a sliding window. The window invariant is 'all chars unique.' When right meets a repeated char, I shrink from the left. Time is O(n) — right advances n and left advances at most n. Space O(k) where k is the number of distinct characters, effectively constant for lowercase. Dry run: 'abcabcbb' — at index 3 we get 'a' again, so I jump left from 0 to 1 ..."

---

**Practice:** question bank strings section · **Next:** [`03-hash-maps.md`](03-hash-maps.md)