/*
 * 18 · SERIALIZE / DESERIALIZE BINARY TREE  —  preorder + null markers
 *
 * Encode any binary tree (not just BST) into a string and rebuild it.
 * Preorder with a null marker ('#') is the classic: every node writes itself,
 * then left, then right, writing # for a null child. Because preorder visits
 * the root before its subtree, scanning the token stream left→right rebuilds
 * the exact same structure with NO extra info.
 *
 *     1              "1,2,#,#,3,4,#,#,5,#,#"
 *    / \
 *   2   3
 *      / \
 *     4   5
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Why preorder, not inorder?"  → inorder of a tree is ambiguous to
 *      rebuild (no position info from a flat stream); preorder puts each root
 *      before its children so a cursor rebuilds deterministically.
 *   Q: "What null marker would you pick if values can be any string?"  →
 *      a sentinel that cannot appear in data (e.g. "null"), or escape
 *      data values; standard practice is reserve a token + count nodes.
 *   Q: "Space?"  → 2n+1 tokens, O(n). Time O(n).
 */
import java.util.ArrayDeque;

public class D18SerializeTree {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        ser(root, sb);
        return sb.toString();
    }

    private static void ser(TreeNode n, StringBuilder sb) {
        if (n == null) { sb.append("#,"); return; }
        sb.append(n.val).append(',');
        ser(n.left, sb);
        ser(n.right, sb);
    }

    public static TreeNode deserialize(String data) {
        ArrayDeque<String> q = new ArrayDeque<>(java.util.Arrays.asList(data.split(",")));
        return de(q);
    }

    private static TreeNode de(ArrayDeque<String> q) {
        String t = q.poll();
        if (t == null || t.equals("#") || t.isEmpty()) return null;
        TreeNode n = new TreeNode(Integer.parseInt(t));
        n.left = de(q);
        n.right = de(q);
        return n;
    }

    private static String flat(TreeNode n) {   // preorder helper for the assert
        StringBuilder sb = new StringBuilder();
        ser(n, sb);
        return sb.toString();
    }

    public static void main(String[] args) {
        TreeNode r = new TreeNode(1);
        r.left = new TreeNode(2);
        r.right = new TreeNode(3);
        r.right.left = new TreeNode(4);
        r.right.right = new TreeNode(5);

        String enc = serialize(r);
        assert enc.equals("1,2,#,#,3,4,#,#,5,#,#,");
        TreeNode back = deserialize(enc);
        assert flat(back).equals(enc);                       // round-trip identity

        assert serialize(null).equals("#,");
        assert deserialize("#,") == null;
        assert flat(deserialize("")).equals("#,");

        TreeNode single = deserialize("42,#,#,");
        assert single.val == 42 && single.left == null && single.right == null;

        System.out.println("serialize(1,2,3,4,5)  = \"1,2,#,#,3,4,#,#,5,#,#,\"");
        System.out.println("deserialize round-trip = identical preorder");
        System.out.println("D18 PASS");
    }
}