"""
11 · HEAP PROBLEMS — kth largest, top-k frequent, merge k sorted lists

Heap ops: peek O(1), insert/delete-min O(log n). Build from array O(n).

KTH LARGEST with a min-heap of size k: push every element; if heap > k, pop min.
    The heap always holds the k LARGEST seen so far; its root (minimum of those)
    is exactly the k-th largest.   nums=[3,2,1,5,6,4], k=2:
push 3 -> [3]; push 2 -> [2,3]; push 1 -> [1,2,3] pop -> [2,3]
    push 5 -> [2,3,5] pop -> [3,5]; push 6 -> [3,5,6] pop -> [5,6]
    push 4 -> [4,5,6] pop -> [5,6]   root = 5   O(n log k)

DRY RUN kth_largest [3,2,1,5,6,4], k=2 (min-heap capped at 2):
    x=3 -> heap=[3]
    x=2 -> push [2,3] (len=2)
    x=1 -> push [1,2,3] -> over k -> pop 1 -> [2,3]
    x=5 -> push [2,3,5] -> pop 2 -> [3,5]
    x=6 -> push [3,5,6] -> pop 3 -> [5,6]
    x=4 -> push [4,5,6] -> pop 4 -> [5,6]
    heap[0]=5  (heap = the 2 largest; min of them = 2nd largest)     CORRECT

DRY RUN merge_k_sorted [[1,4,5],[1,3,4],[2,6]]:
    heap=[(1,0,0),(1,1,0),(2,2,0)] -> heapify
    pop (1,0,0) -> out=[1]; push (4,0,1)
    pop (1,1,0) -> out=[1,1]; push (3,1,1)
    pop (2,2,0) -> out=[1,1,2]; push (6,2,1)
    pop (3,1,1) -> out=[1,1,2,3]; push (4,1,2)
    pop (4,0,1) -> out=[1,1,2,3,4]; push (5,0,2)
    pop (4,1,2) -> out=[1,1,2,3,4,4]
    pop (5,0,2) -> out=[1,1,2,3,4,4,5]
    pop (6,2,1) -> out=[1,1,2,3,4,4,5,6]                          CORRECT
"""

import heapq
from collections import Counter


def kth_largest(nums, k):
    heap = []
    for x in nums:
        heapq.heappush(heap, x)
        if len(heap) > k:
            heapq.heappop(heap)
    return heap[0]


def top_k_frequent(nums, k):
    cnt = Counter(nums)
    return heapq.nlargest(k, cnt.keys(), key=cnt.get)


def merge_k_sorted(lists):
    heap = [(lst[0], i, 0) for i, lst in enumerate(lists) if lst]
    heapq.heapify(heap)
    out = []
    while heap:
        val, li, ei = heapq.heappop(heap)
        out.append(val)
        if ei + 1 < len(lists[li]):
            heapq.heappush(heap, (lists[li][ei + 1], li, ei + 1))
    return out


if __name__ == "__main__":
    assert kth_largest([3, 2, 1, 5, 6, 4], 2) == 5
    assert kth_largest([3, 2, 3, 1, 2, 4, 5, 5, 6], 4) == 4
    assert top_k_frequent([1, 1, 1, 2, 2, 3], 2) == [1, 2]
    assert merge_k_sorted([[1, 4, 5], [1, 3, 4], [2, 6]]) == [1, 1, 2, 3, 4, 4, 5, 6]
    print("Heap problems: all dry-run cases pass.")