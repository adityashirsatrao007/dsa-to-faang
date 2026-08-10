/*
 * 06 · TREE TRAVERSALS  —  inorder / preorder / postorder / level-order
 *
 * PROBLEM:  binary tree, print nodes in each order.
 *   Inorder on a BST  →  SORTED order. (The favourite interview follow-up.)
 *
 * INTERVIEWER WILL ASK:
 *   Q: "What's the time & space for each?"  →  O(n) time for all; recursion
 *      uses O(h) call-stack space (h = height, worst O(n) for a skew tree);
 *      BFS level-order uses O(w) for the queue (w = max width, worst O(n)).
 *   Q: "Iterative inorder?"  →  explicit stack: push left; pop, visit, go right.
 *   Q: "Why is inorder on a BST sorted?"  →  left < root < right by definition,
 *      so recursively visited = sorted walk.
 *
 * COMPLEXITY:  O(n) time each;  space O(h) for DFS, O(w) for BFS.
 */
import java.util.*;

public class D06TreeTraversals {
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static List<Integer> inorder(TreeNode r) {
        List<Integer> out = new ArrayList<>();
        in(r, out);
        return out;
    }
    private static void in(TreeNode r, List<Integer> out) {
        if (r == null) return;
        in(r.left, out); out.add(r.val); in(r.right, out);
    }

    public static List<Integer> preorder(TreeNode r) {
        List<Integer> out = new ArrayList<>();
        pre(r, out);
        return out;
    }
    private static void pre(TreeNode r, List<Integer> out) {
        if (r == null) return;
        out.add(r.val); pre(r.left, out); pre(r.right, out);
    }

    public static List<Integer> postorder(TreeNode r) {
        List<Integer> out = new ArrayList<>();
        post(r, out);
        return out;
    }
    private static void post(TreeNode r, List<Integer> out) {
        if (r == null) return;
        post(r.left, out); post(r.right, out); out.add(r.val);
    }

    // BFS level order
    public static List<List<Integer>> levelOrder(TreeNode r) {
        List<List<Integer>> out = new ArrayList<>();
        if (r == null) return out;
        Deque<TreeNode> q = new ArrayDeque<>();
        q.add(r);
        while (!q.isEmpty()) {
            int n = q.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                TreeNode t = q.poll();
                level.add(t.val);
                if (t.left != null) q.add(t.left);
                if (t.right != null) q.add(t.right);
            }
            out.add(level);
        }
        return out;
    }

    // iterative inorder with explicit stack
    public static List<Integer> inorderIterative(TreeNode r) {
        List<Integer> out = new ArrayList<>();
        Deque<TreeNode> st = new ArrayDeque<>();
        TreeNode cur = r;
        while (cur != null || !st.isEmpty()) {
            while (cur != null) { st.push(cur); cur = cur.left; }
            cur = st.pop();
            out.add(cur.val);
            cur = cur.right;
        }
        return out;
    }

    static TreeNode tree() {
        //    1
        //   / \
        //  2   3
        // / \   \
        //4   5   6
        TreeNode r = new TreeNode(1);
        r.left = new TreeNode(2); r.right = new TreeNode(3);
        r.left.left = new TreeNode(4); r.left.right = new TreeNode(5);
        r.right.right = new TreeNode(6);
        return r;
    }

    public static void main(String[] args) {
        TreeNode r = tree();
        System.out.println("inorder   " + inorder(r));
        System.out.println("preorder  " + preorder(r));
        System.out.println("postorder " + postorder(r));
        System.out.println("level     " + levelOrder(r));
        assert inorder(r).equals(Arrays.asList(4, 2, 5, 1, 3, 6));
        assert preorder(r).equals(Arrays.asList(1, 2, 4, 5, 3, 6));
        assert postorder(r).equals(Arrays.asList(4, 5, 2, 6, 3, 1));
        assert inorderIterative(r).equals(Arrays.asList(4, 2, 5, 1, 3, 6));
        // BST check: build a BST, inorder must be sorted
        TreeNode b = new TreeNode(5);
        b.left = new TreeNode(3); b.right = new TreeNode(8);
        b.left.right = new TreeNode(4);
        List<Integer> io = inorder(b);
        for (int i = 1; i < io.size(); i++) assert io.get(i - 1) <= io.get(i);
        System.out.println("BST inorder sorted ✓");
        System.out.println("D06 PASS");
    }
}