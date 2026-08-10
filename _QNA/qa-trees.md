<details>
<summary><b>The interviewer will ask about Trees & BST — the most-asked structure</b></summary>

**Q: "Why is a tree recursive by nature?"**
A: "Every subtree IS a smaller tree with the same structure. That recursion — solve the root, recurse left/right — matches pre/in/post-order traversal and is why recursive solutions read so naturally for trees."

**Q: "What are the three DFS traversal orders and when does each shine?"**
A: "Preorder (root first): copy/serialize a tree. Inorder (left, root, right): SORTED order on a BST — verification and 'k-th smallest'. Postorder (children first): delete a tree, compute-from-subtrees, and any 'gather answers from children upward' problem."

**Q: "Why is inorder on a BST sorted?"**
A: "A BST guarantees left < root < right at every node, so recursively visiting left → root → right yields an ascending walk. This single fact powers 'validate BST', 'k-th smallest', and 'bst to sorted list'."

**Q: "BFS vs DFS on a tree — when level-order?"**
A: "BFS (queue) is mandatory when the answer is *by depth* — 'right side view', 'minimum depth' (first leaf at level k), 'zigzag level order'. DFS is for path/property problems where depth order doesn't matter."

**Q: "What's the height of a tree, and how do you compute it recursively?"**
A: "height = 1 + max(height(left), height(right)), base case null → 0 (or -1 by your definition — say which). This is a postorder computation: children answer first. Also the runtime — O(n) since each node visited once; the space is O(h) for the recursion stack."

**Q: "Validate that a tree is a BST — the recursion and its trap?"**
A: "Pass down the allowable (min, max) range: left child must lie in (min, root), right in (root, max). Recursively tighten. The common trap is checking only immediate children — you must carry the range through the whole path, because a right-descendant can be smaller than an ancestor."

</details>