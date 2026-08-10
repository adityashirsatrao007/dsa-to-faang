# 07 · Graph Algorithms — BFS/DFS, Dijkstra, Topological Sort, MST

> The algorithms you run **on** graphs. The data-structure module (`_DATA-STRUCTURES/08-graphs.md`) teaches modeling; this one teaches the four workhorses and their complexity derivations. Google's on-sites are basically "model it, then run the right algorithm."

---

## 1. The four workhorses (when + complexity)

| Algorithm | Use | Time | Space |
|-----------|-----|------|-------|
| **BFS** | shortest path (unweighted), level order | O(V+E) | O(V) queue |
| **DFS** | reachability, components, cycles, all paths | O(V+E) | O(V) stack/recursion |
| **Topological Sort** (Kahn) | ordering dependencies | O(V+E) | O(V) |
| **Dijkstra** | shortest path (weighted, non-negative) | O(E log V) | O(V) |

> **The universal O(V+E) derivation (memorize the sentence):**
> *"Each vertex is visited once — V visits. Each visit touches its neighbors, and the sum of all degrees is 2E for undirected graphs — so total work is O(V+E)."*

---

## 2. BFS — shortest path and its proof

```python
from collections import deque
def bfs(start, graph):
    dist = {start: 0}
    q = deque([start])
    while q:
        u = q.popleft()
        for v in graph.get(u, []):
            if v not in dist:
                dist[v] = dist[u] + 1
                q.append(v)
    return dist
```
**Why BFS gives shortest path in unweighted graphs:** nodes enter the queue in non-decreasing distance order. When we first *discover* a node it is at the minimum possible distance — because anything longer would already have been discovered via a shorter route. *(This is the invariant to state.)*

**Dry run** `graph={0:[1,2],1:[3],2:[3],3:[]}, start=0`:
| pop | neighbors | dist added |
|-----|-----------|-----------|
| 0   | 1→d1, 2→d1 | {0:0,1:1,2:1} |
| 1   | 3→d2 | {3:2} |
| 2   | 3 (already) | — |
| 3   | — | done |

---

## 3. DFS — reachability, components, cycles

**Recursive (recursion = trust the tree):**
```python
def dfs(u, graph, seen):
    seen.add(u)
    for v in graph.get(u, []):
        if v not in seen:
            dfs(v, graph, seen)
```
- **For cycle detection in directed graph:** keep a `visiting` (gray) stack — if you hit a node that's currently on the recursion path → back edge → cycle. O(V+E).
- **Grid components (Number of Islands)** — DFS over cells with a "sink" trick. (See data-structure module.)

**Iterative DFS (avoid stack overflow for deep graphs):**
```python
def dfs_iter(start, graph):
    seen, st = set(), [start]
    while st:
        u = st.pop()
        if u in seen: continue
        seen.add(u)
        for v in graph.get(u, []):
            if v not in seen: st.append(v)
    return seen
```

---

## 4. Topological Sort via Kahn (BFS on in-degrees)

**Use when:** "finish all courses / order of tasks / dependency chains."

```python
from collections import deque
def topoSort(numCourses, prerequisites):
    indeg = [0]*numCourses
    adj = [[] for _ in range(numCourses)]
    for a, b in prerequisites:
        adj[b].append(a); indeg[a] += 1
    q = deque([i for i in range(numCourses) if indeg[i] == 0])
    order = []
    while q:
        u = q.popleft(); order.append(u)
        for v in adj[u]:
            indeg[v] -= 1
            if indeg[v] == 0: q.append(v)
    if len(order) != numCourses: return []   # cycle!
    return order
```
**Complexity O(V+E):** each vertex enqueued once when its indegree hits 0, each edge processed once when relaxing neighbors.
**Cycle detection added:** if `len(order) < V`, a cycle exists (nodes never reach indegree 0).

---

## 5. Dijkstra — the weighted shortest path (with the proof of greediness)

```python
import heapq
def dijkstra(adj, src):
    dist = [float('inf')]*len(adj); dist[src] = 0
    pq = [(0, src)]
    while pq:
        d, u = heapq.heappop(pq)
        if d > dist[u]: continue                 # stale entry
        for v, w in adj[u]:
            nd = d + w
            if nd < dist[v]:
                dist[v] = nd
                heapq.heappush(pq, (nd, v))
    return dist
```
**Dry run** on
```
0 --1-- 1
|       |
4       2
|       |
2 ---1-- 3
edges: 0-1:1, 0-2:4, 1-3:2, 2-3:1
```
| step | pq            | dist        |
|------|---------------|-------------|
| 0    | (0,0)         | 0:0,1:∞,2:∞,3:∞ |
| pop 0 | (1,1),(4,2) | dist[1]=1, dist[2]=4 |
| pop 1 | (3,3),(4,2) | dist[3]=3 |
| pop 3 | (4,2)        | skip (3>1 for 1? no fresh) |
| pop 2 | try 3 via 2: 4+1=5 >3 skip | final: 0,1,4,3 |

**Why we can finalize a popped node (the greedy proof):** when `(du, u)` is popped it's the smallest key in the heap, and all edge weights are non-negative, so any alternative path to `u` is ≥ `du`. Therefore dist[u] is final at pop time. **→ O(E log V)** (each edge may push once).

**When NOT Dijkstra:** negative weights (needs Bellman-Ford O(VE)), or all edges weight 1 (BFS is O(V+E) — faster).

---

## 6. Minimum Spanning Tree (the rarer endpoint)

Two algorithms, one use-case ("connect everything with min total weight"):

1. **Prim:** start from a node, repeatedly add the cheapest edge into the tree from unvisited nodes. O(E log V) with heap.
2. **Kruskal:** sort all edges by weight; union-find to add only edges that don't create cycles, until V-1 edges. Complexity **O(E log E)** (dominated by the sort). The union-find ops are near-O(1).

**Interview note:** MST is asked less often; if they ask, name both and give the sort bound. *"Kruskal sorts edges — O(E log E) — then union-find keeps it near-linear for the rest."*

---

## 7. The "which algorithm" final decision table

```
Line 1:  unweighted, shortest path?        -> BFS (O(V+E))
Line 2:  weighted non-negative, shortest?  -> Dijkstra (O(E log V))
Line 3:  ordering / prerequisites?         -> Topological sort (Kahn)
Line 4:  connectivity / components?        -> DFS / BFS / Union-Find
Line 5:  negative weights?                 -> Bellman-Ford (O(VE))
Line 6:  MST?                              -> Kruskal / Prim
Line 7:  all paths / permutations?         -> DFS + backtrack
```

---

## 8. Interview talk-track (weighted shortest path)

> "I'll model cities as nodes and roads as weighted edges, then run Dijkstra from the source. The heap holds tentative distances; every pop is final because weights are non-negative, and each edge relaxes at most once — giving O(E log V). Let me dry-run on this small graph."

---

**Next:** [`08-sorting-searching.md`](08-sorting-searching.md)