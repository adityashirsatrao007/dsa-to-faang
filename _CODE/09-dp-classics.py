"""
09 · DP CLASSICS — climbing stairs, coin change, longest increasing subsequence

The 4-step machine (see _ALGORITHMS/06):
  1. define dp[i]  2. recurrence  3. base  4. fill order.

CLIMBING STAIRS:  dp[i] = dp[i-1] + dp[i-2]  (1-step + 2-step)
  n=4: 1,1,2,3,5 -> 5 ways.   O(n) time, O(1) space (only 2 vars needed).

COIN CHANGE [1,2,5] amount 11:
  dp[0]=0
  dp[1]=1  dp[2]=1  dp[3]=2  dp[4]=2  dp[5]=1
  ...
  dp[11] = min(dp[10]+1, dp[9]+1, dp[6]+1) = min(3,4,3) = 3  (5+5+1)
  O(amount * #coins), O(amount) space.

LIS [10,9,2,5,3,7,101,18]:
  dp[i] = 1 + max(dp[j]) for j<i with nums[j] < nums[i]
  dp => [1,1,1,2,2,3,4,4] -> answer 4  ([2,5,7,101] or [2,3,7,18])
  O(n^2) naive; patience-sorting (below) achieves O(n log n).
"""

import bisect


def climb_stairs(n):
    a = b = 1
    for _ in range(2, n + 1):
        a, b = b, a + b
    return b


def coin_change(coins, amount):
    INF = float("inf")
    dp = [INF] * (amount + 1)
    dp[0] = 0
    for a in range(1, amount + 1):
        for c in coins:
            if a >= c:
                dp[a] = min(dp[a], dp[a - c] + 1)
    return dp[amount] if dp[amount] != INF else -1


def lis_n2(nums):
    if not nums:
        return 0
    dp = [1] * len(nums)
    for i in range(len(nums)):
        for j in range(i):
            if nums[j] < nums[i]:
                dp[i] = max(dp[i], dp[j] + 1)
    return max(dp)


def lis_nlogn(nums):
    tails = []
    for x in nums:
        i = bisect.bisect_left(tails, x)
        if i == len(tails):
            tails.append(x)
        else:
            tails[i] = x
    return len(tails)


if __name__ == "__main__":
    assert climb_stairs(1) == 1
    assert climb_stairs(2) == 2
    assert climb_stairs(4) == 5
    assert coin_change([1, 2, 5], 11) == 3
    assert coin_change([2], 3) == -1
    assert coin_change([1], 0) == 0
    assert lis_n2([10, 9, 2, 5, 3, 7, 101, 18]) == 4
    assert lis_nlogn([10, 9, 2, 5, 3, 7, 101, 18]) == 4
    assert lis_nlogn([0, 8, 4, 12, 2]) == 3
    print("DP classics: all dry-run cases pass.")