# 04 · Backtracking — explore every possibility, with pruning

> **"Generate all …" / "find every …"** — subset, permutation, combination, valid boards, paths — is ALWAYS backtracking. It's recursion plus **undo**: try a choice, recurse, then *remove* the choice so the next branch starts clean.

---

## 1. INTUITION — it's DFS over a decision tree

The recursion tree IS the search space. At every node you have **choices**; each choice spawns a subtree.

```
Generate all subsets of {1,2,3}:
                       []
              /        |        \
           [1]        [2]        [3]
          /   \       /   \       \
      [1,2] [1,3] [2,3]  ...    [3,...]
      /
   [1,2,3]
8 subsets = 2^3   (each element: in or out — binary tree per position)
```

**The whole craft is two things:**
1. **Drawing the decision tree** before writing code (the interviewer literally wants to see you think this way).
2. **The base case** — when do we record/return? (list exhausted / combination complete / board full).

---

## 2. THE UNIVERSAL BACKTRACKING TEMPLATE

```python
def backtrack(path, choices):
    if is_goal(path):                       # base case -> record
        res.append(path[:])                 # COPY! (path mutates)
        return
    for choice in choices:
        if valid(choice):
            make_choice(path, choice)       # choose
            backtrack(path, next_choices)   # explore
            undo_choice(path, choice)       # UNCHOOSE (critical!)
```

**The undo line is the reason it's called *backtracking*.** Without it, branches bleed into each other.

---

## 3. The 4 canonical problems — same skeleton, different pruning

### 3.1 Subsets `[1,2,3] -> [[],[1],[2],[3],[1,2],[1,3],[2,3],[1,2,3]]`
```python
def subsets(nums):
    res = []
    def dfs(i, path):
        res.append(path[:])                 # every path is a subset
        for j in range(i, len(nums)):
            path.append(nums[j])
            dfs(j + 1, path)                # only elements AFTER j
            path.pop()
    dfs(0, [])
    return res
```
- **Order/combos rule:** `for j in range(i,...)` disallows re-use and repeated combos.
- Complexity: **2^n subsets** → O(n·2^n) total work (each subset copied). *Derivation: 2^n leaves × n to copy.*

### 3.2 Permutations `[1,2,3] -> all 6 orderings`
```python
def permute(nums):
    res = []
    def dfs(path):
        if len(path) == len(nums):
            res.append(path[:]); return
        for x in nums:
            if x in path: continue           # no repeats (bitmask/O(1) during builds)
            path.append(x); dfs(path); path.pop()
    dfs([])
    return res
```
- **Order/combos rule:** we use *all* elements each time → n belonging to each of n positions → **n! leaves**.

### 3.3 Combinations `[1..4] choose 2 -> [[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]`
```python
def combine(n, k):
    res = []
    def dfs(start, path):
        if len(path) == k:
            res.append(path[:]); return
        for i in range(start, n + 1):
            path.append(i)
            dfs(i + 1, path)
            path.pop()
    dfs(1, [])
    return res
```

### 3.4 N-Queens (the full backtracking classic)
Place queens so none attack. One queen per row; try each column; check danger; recurse; unplace.
```python
def solveNQueens(n):
    res = []
    board = [-1]*n                 # board[row] = col
    cols, diag1, diag2 = set(), set(), set()
    def dfs(row):
        if row == n:
            res.append(make_board(board)); return
        for c in range(n):
            if c in cols or (row - c) in diag1 or (row + c) in diag2:
                continue
            cols.add(c); diag1.add(row - c); diag2.add(row + c)
            board[row] = c
            dfs(row + 1)
            cols.discard(c); diag1.discard(row - c); diag2.discard(row + c)
    dfs(0)
    return res
```
- `row-c` and `row+c` identify both diagonals O(1) — no board scan.
- **Dry-run** for n=4 (first 2 rows):
  row0 → c=0 placed (cols{0}, d1{0}, d2{0})
  row1 → c=0 bad(col), c=1 bad(d1:1-1=0∈d1), c=2 ok
  → c=3 ... recurses, unsets etc. → eventually 2 solutions.

---

## 4. Complexity derivations (say these out loud)

| Problem | Branches | Leaves | Total |
|---------|----------|--------|-------|
| Subsets | n choices | 2^n | O(n·2^n) |
| Permutations | n·(n-1)·… | n! | O(n·n!) |
| Combinations C(n,k) | n choose k | C(n,k) | O(k·C(n,k)) |
| N-Queens | n columns/row | ~n!/… | O(n!) worst, heavily pruned |

> *Talk: "The recursion tree has 2^n leaves for subsets; each leaf copies a path of length up to n, so O(n·2^n) time and O(n) for the recursion call stack. Backtracking prunes many branches, but the worst case is still exponential."*

---

## 5. WHEN to use backtracking + pruning tricks

| Signal | Backtracking? | Pruning that matters |
|--------|---------------|---------------------|
| "generate/all/return every" | yes | choose valid next values |
| "count/distinct arrangements" | yes | dedupe sorted neighbors |
| "N-Queens, Sudoku" | yes | row/col/diag sets O(1) |
| n ≤ ~20 (else exponential too big) | yes | branch-and-bound (prune partial sums) |
| "shortest/optimal (not enumerate)" | NO → BFS/DP. | Use BFS/Dijkstra instead |

**Dedup trick (Combination Sum II, Permutations II):** after sorting, skip `i > start and nums[i]==nums[i-1]` at the choice loop → skips duplicate branches.

---

## 6. Common mistakes

| Mistake | Fix |
|---------|-----|
| Appending `path` instead of `path[:]` | copy — path keeps mutating |
| Forgetting `path.pop()` | branches contaminate each other |
| Re-selecting the same index in permutations | track used / i+1 in combos |
| No backtrack (DFS without undo) for "all paths" | that's fine only if each node starts fresh data |
| Infinite recursion (no base case trigger) | always define the stop: index==n / len==k / board full |

---

## 7. Interview talk-track (full routine)

> "I'll model this as a decision tree: at each level I pick the next element from the remaining choices. The two rules are (1) a base case that records a valid state, and (2) an 'undo' after recursion so the path is shared safely. Complexity is exponential in the worst case — for subsets, 2^n states, each captured with a copy, so O(n·2^n) time and O(n) memory for the recursion stack. Let me draw the tree for [1,2,3]."

---

**Practice ladder:** Subsets, Subsets II, Permutations, Permutations II, Combination Sum (I/II), Letter Combinations, Generate Parentheses, N-Queens, Word Search, Word Search II (trie+backtrack).

---

**Next:** [`05-greedy.md`](05-greedy.md)