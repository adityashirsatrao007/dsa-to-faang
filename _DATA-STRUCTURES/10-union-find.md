# 10 · Union-Find (Disjoint Set) — connectivity in near-O(1)

> Union-Find answers one question fast: **"are two items in the same connected group?"** Used for graph connectivity, accounts merge, redundant connections, Kruskal's MST. Amazingly, with two optimizations it becomes effectively constant time.

---

## 1. INTUITION — the "disjoint sets" model

Think of *groups*. Each element points (directly or eventually) to a **root/representative**.

```
Group of {1,2,3}:  parent[1]=1  parent[2]=1  parent[3]=1
Group of {4,5}:    parent[4]=4  parent[5]=4

find(3) → 1        find(5) → 4        groups are different → not connected
union(1,4) merges → new root for all
```

Two operations:
- `find(x)` — which group does x belong to? (walk parent pointers to root)
- `union(a,b)` — merge a's group with b's group.

---

## 2. Implementation and the two magic optimizations

```python
parent = list(range(n))
rank = [0]*n

def find(x):
    if parent[x] != x:
        parent[x] = find(parent[x])     # PATH COMPRESSION: flatten tree
    return parent[x]

def union(a, b):
    ra, rb = find(a), find(b)
    if ra == rb: return False            # already same group
    if rank[ra] < rank[rb]:
        parent[ra] = rb
    elif rank[ra] > rank[rb]:
        parent[rb] = ra
    else:
        parent[rb] = ra; rank[ra] += 1   # UNION BY RANK: keep trees short
    return True
```

| Optimization | Effect | Complexity |
|--------------|--------|-----------|
| (none) pure parent-walk | worst O(n) per find | O(n) |
| union by rank only | tree height ≤ log n | O(log n) per op |
| path compression only | amortized nearly O(1) | O(α(n)) |
| **both** | **inverse Ackermann α(n) ≈ ≤ 4 for any practical n** | **O(α(n)) ≈ O(1)** |

**Derivation talk:** *"Path compression flattens the tree as we walk, and union-by-rank keeps height logarithmic; together, the sum of work over m operations is near-linear, giving the inverse-Ackermann bound — effectively constant."*

---

## 3. DRY RUN — `union(1,2), union(2,3), union(4,5), union(3,4)` on n=6

| op | parent after | roots |
|----|--------------|-------|
| init | [0,1,2,3,4,5] | each own |
| u(1,2) | [0,1,1,3,4,5] | 1 |
| u(2,3) | [0,1,1,1,4,5] | 1 (find(2)=1→union 1&3) |
| u(4,5) | [0,1,1,1,4,4] | 4 |
| u(3,4) | [0,1,1,1,4,4]? find(3)=1, find(4)=4 → parent[4]=1 or parent[1]=4 depending on rank | all merge → root e.g. 1 |

**find(5):** 5→4→(compression)→1. All six now connected.

---

## 4. WHEN to use Union-Find (decision signals)

| Signal | Example | Why Union-Find |
|--------|---------|----------------|
| "same group / connected / province" | Number of Provinces | connectivity query |
| "merge accounts by shared email" | Accounts Merge | group emails |
| "add edge, detect cycle" | Redundant Connection, Course Schedule II | cycle = union that fails |
| "minimum spanning tree" | Kruskal's | sort edges, union until connected |
| "number of islands after floods" | dynamic grids | count distinct roots + decrement on merge |

**Alternative:** BFS/DFS gives components in O(V+E) but rebuilds everything for dynamic updates. Union-Find handles incremental unions cheaply.

---

## 5. 0 → OPTIMAL: "Accounts Merge"

**Problem:** list of `[name, email1, email2...]`; merge accounts sharing any email.

- **v0 naive:** compare every pair's email sets → O(n² × L).
- **v1 graph/DFS:** build email → account edges, find connected components. O(n·L).
- **v2 Union-Find:** index each email to an account; union accounts sharing emails.
```
email_map: email -> account_id
for each account, for each email:
    if email already seen: union(account_id, seen[email])
    else: seen[email] = account_id
then group accounts by root, collect emails, sort.
```
**Complexity:** O(total emails × α) ≈ O(total emails), plus sorting per group. Space O(total emails).

---

## 6. Interview talk-track

> "I need to merge groups of accounts that share emails, so I'll use a disjoint set. Each account is a node; emails map to an account. If an email was already mapped to a different account, I union those accounts. Find with path compression is effectively O(1); building all unions is linear in the total number of emails. Then I collect each root's emails and sort."

---

**Next:** back to [README](../README.md) · **Algorithms next:** [`../_ALGORITHMS/01-two-pointers.md`](../_ALGORITHMS/01-two-pointers.md)