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