/*
 * 10 · GRAPH ALGORITHMS  —  BFS / DFS / Dijkstra / topological sort / Union-Find
 *
 * THE FOUR WORKHORSES (memorize WHEN):
 *   BFS        → shortest path in UNWEIGHTED graph (queue, level counting)
 *   DFS        → reachability / connected components / cycles (stack or recursion)
 *   Topo sort  → ordering DEPENDENCIES (Kahn's: BFS on in-degree 0 nodes)
 *   Dijkstra   → shortest path WEIGHTED (min-heap of (dist, node))
 *   Union-Find → connectivity / dynamic edges (with path compression + rank)
 *
 * INTERVIEWER WILL ASK:
 *   Q: "BFS or DFS for shortest path?"  →  BFS explores level by level, so the
 *      first time you reach a node it is via a MINIMUM number of edges.
 *   Q: "Why does Dijkstra need a priority queue?"  →  greedy: always settle the
 *      closest unsettled node; without the heap, extracting the min is O(V).
 *   Q: "Why is BFS O(V+E) even with nested loops?"  →  every vertex enqueued
 *      once and every edge examined once → each edge is O(1) amortized.
 */
import java.util.*;

public class D10GraphAlgorithms {

    // ---- BFS: shortest path in an unweighted graph (grid of chars: 0 open, 1 blocked)
    public static int bfsShortest(int[][] grid, int[] src, int[] dst) {
        int R = grid.length, C = grid[0].length;
        int[][] dirs = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        Deque<int[]> q = new ArrayDeque<>();
        q.add(src);
        grid[src[0]][src[1]] = 1;                       // mark visited
        int steps = 0;
        while (!q.isEmpty()) {
            int n = q.size();
            for (int i = 0; i < n; i++) {
                int[] p = q.poll();
                if (p[0] == dst[0] && p[1] == dst[1]) return steps;
                for (int[] d : dirs) {
                    int nr = p[0] + d[0], nc = p[1] + d[1];
                    if (nr >= 0 && nr < R && nc >= 0 && nc < C && grid[nr][nc] == 0) {
                        grid[nr][nc] = 1;
                        q.add(new int[]{nr, nc});
                    }
                }
            }
            steps++;
        }
        return -1;
    }

    // ---- Union-Find with path compression + union by rank
    static class UnionFind {
        int[] parent, rank;
        UnionFind(int n) {
            parent = new int[n]; rank = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }
        int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]);   // path compression
            return parent[x];
        }
        void union(int a, int b) {
            int ra = find(a), rb = find(b);
            if (ra == rb) return;
            if (rank[ra] < rank[rb]) parent[ra] = rb;
            else if (rank[ra] > rank[rb]) parent[rb] = ra;
            else { parent[rb] = ra; rank[ra]++; }              // union by rank
        }
        boolean connected(int a, int b) { return find(a) == find(b); }
    }

    // ---- Topological sort (Kahn's algorithm, BFS on in-degree)
    public static List<Integer> topoSort(int n, List<List<Integer>> adj) {
        int[] indegree = new int[n];
        for (List<Integer> edges : adj)
            for (int v : edges) indegree[v]++;
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) if (indegree[i] == 0) q.add(i);
        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (int v : adj.get(u))
                if (--indegree[v] == 0) q.add(v);
        }
        return order;              // size < n → a cycle exists
    }

    // ---- Dijkstra: weighted shortest path from src
    public static int[] dijkstra(int n, List<List<int[]>> adj, int src) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) -> x[0] - y[0]);
        pq.add(new int[]{0, src});
        while (!pq.isEmpty()) {
            int[] top = pq.poll();
            int d = top[0], u = top[1];
            if (d != dist[u]) continue;                       // stale entry
            for (int[] e : adj.get(u)) {
                int v = e[0], w = e[1];
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.add(new int[]{dist[v], v});
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        // BFS on a grid: (0,0) → (2,2)
        int[][] grid = {
            {0, 0, 0},
            {1, 1, 0},
            {0, 0, 0}
        };
        assert bfsShortest(grid, new int[]{0, 0}, new int[]{2, 2}) == 4;
        System.out.println("BFS shortest path = " + 4);

        UnionFind uf = new UnionFind(6);
        uf.union(1, 2); uf.union(2, 3); uf.union(4, 5);
        assert uf.connected(1, 3) && !uf.connected(1, 4);
        uf.union(3, 4);
        assert uf.connected(1, 5);
        System.out.println("Union-Find connectivity ✓");

        // topo-sort for courses: 1 requires 0 ; 3 requires 1 ; etc.
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < 4; i++) adj.add(new ArrayList<>());
        adj.get(0).add(1); adj.get(1).add(2); adj.get(2).add(3);
        List<Integer> ord = topoSort(4, adj);
        assert ord.size() == 4;                                // no cycle
        System.out.println("topo order = " + ord);

        // Dijkstra
        List<List<int[]>> g = new ArrayList<>();
        for (int i = 0; i < 4; i++) g.add(new ArrayList<>());
        g.get(0).add(new int[]{1, 1}); g.get(0).add(new int[]{2, 4});
        g.get(1).add(new int[]{2, 2}); g.get(1).add(new int[]{3, 6});
        g.get(2).add(new int[]{3, 1});
        int[] d = dijkstra(4, g, 0);
        System.out.println("dijkstra dist to 3 = " + d[3]);
        assert d[3] == 4;                                      // 0→1→2→3 = 1+2+1

        System.out.println("D10 PASS");
    }
}