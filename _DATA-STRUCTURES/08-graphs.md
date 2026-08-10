# 08 · Graphs — model ANY problem as a graph (Google's love)

> Google interviews are famous for graph problems. The single most valuable skill: **translating an English problem into nodes + edges**, then choosing BFS/DFS/topological-sort/union-find/Dijkstra. Once modeled, solutions become mechanical.

---

## 1. INTUITION — what IS a graph?

Nodes (vertices) + edges connecting them. Problems disguised as graphs:

| English problem | Node | Edge |
|-----------------|------|------|
| "island of 1s in a grid" | each cell | 4-neighbor adjacency |
| "courses, prerequisites" | course | dependent-on |
| "friend connections" | person | friendship |
| "city roads / flight costs" | city | road with weight |
| "word transformation rules" | word | one-letter-differ |
| "state of a puzzle (LC 773)" | board config | one-move |

```
Graph (undirected):         Directed graph (cyclic→acyclic):
  A ── B ── D                  A → B → D
  │    │                      ↓    ↑     (A→C→B→D, no cycle here? D has no out)
  C ── E                      C ──→
```

---

## 2. Representations — space & choice

| Rep | Space | Lookup | Notes |
|-----|-------|--------|-------|
| Adjacency matrix `n×n` | O(n²) | O(1) | good for dense/small; bad for big |
| Adjacency list `{u:[v,...]}` | O(V+E) | O(deg) | **default choice** |
| Edge list | O(E) | slow | used then sorted/kruskal |

**Say it out loud:** *"I'll use an adjacency list — O(V+E) space, each node stores its neighbors — because it matches how I traverse."*

---

## 3. BFS vs DFS — WHEN and COMPLEXITY (the two big questions)

| | BFS | DFS |
|--|-----|-----|
| Tool | **queue (FIFO)** | **stack / recursion** |
| Discovery order | level by level | go deep, then backtrack |
| Best for | shortest path in unweighted, level info, "minimum steps" | reachability, all paths, cycles, topological, components |
| Space | O(width) queue | O(depth) stack/recursion |
| Time both | **O(V + E)** | **O(V + E)** |

> **The O(V+E) derivation (say this!):** *"Each node is visited once — that's V visits. For each visit we scan its neighbors once — total work over all nodes equals the sum of degrees = 2E for undirected, E for directed. So O(V + E)."*

### BFS for shortest path (unweighted) — level counting
```python
from collections import deque
def bfs(start, target):
    q = deque([(start, 0)]); seen = {start}
    while q:
        node, d = q.popleft()
        if node == target: return d
        for nxt in graph[node]:
            if nxt not in seen:
                seen.add(nxt); q.append((nxt, d+1))
    return -1
```
**Why BFS finds shortest:** when you first reach a node you take the fewest edges possible — nodes are discovered in non-decreasing distance order. Level = distance.

### DFS (recursive) for reachability / counting components
```python
def dfs(node):
    seen.add(node)
    for nxt in graph[node]:
        if nxt not in seen: dfs(nxt)
```

### Grid → implicit graph (Number of Islands pattern)
```python
def numIslands(grid):
    def dfs(i, j):
        if i < 0 or j < 0 or i >= len(grid) or j >= len(grid[0]) or grid[i][j] != '1':
            return
        grid[i][j] = '0'                       # sink the island (mark visited)
        for di, dj in ((1,0),(-1,0),(0,1),(0,-1)):
            dfs(i+di, j+dj)
    count = 0
    for i in range(len(grid)):
        for j in range(len(grid[0])):
            if grid[i][j] == '1':
                count += 1; dfs(i, j)
    return count
```
Time O(rows×cols) (each cell touched once), space O(rows×cols) worst for recursion. **Module pattern:** every unvisited land cell starts a DFS that claims the whole island.

---

## 4. Topological Sort (ordering dependencies)

**Use when:** problem says "order", "dependencies", "prerequisites", "schedule courses".

### Kahn's algorithm (BFS + in-degree)
```
1. compute in-degree of every node
2. queue all in-degree 0 nodes
3. repeatedly pop u; decrease in-degree of each v in adj[u]; push v if reaches 0
4. result length == V ? order : there was a cycle
```
**Dry run** `courses: [0:1, 0:2, 1:3, 2:3]`:
| step | queue | in-degrees | popped |
|------|-------|------------|--------|
| init | [0] | 0:0,1:1,2:1,3:2 | — |
| pop 0 | [1? no; 2:1→0 → push 2] | 1:1,2:0,3:2 | 0 |
| pop 2 | push 3 (2→0) | 1:1,3:1 | 0,2 |
| pop 1 | 3:0 push 3 | 3:0 | 0,2,1 |
| pop 3 | [] | — | 0,2,1,3 |

Valid order `[0,2,1,3]`. **O(V+E)** time, O(V) space.
- *Detect cycle:* if result has fewer nodes than V → cycle. Also used for "can finish all courses".

---

## 5. Shortest path in weighted graph → Dijkstra

```python
import heapq
def dijkstra(graph, src):
    dist = {v: float('inf') for v in graph}; dist[src] = 0
    pq = [(0, src)]
    while pq:
        d, u = heapq.heappop(pq)
        if d > dist[u]: continue                  # stale entry
        for v, w in graph[u]:
            if dist[u] + w < dist[v]:
                dist[v] = dist[u] + w
                heapq.heappush(pq, (dist[v], v))
    return dist
```
- **WHY O(E log V):** each edge relaxes at most once → E pushes; heap ops O(log V); plus settle. So O(E log V).
- **The greedy argument:** once popped, distance is *final* because all weights non-negative — any other route is longer.
- *Never use Dijkstra with negative weights (Bellman-Ford instead).*

---

## 6. Union-Find (Disjoint Set) — for connectivity

Detailed module [`10-union-find.md`](10-union-find.md). Quick ref:
```python
parent = list(range(n))
def find(x):
    while parent[x] != x:
        parent[x] = parent[parent[x]]   # path compression
        x = parent[x]
    return x
def union(a, b):
    ra, rb = find(a), find(b)
    if ra != rb: parent[ra] = rb
```
Nearly **O(α(n)) ≈ O(1)** amortized. Great for: Number of Provinces, Accounts Merge, Redundant Connection, "same group" problems.

---

## 7. WHICH graph algorithm? — decision flow (interview gold)

```
Is it a graph problem?  (dependencies / adjacency / grid-map / transformations?)
│
├─ Shortest path, unweighted ......... BFS (level count)
├─ Shortest path, weighted ............ Dijkstra (or Bellman-Ford if negatives)
├─ Ordering / prerequisites ........... Topological sort (Kahn)
├─ Reachability / components / cycles . DFS (recursion) or iterative
├─ "Minimum steps to transform" ....... BFS on states
├─ Connectivity / same-set groups ..... Union-Find
└─ All paths / permutations on graph .. DFS + backtracking
```

---

## 8. Interview talk-track (graph)

> "Let me model this as a graph: each course is a node, and a prerequisite is a directed edge. I need an order where every edge points forward — that's a topological sort. I'll compute in-degrees, start from all zero-in-degree nodes, and process with a queue; if I can't visit all V nodes there's a cycle, so it's impossible. Complexity: each edge and vertex handled once — O(V + E) time, O(V) space for the adjacency list and in-degree array."

---

**Diagrams:** [`../_DIAGRAMS/bfs-dfs.excalidraw`](../_DIAGRAMS/bfs-dfs.excalidraw) · **Next:** [`09-trie.md`](09-trie.md)