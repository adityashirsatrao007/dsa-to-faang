"""
10 · GRAPH ALGORITHMS — BFS/DFS, topological sort (Kahn), Dijkstra, Union-Find

All are O(V+E) except Dijkstra O(E log V) with a heap, and union-find ~O(alpha).

BFS shortest path in UNWEIGHTED graph is shortest because nodes are discovered in
non-decreasing distance order (level order).  State that invariant in interviews.

DIJKSTRA greedy proof: when (d,u) is popped it is the smallest key in the heap;
because all weights are non-negative, any alternative route to u costs >= d.
"""

import heapq
from collections import deque


def bfs_shortest(graph, start, target):
    q = deque([(start, 0)])
    seen = {start}
    while q:
        node, dist = q.popleft()
        if node == target:
            return dist
        for nxt in graph.get(node, []):
            if nxt not in seen:
                seen.add(nxt)
                q.append((nxt, dist + 1))
    return -1


def topo_sort(num_nodes, edges):
    """edges: list of (from, to). Returns valid order or [] if cycle."""
    indeg = [0] * num_nodes
    adj = [[] for _ in range(num_nodes)]
    for f, t in edges:
        adj[f].append(t)
        indeg[t] += 1
    q = deque([i for i in range(num_nodes) if indeg[i] == 0])
    order = []
    while q:
        u = q.popleft()
        order.append(u)
        for v in adj[u]:
            indeg[v] -= 1
            if indeg[v] == 0:
                q.append(v)
    return order if len(order) == num_nodes else []


def dijkstra(adj_weighted, src):
    """adj_weighted: list of (neighbor, weight). Returns list of distances."""
    INF = float("inf")
    dist = [INF] * len(adj_weighted)
    dist[src] = 0
    pq = [(0, src)]
    while pq:
        d, u = heapq.heappop(pq)
        if d > dist[u]:
            continue
        for v, w in adj_weighted[u]:
            nd = d + w
            if nd < dist[v]:
                dist[v] = nd
                heapq.heappush(pq, (nd, v))
    return dist


class UnionFind:
    def __init__(self, n):
        self.parent = list(range(n))
        self.rank = [0] * n

    def find(self, x):
        if self.parent[x] != x:
            self.parent[x] = self.find(self.parent[x])   # path compression
        return self.parent[x]

    def union(self, a, b):
        ra, rb = self.find(a), self.find(b)
        if ra == rb:
            return False
        if self.rank[ra] < self.rank[rb]:
            self.parent[ra] = rb
        elif self.rank[ra] > self.rank[rb]:
            self.parent[rb] = ra
        else:
            self.parent[rb] = ra
            self.rank[ra] += 1
        return True


def num_connected(n, edges):
    uf = UnionFind(n)
    for a, b in edges:
        uf.union(a, b)
    return len({uf.find(i) for i in range(n)})


if __name__ == "__main__":
    g = {0: [1, 2], 1: [3], 2: [3], 3: []}
    assert bfs_shortest(g, 0, 3) == 2

    assert topo_sort(4, [(0, 1), (0, 2), (1, 3), (2, 3)]) == [0, 1, 2, 3]
    assert topo_sort(3, [(0, 1), (1, 2), (2, 0)]) == []      # cycle

    adj = [[(1, 1), (2, 4)], [(3, 2)], [(3, 1)], []]
    assert dijkstra(adj, 0) == [0, 1, 4, 3]

    assert num_connected(4, [(0, 1), (2, 3)]) == 2
    assert num_connected(3, [(0, 1), (1, 2)]) == 1
    print("Graph algorithms: all dry-run cases pass.")