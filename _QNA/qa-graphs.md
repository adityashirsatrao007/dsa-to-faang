<details>
<summary><b>The interviewer will ask about Graphs — Google's favorite domain</b></summary>

**Q: "How do you model a problem as a graph?"**
A: "Find the NODES (states/positions) and the EDGES (legal moves/transitions). Number of Islands: each '1' cell is a node, adjacency is a neighbor edge. Word Ladder: words are nodes, edges between words differing by one letter. Naming nodes and edges first is 80% of graph problems."

**Q: "BFS vs DFS — how do you choose?"**
A: "BFS (queue) if you need SHORTEST path in an unweighted graph, or anything by *level*. BFS explores in expanding shells, so the first time you reach a target it is via fewest edges. DFS (stack/recursion) for reachability, connected components, cycles, topological order, and when every path must be fully explored (backtracking)."

**Q: "Why is BFS O(V + E) — isn't there a nested loop?**"
A: "Each vertex is enqueued exactly once, and each edge is examined exactly once (from its endpoint). So V enqueues + E scans = O(V+E). The fan-out loop isn't nested per-vertex in the costly sense — the sums, not products."

**Q: "What is topological sort and how does Kahn's algorithm work?"**
A: "An ordering where every node comes after all its dependencies. Kahn's: compute in-degrees, put all 0-in-degree nodes in a queue, pop → 'schedule', decrement its neighbors' in-degrees, enqueue newly-zeroed ones. Result size < V ⟹ a cycle exists. It's BFS shaped — that's why I mentioned it under BFS."

**Q: "Dijkstra vs BFS for shortest path?"**
A: "BFS only counts edges (unweighted or uniform). Dijkstra handles WEIGHTS via a min-heap, always expanding the closest unsettled node — a greedy that's provably correct for non-negative weights. If weights are all 1, BFS is simply Dijkstra's special case in O(V+E)."

**Q: "Union-Find vs DFS counting islands?"**
A: "Both find components. DFS/BFS does a static-reachability sweep in O(V+E). Union-Find shines with DYNAMIC edges ('do A and B connect after adding these links?') with near-O(1) amortized ops. 'Number of Provinces' is usually DFS; 'Dynamic connectivity / accounts merge' begs for Union-Find."

</details>