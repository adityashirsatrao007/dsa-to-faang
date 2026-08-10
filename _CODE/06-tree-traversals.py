"""
06 · TREE TRAVERSALS — pre / in / post (rec+iter) + level order BFS

Tree:           1
              /   \\
             2     3
            / \\     \\
           4   5     6

Orders:
  PREORDER  (node,left,right):   1 2 4 5 3 6
  INORDER   (left,node,right):   4 2 5 1 3 6
  POSTORDER (left,right,node):   4 5 2 6 3 1
  LEVEL-ORDER (BFS):             1 2 3 4 5 6

COMPLEXITY: every traversal visits each node once  =>  O(n) time.
            recursion builds O(h) stack; level order uses O(w) queue width.

DRY RUN (inorder iterative) on the tree above:
    prep: st=[], cur=root(1)
    go-left:      push 1 -> st=[1], cur=2 ; push 2 -> st=[1,2], cur=4 ; push 4 -> st=[1,2,4], cur=None
    pop 4  -> visit 4, cur=4.right=None
    pop 2  -> visit 2, cur=2.right=5 ; push 5 -> st=[1,5], cur=None
    pop 5  -> visit 5, cur=None
    pop 1  -> visit 1, cur=1.right=3 ; push 3 -> st=[3], cur=None
    pop 3  -> visit 3, cur=3.right=6 ; push 6 -> st=[6], cur=None
    pop 6  -> visit 6, cur=None ; st empty & cur None -> stop
    visited order: 4,2,5,1,3,6   (equals INORDER)
"""

from collections import deque


class Node:
    def __init__(self, val, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right


def pre_rec(n):
    return [] if n is None else [n.val] + pre_rec(n.left) + pre_rec(n.right)


def in_rec(n):
    return [] if n is None else in_rec(n.left) + [n.val] + in_rec(n.right)


def post_rec(n):
    return [] if n is None else post_rec(n.left) + post_rec(n.right) + [n.val]


def in_iter(root):
    res, st, cur = [], [], root
    while st or cur:
        while cur:                    # go as far left as possible
            st.append(cur)
            cur = cur.left
        cur = st.pop()
        res.append(cur.val)
        cur = cur.right
    return res


def level_order(root):
    if root is None:
        return []
    res, q = [], deque([root])
    while q:
        level = []
        for _ in range(len(q)):       # one round = one level
            node = q.popleft()
            level.append(node.val)
            if node.left:
                q.append(node.left)
            if node.right:
                q.append(node.right)
        res.append(level)
    return res


if __name__ == "__main__":
    t = Node(1, Node(2, Node(4), Node(5)), Node(3, None, Node(6)))
    assert pre_rec(t) == [1, 2, 4, 5, 3, 6]
    assert in_rec(t) == [4, 2, 5, 1, 3, 6]
    assert post_rec(t) == [4, 5, 2, 6, 3, 1]
    assert in_iter(t) == in_rec(t)    # iterative matches recursive
    assert level_order(t) == [[1], [2, 3], [4, 5, 6]]
    assert level_order(None) == []
    print("Tree traversals: all dry-run cases pass. Each O(n) time.")