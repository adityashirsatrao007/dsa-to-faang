/*
 * 19 · GRID & GRAPH CLASSICS  —  islands, max area, clone graph, word ladder
 *
 * The four graph questions that recur: count islands (flood fill), max island
 * area, clone a possibly-cyclic graph, and shortest transform ("word ladder").
 * They share the same skeleton: pick a traversal (BFS for levels/steps, DFS for
 * reachability/area), track visited, pass state (component id, area, distance).
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Why can you 'sink' the island (mark '0') instead of a visited set?"
 *      → the grid cells ARE the graph nodes; destroying an island permanently
 *        excludes it from later counts — O(1) space, no parallel structure.
 *   Q: "Clone Graph — why the map from original→clone BEFORE recursing?"
 *      → graphs are cyclic; memoizing the clone as you first meet a node stops
 *        infinite recursion and reuses one clone per original.
 *   Q: "Word Ladder — why BFS not DFS?"  → each step adds one letter; the
 *        first time you reach target via BFS is the FEWEST steps (unweighted
 *        shortest path = level count).
 */
import java.util.*;

public class D19GridAndGraph {

    // ---- Number of Islands (grid flood fill, DFS) ----
    public static int numIslands(char[][] g) {
        int n = 0, R = g.length, C = g[0].length;
        for (int i = 0; i < R; i++)
            for (int j = 0; j < C; j++)
                if (g[i][j] == '1') { n++; sink(g, i, j); }
        return n;
    }

    private static void sink(char[][] g, int i, int j) {
        if (i < 0 || j < 0 || i >= g.length || j >= g[0].length || g[i][j] != '1') return;
        g[i][j] = '0';
        sink(g, i + 1, j); sink(g, i - 1, j); sink(g, i, j + 1); sink(g, i, j - 1);
    }

    // ---- Max Area of Island ----
    public static int maxAreaIsland(int[][] g) {
        int best = 0;
        for (int i = 0; i < g.length; i++)
            for (int j = 0; j < g[i].length; j++)
                if (g[i][j] == 1) best = Math.max(best, area(g, i, j));
        return best;
    }

    private static int area(int[][] g, int i, int j) {
        if (i < 0 || j < 0 || i >= g.length || j >= g[i].length || g[i][j] != 1) return 0;
        g[i][j] = 0;
        return 1 + area(g, i + 1, j) + area(g, i - 1, j) + area(g, i, j + 1) + area(g, i, j - 1);
    }

    // ---- Clone Graph (may be cyclic) ----
    static class Node {
        int val;
        List<Node> neighbors = new ArrayList<>();
        Node(int v) { val = v; }
    }

    public static Node cloneGraph(Node src) {
        return cg(src, new HashMap<>());
    }

    private static Node cg(Node n, Map<Node, Node> seen) {
        if (n == null) return null;
        if (seen.containsKey(n)) return seen.get(n);      // cycle guard + reuse
        Node copy = new Node(n.val);
        seen.put(n, copy);
        for (Node nb : n.neighbors) copy.neighbors.add(cg(nb, seen));
        return copy;
    }

    // ---- Word Ladder (shortest transform, BFS levels) ----
    public static int ladderLength(String begin, String end, List<String> wordList) {
        Set<String> words = new HashSet<>(wordList);
        if (!words.contains(end)) return 0;
        ArrayDeque<String> q = new ArrayDeque<>();
        q.add(begin);
        int steps = 1;
        while (!q.isEmpty()) {
            int sz = q.size();
            for (int k = 0; k < sz; k++) {
                String cur = q.poll();
                char[] cs = cur.toCharArray();
                for (int i = 0; i < cs.length; i++) {
                    char orig = cs[i];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == orig) continue;
                        cs[i] = c;
                        String nxt = new String(cs);
                        if (nxt.equals(end)) return steps + 1;
                        if (words.remove(nxt)) q.add(nxt);
                    }
                    cs[i] = orig;
                }
            }
            steps++;
        }
        return 0;
    }

    public static void main(String[] args) {
        assert numIslands(new char[][]{
            {'1','1','0','0'}, {'1','1','0','0'}, {'0','0','1','0'}, {'0','0','0','1'}
        }) == 3;

        assert maxAreaIsland(new int[][]{
            {0,0,1,0,0,0,0,1,0,0,0,0,0},
            {0,0,0,0,0,0,0,1,1,1,0,0,0},
            {0,1,1,0,1,0,0,0,0,0,0,0,0},
            {0,1,0,0,1,1,0,0,1,0,1,0,0},
            {0,1,0,0,1,1,0,0,1,1,1,0,0},
            {0,0,0,0,0,0,0,0,0,0,1,0,0},
            {0,0,0,0,0,0,0,1,1,1,0,0,0},
            {0,0,0,0,0,0,0,1,1,0,0,0,0}
        }) == 6;

        Node a = new Node(1), b = new Node(2), c = new Node(3);
        a.neighbors.add(b); a.neighbors.add(c); b.neighbors.add(a); c.neighbors.add(a);
        Node ca = cloneGraph(a);
        assert ca != a && ca.val == 1 && ca.neighbors.size() == 2
            && ca.neighbors.get(0) != b && ca.neighbors.get(0).neighbors.get(0) == ca;

        assert ladderLength("hit", "cog",
            List.of("hot","dot","dog","lot","log","cog")) == 5;   // hit→hot→dot→dog→cog

        System.out.println("numIslands(4x4) = 3, maxAreaIsland = 6");
        System.out.println("cloneGraph(cyclic) distinct ✓, ladderLength(hit→cog) = 5");
        System.out.println("D19 PASS");
    }
}