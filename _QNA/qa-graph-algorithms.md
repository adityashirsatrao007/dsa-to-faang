<details>
<summary><b>The interviewer will ask about Graph Algorithms — the four workhorses</b></summary>

**Q: "BFS for shortest path — why does level-order give the minimum?"**
A: "BFS explores in expanding shells: all nodes at distance d are discovered before any at distance d+1 (they're enqueued while processing level d). So the FIRST time the target is enqueued (or reached) it is by the fewest edges. Complete-confident answer: 'by level, first reach = shortest.'"

**Q: "Why is BFS O(V+E) in a graph with adjacency lists?"**
A: "Each vertex enqueued once; each EDGE scanned once from its source. Total = V dequeues + E edge-examinations = O(V+E). The loops multiply only in an adjacency-MATRIX representation, which is O(V²). Name the representation — interviewers love that."

**Q: "Cycle detection — DFS coloring vs Union-Find?"**
A: "DFS: mark gray when entering, black when done; seeing a gray node (back-edge) = a cycle in a directed OR undirected graph. Union-Find: when unioning two nodes already in the same component, that edge closes a cycle (perfect for 'redundant connection' in undirected graphs). For detecting a cycle in a Directed Acyclic Graph's courses, Kahn's (topo sort returns < V nodes) is the clean BFS way."

**Q: "Dijkstra — why does it need a min-heap and why is it greedy-correct?"**
A: "The heap gives you the closest unsettled node in O(log V) — picking that node and finalizing its distance is SAFE because any alternative path to it must pass through another unsettled node that is already farther. That 'closest is finalized' is the greedy proof. After V extractions you've settled everything."

**Q: "Dijkstra fails on NEGATIVE weights — what then?"**
A: "Bellman-Ford. Relax ALL edges V-1 times — each pass guarantees one more shortest-path length is final; negative cycles detectable if a Vth relax changes anything. Dijkstra's closeness-argument breaks because a negative edge can 'shorten' a settled node afterward."

**Q: "Prim vs Kruskal for Minimum Spanning Tree?"**
A: "Both yield a valid MST. Prim grows one tree from a vertex using a min-heap on cut-edges — dense graphs. Kruskal sort all edges and Union-Find smallest-first — sparse graphs. The tell: if the problem feeds edges one-by-one (Kruskal); if closeness spread (Prim)."

</details>