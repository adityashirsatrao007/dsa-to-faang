"""
07 · BINARY SEARCH — vanilla, first/last bound, rotated array

DRY RUN vanilla on [1,3,5,7,9], target 7:
    lo  hi  mid   arr[mid]
    0   4   2     5  (5<7 -> lo=3)
    3   4   3     7  (== -> return 3)
    2 iterations ~ log2(5) -> O(log n)

DRY RUN rotated search on [4,5,6,7,0,1,2], target 0:
    lo  hi  mid     arr[mid]   which half sorted?
    0   6   3       7          left [4..7] sorted, target 0 not in it -> lo=4
    4   6   5       1          left [0..1] sorted? arr[4]=0<=1 yes; 0 in [0..1] -> hi=5
    4   5   4       0          == -> return 4
    3 iterations.
"""


def binary_search(nums, target):
    lo, hi = 0, len(nums) - 1
    while lo <= hi:
        mid = lo + (hi - lo) // 2          # avoid overflow
        if nums[mid] == target:
            return mid
        elif nums[mid] < target:
            lo = mid + 1
        else:
            hi = mid - 1
    return -1


def first_occurrence(nums, target):
    lo, hi = 0, len(nums)
    while lo < hi:
        mid = (lo + hi) // 2
        if nums[mid] < target:
            lo = mid + 1
        else:
            hi = mid                         # keep mid if it could be the first
    return lo if lo < len(nums) and nums[lo] == target else -1


def last_occurrence(nums, target):
    lo, hi = 0, len(nums)
    while lo < hi:
        mid = (lo + hi) // 2
        if nums[mid] <= target:
            lo = mid + 1
        else:
            hi = mid
    return lo - 1 if lo - 1 >= 0 and nums[lo - 1] == target else -1


def search_rotated(nums, target):
    lo, hi = 0, len(nums) - 1
    while lo <= hi:
        mid = (lo + hi) // 2
        if nums[mid] == target:
            return mid
        if nums[lo] <= nums[mid]:                 # left half sorted
            if nums[lo] <= target < nums[mid]:
                hi = mid - 1
            else:
                lo = mid + 1
        else:                                     # right half sorted
            if nums[mid] < target <= nums[hi]:
                lo = mid + 1
            else:
                hi = mid - 1
    return -1


if __name__ == "__main__":
    assert binary_search([1, 3, 5, 7, 9], 7) == 3
    assert binary_search([1, 3, 5, 7, 9], 2) == -1
    assert binary_search([], 5) == -1
    assert first_occurrence([1, 2, 2, 2, 3], 2) == 1
    assert last_occurrence([1, 2, 2, 2, 3], 2) == 3
    assert search_rotated([4, 5, 6, 7, 0, 1, 2], 0) == 4
    assert search_rotated([4, 5, 6, 7, 0, 1, 2], 3) == -1
    print("Binary search family: all dry-run cases pass. O(log n) time, O(1) space.")