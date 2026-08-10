"""
12 · BIT TRICKS — single number (XOR), count bits (DP), power of two

XOR properties: a ^ a = 0, a ^ 0 = a, commutative.
  XOR-ing an array with exactly one unpaired element cancels all pairs -> the survivor.

SINGLE NUMBER [4,1,2,1,2]:  0^4=4 ^1=5 ^2=7 ^1=6 ^2=4 -> 4

COUNTING BITS dp[i] = dp[i >> 1] + (i & 1)
  i:      0 1 2 3 4 5
  dp:     0 1 1 2 1 2       (shift-right removes last bit; add parity)

POWER OF TWO: x has exactly one set bit; x & (x-1) clears the lowest bit -> 0.

DRY RUN single_number [4,1,2,1,2] (XOR cancels pairs):
    res=0 ^4=4 ^1=5 ^2=7 ^1=6 ^2=4  -> 4   (pairs 1,1 and 2,2 canceled)  CORRECT

DRY RUN count_bits(5) with dp[i]=dp[i>>1]+(i&1):
    i=1: dp[0]+1=1 ; i=2: dp[1]+0=1 ; i=3: dp[1]+1=2
    i=4: dp[2]+0=1 ; i=5: dp[2]+1=2
    -> [0,1,1,2,1,2]                                                   CORRECT

DRY RUN missing_number([3,0,1]) (XOR with indices + n):
    res=0 ^(0^3)=3 ^(1^0)=2 ^(2^1)=1 → finally ^3(=len) -> 2            CORRECT
"""


def single_number(nums):
    res = 0
    for x in nums:
        res ^= x
    return res


def count_bits(n):
    dp = [0] * (n + 1)
    for i in range(1, n + 1):
        dp[i] = dp[i >> 1] + (i & 1)
    return dp


def is_power_of_two(x):
    return x > 0 and (x & (x - 1)) == 0


def hamming_distance(a, b):
    x = a ^ b
    cnt = 0
    while x:
        x &= x - 1          # popcount: clears lowest set bit each time
        cnt += 1
    return cnt


def missing_number(nums):
    res = 0
    for i, v in enumerate(nums):
        res ^= i ^ v
    return res ^ len(nums)   # XOR with n after the loop


if __name__ == "__main__":
    assert single_number([4, 1, 2, 1, 2]) == 4
    assert single_number([2, 2, 1]) == 1
    assert count_bits(5) == [0, 1, 1, 2, 1, 2]
    assert count_bits(2) == [0, 1, 1]
    assert is_power_of_two(1) is True
    assert is_power_of_two(16) is True
    assert is_power_of_two(0) is False
    assert is_power_of_two(3) is False
    assert hamming_distance(1, 4) == 2    # 0b001 vs 0b100
    assert missing_number([3, 0, 1]) == 2
    print("Bit tricks: all dry-run cases pass (all O(n), O(1) where noted).")