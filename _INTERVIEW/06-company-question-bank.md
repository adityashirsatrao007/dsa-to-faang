# 06 · Company Question Bank — 100+ tagged, with approaches & dry-run hints

> Organized by **company** and internally by **pattern**. Each entry has: the classic problem, the pattern that solves it, and the "aha" that unlocks it. Use with the pattern map (`_THINKING/02`) and solve each one with full S.H.A.R.P. + a trace.

**Legend:** `[E]` Easy `[M]` Medium `[H]` Hard. Suggested order: finish one company column, then next. Frequencies reflect community-reported data (2024-2026).

---

## 1. GOOGLE ❤ Graphs & tricky optimizations

| # | Problem | Pattern | Aha |
|---|---------|---------|-----|
| 1 | `[M]` Number of Islands | Graph DFS/BFS on grid | sink the island with '0' |
| 2 | `[M]` Course Schedule (cycle detect) | Topo sort / Kahn | in-degree queue; count<V ⇒ cycle |
| 3 | `[M]` Course Schedule II | Topo order | same + return order |
| 4 | `[M]` Clone Graph | Graph DFS/BFS + map | map original→clone before visiting |
| 5 | `[H]` Alien Dictionary | Topo sort | infer edges from adjacent words |
| 6 | `[M]` Pacific Atlantic Water Flow | Reverse BFS from edges | start floods from ocean borders |
| 7 | `[M]` Minesweeper | BFS/DFS reveal | simulation + neighbor mine count |
| 8 | `[H]` Word Ladder (II 求 all paths) | BFS layers + backtrack | build adjacency then shortest paths |
| 9 | `[M]` Max Area of Island | DFS + area counter | recursive flood fills count |
| 10 | `[M]` Network Delay (dijkstra) | Dijkstra | min-max over dist[] |
| 11 | `[M]` Cheapest Flights with K stops | BFS on (node, k) / Bellman | level-limited relaxation |
| 12 | `[M]` Longest Increasing Path in a Matrix | DFS memo | neighbors +1 if increasing |
| 13 | `[M]` Validate Binary Search Tree | bounds recursion | (lo,hi) not just parent |
| 14 | `[M]` Lowest Common Ancestor (binary) | recursive DFS | both children non-null ⇒ this node |
| 15 | `[M]` Serialize/Deserialize Tree | preorder + null markers | rebuild with a queue |
| 16 | `[M]` Max Points on a Line (hard) | hash of slopes | gcd-normalize slope |
| 17 | `[M]` Find Peak Element | binary search | compare mid to mid+1 |
| 18 | `[M]` Search in Rotated Sorted Array | binary search shapes | find sorted half |
| 19 | `[M]` Kth Smallest Element in a Sorted Matrix | heap / binsearch on value | count ≤ mid per row |
| 20 | `[H]` Median of Two Sorted Arrays | binary search on partition | cut in both arrays; O(log min) |
| 21 | `[H]` Trapping Rain Water | two pointers / stack | water = min(maxL,maxR) - h |
| 22 | `[H]` Edit Distance | DP 2D | insert/delete/replace |

---

## 2. AMAZON ❤ Trees + follow-ups

| # | Problem | Pattern | Aha |
|---|---------|---------|-----|
| 1 | `[E]` Invert Binary Tree | recursive swap | trivial but asked a lot |
| 2 | `[E]` Maximum Depth of Tree | DFS height | 1+max(depth L/R) |
| 3 | `[E]` Symmetric Tree | recursive mirror | compare L.L vs R.R, L.R vs R.L |
| 4 | `[M]` Binary Tree Zigzag Level Order | BFS + reverse flag | reverse odd levels |
| 5 | `[M]` Level Order Traversal | BFS with queue per level | capture len(q) per level |
| 6 | `[M]` Lowest Common Ancestor (BST) | BST find | first split point |
| 7 | `[M]` Path Sum II (all paths = target) | DFS + backtrack | carry cur sum + path copy |
| 8 | `[M]` Diameter of Binary Tree | post-order | max L+R depth at any node |
| 9 | `[M]` Validate BST (bounds) | bounds recursion | lo<node<hi |
| 10 | `[M]` Flatten Binary Tree to Linked List | reverse preorder / morris | process right-first |
| 11 | `[H]` Binary Tree Maximum Path Sum | post-order neg-safe | max(0, child) |
| 12 | `[E]` Two Sum | hash map | store visited value→index |
| 13 | `[M]` 3 Sum | sort + two pointers | skip duplicates |
| 14 | `[M]` Container With Most Water | two pointers | discard shorter side |
| 15 | `[M]` Trapping Rain Water | two pointers / stack | water = min(maxL, maxR) - h |
| 16 | `[M]` Longest Substring Without Repeating | sliding window | last-seen map + left jump |
| 17 | `[M]` Minimum Window Substring | sliding window | required count + shrink |
| 18 | `[M]` Best Time to Buy/Sell Stock | running min | max profit track |
| 19 | `[M]` Product of Array Except Self | prefix×suffix two passes | two-pass + answer reuse |
| 20 | `[M]` Group Anagrams | hash key = sorted | canonical key |
| 21 | `[M]` Top K Frequent | count dict + heap | min-heap keeps top K |
| 22 | `[M]` Meeting Rooms II | sort + min-heap | heap of end-times |
| 23 | `[M]` Merge Intervals | sort + merge | compare next.start ≤ cur.end |
| 24 | `[M]` Number of Provinces | union-find | union on edges |
| 25 | `[M]` Accounts Merge | union-find emails | union accounts sharing email |
| 26 | `[M]` Find All Anagrams in a String | sliding-window freq | array[26] counts equal |

