/*
 * 17 · TREE PROBLEMS  —  depth, invert, validate BST, LCA, kth smallest
 *
 * The five that appear across every company. Core insight: a binary tree is
 * "root + left subtree + right subtree", so recursion with a running value is
 * the default. BST questions add the (lo, hi) bound view.
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Validate BST — why compare to (lo,hi) not just parent?"  → a node that
 *      is < its parent but > an ANCESTOR on the other branch is invalid;
 *      e.g. 5 as right child of 3, with root 10. Parent-only check misses it.
 *   Q: "Kth smallest in BST — why iterative inorder?"  → inorder is sorted;
 *      popping k times stops early (O(h+k), not O(n)).
 *   Q: "LCA — why does the first node with both subtrees matching win?"  →
 *      it's the deepest node separating p and q; anything above it still has
 *      both, anything below has at most one.
 */
public class D17TreeProblems {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static int maxDepth(TreeNode root) {
        return root == null ? 0 : 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    public static TreeNode invertTree(TreeNode root) {
        if (root == null) return null;
        TreeNode t = root.left; root.left = root.right; root.right = t;
        invertTree(root.left); invertTree(root.right);
        return root;
    }

    public static boolean isValidBST(TreeNode root) {
        return isBst(root, Long.MIN_VALUE, Long.MAX_VALUE);   // Long for -2^31..2^31-1 safety
    }

    private static boolean isBst(TreeNode n, long lo, long hi) {
        if (n == null) return true;
        if (n.val <= lo || n.val >= hi) return false;
        return isBst(n.left, lo, n.val) && isBst(n.right, n.val, hi);
    }

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) return root;
        TreeNode L = lowestCommonAncestor(root.left, p, q);
        TreeNode R = lowestCommonAncestor(root.right, p, q);
        if (L != null && R != null) return root;   // both sides → this is LCA
        return L != null ? L : R;
    }

    public static int kthSmallest(TreeNode root, int k) {   // BST → inorder sorted
        var st = new java.util.ArrayDeque<TreeNode>();
        TreeNode cur = root;
        while (cur != null || !st.isEmpty()) {
            while (cur != null) { st.push(cur); cur = cur.left; }
            cur = st.pop();
            if (--k == 0) return cur.val;
            cur = cur.right;
        }
        return -1;
    }

    public static boolean hasPathSum(TreeNode root, int sum) {
        if (root == null) return false;
        if (root.left == null && root.right == null) return root.val == sum;
        return hasPathSum(root.left, sum - root.val) || hasPathSum(root.right, sum - root.val);
    }

    public static void main(String[] args) {
        //         4
        //       /   \
        //      2     6
        //     / \   / \
        //    1   3 5   7
        TreeNode r = new TreeNode(4);
        TreeNode p = r.left = new TreeNode(2);  p.left = new TreeNode(1); p.right = new TreeNode(3);
        TreeNode q = r.right = new TreeNode(6); q.left = new TreeNode(5); q.right = new TreeNode(7);
        assert maxDepth(r) == 3;
        assert isValidBST(r);
        assert !isValidBST(new TreeNode(5) {{ left = new TreeNode(6); }});  // left > parent
        assert lowestCommonAncestor(r, p.left, p.right) == p;
        assert lowestCommonAncestor(r, p.left, q.right) == r;
        assert kthSmallest(r, 3) == 3;      // inorder 1,2,3,4,5,6,7
        assert hasPathSum(r, 7);            // 4+2+1
        assert !hasPathSum(r, 99);

        TreeNode inv = invertTree(new TreeNode(4){{ left = p; }});
        // after invert: the old left subtree (depth 3) moved to the RIGHT side
        assert inv.left == null && inv.right != null && maxDepth(inv) == 3;

        System.out.println("maxDepth(3-level tree) = 3");
        System.out.println("isValidBST ✓, kthSmallest(4-level, k=3) = 3, LCA(1,3) = 2");
        System.out.println("D17 PASS");
    }
}