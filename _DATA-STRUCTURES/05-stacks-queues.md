# 05 · Stacks & Queues — LIFO/FIFO and the monotonic-stack superpower

> Stacks answer "most recent first" questions (parsing, recursion, undo). Queues answer "in order" questions (BFS). The **monotonic stack** is the hardest-but-most-asked trick here — it converts many O(n²) "next greater element" problems into O(n).

---

## 1. INTUITION — the two mental models

- **Stack = a pile of plates.** You only see the top. Last In, First Out (**LIFO**).
- **Queue = a checkout line.** First In, First Out (**FIFO**).

**When interviewers give you one, they want you to spot the ordering metaphor.**
- "balanced parentheses", "reverse polish", "most recent", "backtrack", "min so far in a sequence" → **stack**.
- "level order", "shortest path in unweighted graph", "first come first served", "schedule order" → **queue**.

**Interview axiom:** if a problem's state is nested/recursive and you think "I need to remember what I was doing before", that's a stack.

---

## 2. Complexities (derived)

| Op | Stack | Queue | Derivation |
|----|-------|-------|-----------|
| push/enqueue | O(1) | O(1) | add to top/back of array or pointer |
| pop/dequeue | O(1) | O(1) | remove top / advance front pointer |
| peek | O(1) | O(1) | look at top/front |
| search | O(n) | O(n) | must dig |
| size | O(1) | O(1) | track counter |

**Under the hood:** using a dynamic array → amortized O(1) push (see complexity-mastery). Using a linked implementation → O(1) constant but node overhead. Interesting follow-up: *"A stack over an array is O(1); over a linked list it is also O(1)."*

---

## 3. The core stack problems (the ones that repeat forever)

### 3.1 Balanced parentheses (parity + nesting)
```python
def isValid(s):
    st, pair = [], {')':'(', ']':'[', '}':'{'}
    for c in s:
        if c in pair:
            if not st or st.pop() != pair[c]:
                return False
        else:
            st.append(c)
    return not st
```
Dry run `"({[]})"`: push `(` `{` `[`; on `]` pop `[`✓; on `}` pop `{`✓; on `)` pop `(`✓; stack empty → **True**. Complexity: O(n), O(n).

### 3.2 Min Stack (the "track an extra state" trick)
Keep a **parallel stack of current minimums**:
```python
stack, min_stack = [], []
push(x):  stack.append(x)
          if not min_stack or x <= min_stack[-1]: min_stack.append(x)
pop():    if stack.pop() == min_stack[-1]: min_stack.pop()
getMin(): return min_stack[-1]
```
All ops O(1) time, O(n) space. The trick = **"state at each moment carried alongside"** — a pattern reused in many problems.

### 3.3 Implement Queue using Stacks (the "two-stack" trick)
Stack A holds "push" order; on pop, if stack B empty, pour all of A into B (reverses), then pop from B top = oldest.
- **Amortized cost:** each element moves between stacks once → O(1) amortized per op, O(n) space.
- *Talk: "Each element is inserted once, moved at most once, popped once — 3 O(1) ops, so amortized O(1)."* This is the amortized-analysis conversation rehearsed.

---

## 4. THE MONOTONIC STACK — the algorithm people actually struggle with

**Problem class:** "next greater / next smaller element to the right/left" for every index.

```
arr:   [4, 6, 3, 2, 8, 1]
NGE:   [6, 8, 8, 8, -1, -1]
```
Brute: for each index scan right = **O(n²)**.

**O(n) with a decreasing stack:**
```python
def nextGreater(arr):
    res = [-1]*len(arr)
    st = []                      # indices, values decreasing bottom→top
    for i, x in enumerate(arr):
        while st and arr[st[-1]] < x:
            res[st.pop()] = x    # x is the next greater for all below
        st.append(i)
    return res
```
**WHY it's O(n):** each index pushed once and popped once → total ≤ 2n.

**Dry run** `[4, 6, 3, 2, 8, 1]`:

| i | x | while (top < x) pops → assign | stack after |
|---|----|-------------------------------|-------------|
| 0 | 4 | none | [0] |
| 1 | 6 | pop 0 → res[0]=6 | [1] |
| 2 | 3 | none | [1,2] |
| 3 | 2 | none | [1,2,3] |
| 4 | 8 | pop 3→res[3]=8; pop2→res[2]=8; pop1→res[1]=8 | [4] |
| 5 | 1 | none | [4,5] |

**res = [6,8,8,8,-1,-1]** ✓

**Intuition for the stack:** the stack keeps indices of elements *waiting* for their next greater, ordered so the smallest candidates are on top. When a bigger `x` arrives, it answers *everyone* smaller than it, popping them. Elements that survive to the end get -1.

**Related variants (all O(n) with a tweak):**
- Next smaller element → flip `<` to `>`.
- Previous greater / previous smaller → iterate right-to-left (or check left neighbor).
- Largest Rectangle in Histogram → monotonic increasing stack, pop computes area `height[pop] * (i - stack_top - 1)`.
- Daily Temperatures → same as NGE but store **distance**.

---

## 5. Queue depth-first: where queues appear in interviews

- **BFS on trees/graphs** — the single biggest use (see tree and graph modules).
- **Level-order traversal** — pops level by level.
- **Implement Stack using Queues** — rotate queue so the back is front.
- **Sliding window maximum (deque)** — see sliding-window module: a **deque** keeping candidate maxima with indices; amortized O(n).

---

## 6. Interview talk-track (monotonic stack)

> "A naive solution scans right for each element — that's O(n²). But I notice each element only cares about the *nearest* greater element on a correct side, and unmet candidates form a monotonic sequence. If I keep a stack of indices whose values are decreasing, then when a bigger value arrives it resolves all smaller tops it can see. Each index enters and leaves the stack once, so the total is O(n), O(n) space. Let me walk through [4,6,3,2,8,1]..."

---

**Practice:** question-bank stacks & queues · **Next:** [`06-heaps.md`](06-heaps.md)