---

## 3. META ❤ Speed: arrays/strings/windows

| # | Problem | Pattern | Aha |
|---|---------|---------|-----|
| 1 | `[E]` Valid Palindrome | two pointers | skip non-alphanumeric |
| 2 | `[E]` Merge Sorted Array | reverse merge | fill from back |
| 3 | `[E]` Move Zeroes | two pointers overwrite | write-pointer w |
| 4 | `[E]` Best Time to Buy/Sell Stock II | greedy | sum positive diffs |
| 5 | `[M]` Subarray Sum Equals K | prefix-sum + map | map of prefix counts |
| 6 | `[M]` Longest Palindromic Substring | expand around center | 2n centers |
| 7 | `[M]` Longest Common Prefix | vertical scan | stop on divergence |
| 8 | `[M]` String to Integer (atoi) | state machine | sign/space/digit handling |
| 9 | `[M]` 3 Sum Closest | sort + two pointers | track closest |
| 10 | `[M]` Decode String (3[a2[c]]) | stack | push (count,string) |
| 11 | `[M]` Valid Parentheses | stack | closing matches top |
| 12 | `[M]` Simplify Path | stack + split | resolve '..' |
| 13 | `[E]` Isomorphic Strings | two dict maps | bijection s→t, t→s |
| 14 | `[E]` Kth Largest (heap or quickselect) | heap / quickselect | order statistics |
| 15 | `[M]` Minimum Remove to Make Valid Parens | stack of indices | remove unmatched |
| 16 | `[M]` Product of Array Except Self (revisit) | two passes | O(1) extra space |
| 17 | `[M]` Container With Most Water (revisit timed) | two pointers | speed drill |
| 18 | `[M]` Top K Frequent Elements (revisit timed) | heap | speed drill |
| 19 | `[H]` Basic Calculator II | stack with sign | op precedence via sign |
| 20 | `[H]` Median of Two Sorted Arrays (revisit) | binsearch partition | O(log min) |
| 21 | `[E]` Excel Sheet Column Title/Number | base-26 math | 1-indexed → (c-'A')+1 |
| 22 | `[M]` Word Break | DP (1D) | dp[i] reachable prefixes |
| 23 | `[M]` Valid Palindrome II | two pointers + skip once | allow one skip branch |
| 24 | `[M]` Vertical Order Traversal | BFS + col + sort | (col,row,val) tuples |

---

## 4. MICROSOFT ❤ DP + hindsight questions

| # | Problem | Pattern | Aha |
|---|---------|---------|-----|
| 1 | `[E]` Climbing Stairs | DP 1D → O(1) | just fib |
| 2 | `[M]` House Robber | DP decision | max(rob, skip) |
| 3 | `[M]` Coin Change | DP min coins | dp[a] = 1+min dp[a-c] |
| 4 | `[M]` Coin Change II | DP ways | ways accumulation |
| 5 | `[M]` Decode Ways | DP (take 1/2 digits) | ifs for '1','2','*' variants |
| 6 | `[M]` Longest Palindromic Substring | DP / expand-center | expand is O(n²) O(1) |
| 7 | `[M]` Longest Increasing Subsequence | DP O(n²) → patience O(n log n) | tails + bisect |
| 8 | `[M]` Longest Common Subsequence | 2D DP | match / skip diagonal |
| 9 | `[H]` Edit Distance | 2D DP | insert/delete/replace |
| 10 | `[M]` Maximum Subarray (Kadane) | DP | cur=max(x,cur+x) |
| 11 | `[M]` Word Break / Word Break II | DP + trie | prefix reachability |
| 12 | `[M]` Jump Game I/II | greedy / DP reach | farthest coverage |
| 13 | `[M]` Unique Paths (grid) | 2D DP | dp[i][j]=dp[i-1][j]+dp[i][j-1] |
| 14 | `[M]` Unique Paths II (obstacles) | 2D DP + skip | zero blocked cells |
| 15 | `[M]` Perfect Squares | DP | dp[i]=min dp[i-k²]+1 |
| 16 | `[M]` Partition Equal Subset Sum | subset-sum knapsack | sum/2 target boolean |
| 17 | `[H]` Minimum Path Sum | 2D DP | min(top,left)+cell |
| 18 | `[M]` Rotting Oranges (BFS ok) | BFS multi-source | count fresh at end |
| 19 | `[E]` Reverse Integer | math | overflow guard |
| 20 | `[E]` Add Binary | string math | carry logic |
| 21 | `[H]` Burst Balloons | interval DP (advanced) | dp[i][j] with last balloon |
| 22 | `[M]` Longest String Chain | sort + DP | dp[w] after sorting by len |

