# 07 · Trees & BST — the most-asked structure, period

> Trees dominate FAANG question banks (Amazon especially). Master the **3 traversals**, the **recursive view** (`root + left + right`), and **BST properties**. Almost every "hard-looking" tree problem is a traversal with a running value.

---

## 1. INTUITION — a tree as a recursive definition

A binary tree is: **`root` + a left subtree + a right subtree** (each subtree *is a tree*). This recursive self-definition is why recursion is the natural tool.

```
        1
       / \
      2   3
     / \
    4   5
Height      = longest root-to-leaf path (3 here: 1→2→4)
Number of nodes n, height h, balanced → h = log n; skewed → h = n
```

**Two classic questions always asked:**
- "What is the height?" → `1 + max(height(left), height(right))`, O(n) time.
- "What's the time to traverse all nodes?" → each node visited once → **O(n)**. (Say it for *every* traversal family — very easy credit.)

---

## 2. THE 3 TRAVERSALS — order and dry runs

For `1(2(4,5),3(,6))`:
```
        1
       / \
      2   3
     / \   \
    4   5   6
```

| Traversal | Rule | Result |
|-----------|------|--------|
| **Inorder** | left → node → right | 4, 2, 5, 1, 3, 6   *(BST: sorted!)* |
| **Preorder** | node → left → right | 1, 2, 4, 5, 3, 6   *(copy/serialize)* |
| **Postorder** | left → right → node | 4, 5, 2, 6, 3, 1   *(delete tree)* |

**Recursive template (inorder example):**
```python
def inorder(root):
    if not root: return []
    return inorder(root.left) + [root.val] + inorder(root.right)
```
**Iterative with explicit stack (inorder) — the dry-run that scores:**
```python
def inorder(self, root):
    res, st, cur = [], [], root
    while st or cur:
        while cur:
            st.append(cur); cur = cur.left     # go far left
        cur = st.pop()
        res.append(cur.val)                    # visit
        cur = cur.right                        # then right subtree
    return res
```
Dry run on `1(2(4,5))`:
| op | stack | cur | res |
|----|-------|-----|-----|
| push chain | [1,2,4] | None | [] |
| pop | [1,2] | 4 | [4] |
| (4.right None) | [1,2] | None | — |
| pop | [1] | 2 | [4,2] |
| push 5 | [1,5] | None | [4,2] |
| pop | [1] | 5 | [4,2,5] |
| pop | [] | 1 | [4,2,5,1] |

Result `4,2,5,1` ✓

**Complexity:** every traversal O(n) time, O(h) stack space (h = height, worst n).

---

## 3. BFS / Level-Order — the "queue" traversal

```python
def levelOrder(root):
    res, q = [], deque([root] if root else [])
    while q:
        level = []
        for _ in range(len(q)):              # all nodes of current level
            node = q.popleft()
            level.append(node.val)
            if node.left: q.append(node.left)
            if node.right: q.append(node.right)
        res.append(level)
    return res
```
Result for tree above: `[[1],[2,3],[4,5,6]]`.
- **Time O(n)** (each node queued once), **space O(w)** where w = max level width (worst n/2).
- *Talk: "BFS visits level by level — that's a queue: dequeue all of one level, enqueue all their children."*

**When BFS over DFS?** Shortest-path-in-levels, zig-zag, right-side-view, min depth. When "longest/depth/combination", DFS is simpler.

---

## 4. BST — the sorted view

A **Binary Search Tree**: left subtree values < node < right subtree values, recursively. Superpower: **inorder = sorted array**.

| Op | Balanced | Worst (skewed) |
|----|----------|----------------|
| Search / Insert / Delete | O(log n) | O(n) |
| Min / Max | O(log n) (go left / right) | O(n) |

**Validate BST** — the bounds trick:
```python
def isValidBST(root):
    def go(node, lo, hi):
        if not node: return True
        if not (lo < node.val < hi): return False
        return go(node.left, lo, node.val) and go(node.right, node.val, hi)
    return go(root, -inf, inf)
```
*Why bounds work:* each node narrows the allowed corridor for its children — left must stay `(lo, node.val)`, right `(node.val, hi)`. The trick that trips people: **comparing only to parent is wrong** (a far-right node of a left subtree might exceed root).

**Lowest Common Ancestor (BST):**
```python
def lowestCommonAncestorBST(root, p, q):
    while root:
        if p.val < root.val and q.val < root.val: root = root.left
        elif p.val > root.val and q.val > root.val: root = root.right
        else: return root
```
O(log n) — LCA is the first node where p and q diverge ("one left one right, or equal").

---

## 5. Classic non-trivial tree problems (0 → optimal instincts)

1. **Invert Binary Tree** — swap children recursively. **O(n)**, O(h).
2. **Max Depth** — `1 + max(depth(L), depth(R))`.
3. **Diameter of Binary Tree** — longest *path* (not necessarily through root). Track `depth`; answer = max over nodes of `depth(L)+depth(R)`. Single post-order pass **O(n)**.
4. **Path Sum III** — count paths summing to `target`; prefix-sum-on-tree with hash map during DFS (like arrays!).
5. **Serialize / Deserialize** — preorder with null markers; rebuild recursively.
6. **Lowest Common Ancestor (binary tree)** — recursive: if both children return non-null, root is LCA; else pass up the non-null one. O(n).
7. **Kth Smallest in BST** — inorder counter, stop at k. O(h+k).
8. **Balanced / isBinaryTree** — compute height and balance in one pass, return -1 on imbalance.

---

## 6. WHEN to use which tree algorithm (signal table)

| Signal | Tool |
|--------|------|
| "longest/greatest/deepest" | DFS (post-order accumulate) |
| "level / depth order / shortest" | BFS with queue |
| "all paths / all combinations" | DFS with path tracking + backtracking |
| "sorted order" (BST) | inorder |
| "insert / search worst O(log n)" | balanced BST demand |
| "validate / property on every node" | recursive check carrying bounds/state |
| "parent info needed" | store parent map (hash) / threaded |

---

## 7. Interview talk-track (tree)

> "A tree is naturally recursive — it's a root plus two subtrees. My base case is a null node. I'll compute a value for each node from its children with a post-order DFS. Every node is visited once and does constant work, so **O(n)** time; space is **O(h)** for the call stack, which is worst-case O(n) for a skewed tree, O(log n) if balanced."

---

**Excalidraw diagram:** [`../_DIAGRAMS/tree-traversals.excalidraw`](../_DIAGRAMS/tree-traversals.excalidraw)
**Next:** [`08-graphs.md`](08-graphs.md)