"""
03 · LONGEST SUBSTRING WITHOUT REPEATING CHARACTERS  —  Sliding Window

PROBLEM: length of the longest substring (contiguous!) with all unique chars.

1) BRUTE:   try all substrings, check uniqueness with a set → O(n^3).
2) WHY WASTE: re-checking uniqueness of overlapping ranges.
3) OPTIMAL: variable window. Extend right; when a char repeats inside the window,
            jump left past its last occurrence. Dict maps char -> last index.
4) DRY RUN  "abcabcbb":
    right  ch   left     window     best
      0    a     0        a          1
      1    b     0        ab         2
      2    c     0        abc        3
      3    a     1        bca        3
      4    b     2        cab        3
      5    c     3        abc        3
      6    b     5        b          3
      7    b     7        b          3
    answer = 3
"""


def length_of_longest_substring(s: str) -> int:
    seen, left, best = {}, 0, 0
    for right, ch in enumerate(s):
        if ch in seen and seen[ch] >= left:
            left = seen[ch] + 1
        seen[ch] = right
        best = max(best, right - left + 1)
    return best


if __name__ == "__main__":
    assert length_of_longest_substring("abcabcbb") == 3
    assert length_of_longest_substring("bbbbb") == 1
    assert length_of_longest_substring("pwwkew") == 3
    assert length_of_longest_substring("") == 0
    assert length_of_longest_substring("au") == 2
    print("Longest substring: all dry-run cases pass. Time O(n), space O(alphabet).")