---

## 5. APPLE + OTHERS (Uber, Bloomberg, Atlassian, Adobe)

| # | Company | Problem | Pattern | Aha |
|---|---------|---------|---------|-----|
| 1 | Apple | `[M]` LRU Cache | map + doubly-linked list | move-to-head on get |
| 2 | Apple | `[M]` Merge Two Sorted Lists | two pointers | dummy head |
| 3 | Apple | `[E]` Reverse Linked List | iterative/recursive | save next first |
| 4 | Apple | `[M]` Add Two Numbers (LL) | LL + carry | sum + carry loop |
| 5 | Apple | `[M]` Copy List with Random Pointer | interleave | A→A'→B→B' links |
| 6 | Apple | `[E]` First Unique Character | char count array | two passes |
| 7 | Apple | `[M]` Design Add & Search Words (trie) | trie + DFS | wildcard '.' branching |
| 8 | Apple | `[E]` Palindrome Number | reverse half | compare reversed half |
| 9 | Apple | `[M]` H-Index / H-Index II | sort / binary search | citations ≥ i |
| 10 | Apple | `[M]` Maximum Profit in Job Scheduling | DP + binsearch | sort by end, find prev |
| 9 | Uber | `[M]` Word Ladder | BFS | shortest transform |
| 10 | Uber | `[M]` Course Schedule II | topo | ordering |
| 11 | Uber | `[M]` 4Sum | sort + two pointers | skip dups, early break |
| 12 | Uber | `[M]` Time Based Key-Value (map + binsearch) | sorted map | binary search on values |
| 13 | Bloomberg | `[M]` LRU Cache (revisit) | map + LL | hot interview |
| 14 | Bloomberg | `[M]` Max Sliding Window | monotonic deque | pop ≤ candidates |
| 15 | Bloomberg | `[M]` Sliding Window Maximum | deque | indices, amortized O(n) |
| 16 | Bloomberg | `[E]` Ransom Note | char count | compare counts |
| 17 | Atlassian | `[M]` Task Scheduler | greedy + count | idle = (maxN-1)*(n+1)+maxCount |
| 18 | Atlassian | `[M]` Meeting Rooms (can attend) | sort | overlap check |
| 19 | Atlassian | `[M]` Gas Station | greedy | total deficit check |
| 20 | Adobe | `[E]` Reverse String | swap pointers | in-place |
| 21 | Adobe | `[M]` Subsets | backtracking | decision tree |
| 22 | Adobe | `[M]` Permutations | backtracking | used-set |
| 23 | Adobe | `[H]` N-Queens | backtracking | row/col/diag sets |
| 24 | Oracle | `[M]` Longest Substring (revisit) | window | timed drill |
| 25 | Netflix | `[E]` Valid Anagram | count array | compare [26] |
| 26 | Salesforce | `[M]` Vertical Order Traversal | BFS + col + sort | (col,row,val) tuples |
| 27 | Cisco | `[M]` Binary Tree Right Side View | BFS | last per level |

---

## 6. META-USE: the "must land cold" top-20 across ALL companies

These are the 20 that appear *everywhere*. Cold = solve in 20 min, talk-track + trace, no net.

```
 1. Two Sum
 2. Best Time to Buy/Sell Stock
 3. Maximum Subarray (Kadane)
 4. Product of Array Except Self
 5. Longest Substring Without Repeating
 6. Longest Palindromic Substring
 7. Minimum Window Substring
 8. Valid Parentheses
 9. Reverse Linked List
10. Merge Two Sorted Lists
11. Detect Linked List Cycle
12. Number of Islands
13. Clone Graph
14. Course Schedule (topo)
15. Word Ladder
16. Validate BST
17. Lowest Common Ancestor
18. Coin Change
19. House Robber
20. Word Break
```

---

## 7. Practice protocol per problem

For EVERY problem in this bank:

```
[ ] S.H.A.R.P. written (or said) before coding
[ ] Brute-force complexity stated
[ ] Solution has at least one trace-table dry run
[ ] Time + space written at top of the file (with a "why")
[ ] One edge case explicitly tested
File saved under `_JAVA/` with a company tag if FAANG-tagged
```

---

**Next:** back to [README](../README.md)