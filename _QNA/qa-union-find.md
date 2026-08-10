<details>
<summary><b>The interviewer will ask about Union-Find — connectivity near O(1)</b></summary>

**Q: "What problem is Union-Find the natural fit for?"**
A: "Dynamic connectivity: 'do these two belong to the same component?' where components GROW by union operations. Classic: Number of Provinces, Accounts Merge, Redundant Connection, Number of Connected Components, MST (Kruskal). It answers 'connected?' in near-O(1) amortized."

**Q: "Explain path compression and union by rank — why do both matter?"**
A: "Path compression: during find, point every node on the path straight at the root — flats the tree so future finds are O(1). Union by rank: attach the *shorter* tree under the taller, keeping height logarithmic. Together they reach the near-constant amortized bound (inverse-Ackermann)."

**Q: "What does the array represent?"**
A: "parent[i] = i means i is a root; otherwise parent[i] points up the tree. find walks up until parent[x] == x. The array IS the forest — no Node objects needed. That 5-line core is why it's so interviewable."

**Q: "Take the union of two sets — what do you actually change?"**
A: "Only the root of the smaller tree points to the root of the bigger one. You never splice internal nodes — that's what keeps amortized cost near O(1). Pointing the shorter under the taller is union by rank."

**Q: "Accounts Merge or Number of Provinces — why Union-Find over BFS?"**
A: "BFS counts components in O(V+E) but needs the full adjacency built first — expensive when edges arrive dynamically. Union-Find adds edges one at a time and queries connectivity instantly, which mirrors how these problems actually present (pairwise relationships)."

</details>