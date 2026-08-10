"""
08 · BACKTRACKING — subsets, permutations, N-Queens (decision tree + undo)

KEY IDEA: draw the decision tree BEFORE coding.  base case -> record copy.
          ALWAYS undo after recursion so the shared path stays clean.

SUBSETS of [1,2,3]:                        PERMUTATIONS of [1,2,3]:
                []                               (path of len 3, no repeats)
             /   |   \\
          [1]  [2]  [3]                     at each slot try every unused number
         /  \\    |                            -> n! leaves
     [1,2][1,3][2,3]
     /
  [1,2,3]
    2^n = 8 leaves

DRY RUN subsets([1,2,3]) step-by-step (decision tree, depth-first):
    dfs(0, [])      -> record []
    j=0 -> path=[1] -> dfs(1,[1])    -> record [1]
                       j=1 -> path=[1,2] -> dfs(2,[1,2]) -> record [1,2]
                              j=2 -> path=[1,2,3] -> dfs(3,..) -> record [1,2,3]
                              undo -> [1,2]
                       undo -> [1]
                       j=2 -> path=[1,3] -> record [1,3]; undo -> [1]
                       undo -> []
    j=1 -> path=[2] -> record [2]; j=2 -> [2,3] -> record; undo
    j=2 -> path=[3] -> record [3]
    result: [[],[1],[1,2],[1,2,3],[1,3],[2],[2,3],[3]]   (8 = 2^3)  CORRECT

DRY RUN nQueens(4) — 4 rows, valid columns only, O(1) diag checks:
    row0: c=0  (cols{0}, d1{0}, d2{0})
    row1: c=0 bad(col), c=1 bad(d1:0), c=2 ok          -> place Q at (1,2)
    row2: all columns clash (2,3 via cols/diags) -> backtrack, undo (1,2)
    row1: c=3 ok                                       -> place Q at (1,3)
    row2: c=1 ok                                       -> (2,1)
    row3: all clash -> backtrack ... eventually row0 c=1 succeeds too
    2 valid boards produced.                           CORRECT
"""


def subsets(nums):
    res = []

    def dfs(i, path):
        res.append(path[:])                  # every path is a subset (COPY!)
        for j in range(i, len(nums)):
            path.append(nums[j])
            dfs(j + 1, path)                 # only elements AFTER j -> no repeats
            path.pop()

    dfs(0, [])
    return res


def permutations(nums):
    res = []

    def dfs(path, used):
        if len(path) == len(nums):
            res.append(path[:])
            return
        for i, x in enumerate(nums):
            if used[i]:
                continue
            used[i] = True
            path.append(x)
            dfs(path, used)
            path.pop()
            used[i] = False

    dfs([], [False] * len(nums))
    return res


def solve_n_queens(n):
    res = []
    cols, d1, d2 = set(), set(), set()       # column, diag (row-col), anti-diag (row+col)
    board = [["."] * n for _ in range(n)]

    def dfs(row):
        if row == n:
            res.append(["".join(r) for r in board])
            return
        for c in range(n):
            if c in cols or (row - c) in d1 or (row + c) in d2:
                continue
            cols.add(c); d1.add(row - c); d2.add(row + c)
            board[row][c] = "Q"
            dfs(row + 1)
            board[row][c] = "."
            cols.discard(c); d1.discard(row - c); d2.discard(row + c)

    dfs(0)
    return res


if __name__ == "__main__":
    assert subsets([1, 2, 3]) == [[], [1], [1, 2], [1, 2, 3], [1, 3], [2], [2, 3], [3]]
    assert len(subsets([1, 2, 3, 4])) == 16
    assert len(permutations([1, 2, 3])) == 6
    assert len(permutations([1, 2, 3, 4])) == 24
    assert len(solve_n_queens(4)) == 2
    assert len(solve_n_queens(8)) == 92
    print("Backtracking: all dry-run cases pass. Exponential worst case; undo = correct.")