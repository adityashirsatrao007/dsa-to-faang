"""
01 · TWO SUM  —  Hash Map  (pattern: store what you've seen)

PROBLEM: return indices of two numbers that sum to target.

1) BRUTE:   for each i, scan j>i → n(n-1)/2 pairs → O(n^2) time, O(1) space.
2) WHY WASTE: re-scanning to find the complement every time.
3) OPTIMAL: store visited value→index in a dict; complement lookup O(1) → O(n) time, O(n) space.
4) DRY RUN: [2,7,11,15] t=9 → at i=0 store 2; at i=1 complement 2 found → [0,1]
"""


def two_sum(nums, target):
    seen = {}
    for i, x in enumerate(nums):
        comp = target - x
        if comp in seen:
            return [seen[comp], i]
        seen[x] = i
    return []


if __name__ == "__main__":
    assert two_sum([2, 7, 11, 15], 9) == [0, 1]
    assert two_sum([3, 2, 4], 6) == [1, 2]
    assert two_sum([3, 3], 6) == [0, 1]
    assert two_sum([], 5) == []
    print("Two Sum: all dry-run cases pass. Time O(n), space O(n).")