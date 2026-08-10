"""
02 · MAXIMUM SUBARRAY (Kadane)  —  DP / running max  (pattern: optimal substructure)

PROBLEM: max sum of a contiguous subarray.

1) BRUTE:   enumerate all n(n+1)/2 subarrays → O(n^2) (O(n^3) if re-summing).
2) WHY WASTE: recomputing each window's sum from scratch.
3) OPTIMAL: cur = max(x, cur+x). If the running sum is negative, extending hurts,
            so restart at x. best tracks the max ever seen.
4) DRY RUN:
      x    cur=max(x,cur+x)   best
     -2         -2            -2
      1          1             1
     -3         -2             1     (-3 vs 1-3=-2 → -2)
      4          4             4
     -1          3             4
      2          5             5
      1          6             6     <- answer, subarray [4,-1,2,1]
     -5          1             6
      4          5             6
"""


def max_subarray(nums):
    best = cur = nums[0]
    for x in nums[1:]:
        cur = max(x, cur + x)
        best = max(best, cur)
    return best


if __name__ == "__main__":
    assert max_subarray([-2, 1, -3, 4, -1, 2, 1, -5, 4]) == 6
    assert max_subarray([1]) == 1
    assert max_subarray([-1, -2, -3]) == -1
    assert max_subarray([5, 4, -1, 7, 8]) == 23
    print("Kadane: all dry-run cases pass. Time O(n), space O(1).")