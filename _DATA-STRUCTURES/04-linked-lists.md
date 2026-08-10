# 04 · Linked Lists — pointer chess, slow-fast, references

> Linked lists test three things: **pointer hygiene** (never lose the next pointer), **slow-fast traversal**, and **recursive thinking** (a list is `head + rest`). Amazon/Microsoft love them because they are fiddly and easy to fumble.

---

## 1. INTUITION — why do they exist?

A linked list trades away O(1) random access to gain **O(1) insert/delete at a known position**.

```
Array:      [0][1][2][3]   arr[2] = O(1)  ·  insert@0 = O(n)  (shift)
Linked:     head->[1]->[2]->[3]->null      walk to node = O(n)  ·  splice = O(1)
```

**Interview meta-point:** linked lists are rarely the *best* production structure — but interviewers use them because they are 80% about careful pointer manipulation and drawing, which you cannot fake.

---

## 2. Complexities (derived, not memorized)

| Op | Complexity | Why |
|----|-----------|-----|
| Access i-th | O(n) | must walk from head |
| Search | O(n) | walk until found |
| Insert at head | O(1) | just re-point head |
| Insert at tail (no tail pointer) | O(n) | walk to end |
| Delete node (given pointer) | O(1) | re-point prev -> next |
| Find middle | O(n) | slow/fast: fast 2, slow 1 |
| Reverse | O(n) | single pass re-pointing |
| Detect cycle | O(n) | Floyd's: fast 2, slow 1 |

**Space:** O(n) total, O(1) extra for most operations (recursion adds O(n) stack).

---

## 3. THE THREE SUPER-TRICKS

### Trick 1 — Dummy / sentinel head
```python
dummy = Node(0); dummy.next = head
# operate on dummy.next ... never special-case "removing the head"
```

### Trick 2 — Slow & Fast pointer
```
head:  1 -> 2 -> 3 -> 4 -> 5 -> null
step0: s=1 f=1
step1: s=2 f=3
step2: s=3 f=5   <- fast.next is None -> slow=3 = MIDDLE  (correct)
```
- **Middle element:** fast moves 2, slow moves 1. When fast exhausts, slow is at mid. O(n), no length needed.
- **Cycle detection (Floyd's):** *"If a cycle exists, fast loops and slowly closes the gap; each iteration the distance between them shrinks by 1, so they must meet. O(n) time, O(1) space."*

### Trick 3 — Reverse in place (the rite of passage)
```python
def reverse(head):
    prev, cur = None, head
    while cur:
        nxt = cur.next     # save next BEFORE breaking the link
        cur.next = prev
        prev = cur; cur = nxt
    return prev
```
> **Golden rule: always save `nxt` first.** Losing it is the #1 linked-list bug.

---

## 4. 0 -> OPTIMAL: "Reverse Linked List" (iterative vs recursive)

**v0 Iterative (O(1) space).** Dry run `1 -> 2 -> 3 -> null`:

| step | cur | prev | after flip                              |
|------|-----|------|-----------------------------------------|
| start| 1   | None | 1 -> None                               |
| 1    | 2   | 1    | 1 -> null, 2 -> 1                       |
| 2    | 3   | 2    | 2 -> 1, 3 -> 2                          |
| 3    | None| 3    | 3 -> 2 -> 1 -> null  (return prev = 3)  |

**v1 Recursive (O(n) stack) — the "head + rest" view:**
```python
def reverse(head):
    if not head or not head.next:
        return head
    new_head = reverse(head.next)   # reverse the rest
    head.next.next = head           # make the old next point back
    head.next = None                # detach
    return new_head
```
**Why correct:** trust `reverse(head.next)` returns the reversed *rest*. Then the node that used to follow `head` (`head.next`) is now the *tail* of the reversed rest, so `head.next.next = head` reattaches head at its tail. **The drawing is the proof.**

**Complexity talk:** iterative O(n) time O(1) space; recursive O(n) time but O(n) stack. *"If the interviewer cares about space, I'll do iterative."*

---

## 5. The linked-list problem families (from the bank)

| Family | Examples | Core move |
|--------|----------|-----------|
| Node manipulation | Reverse, Remove Nth from End, Delete Node | dummy + re-pointing |
| Partition/merge | Merge Two Sorted Lists, Merge K Sorted (heap) | two-pointer walk / comparisons |
| Cycles | Detect cycle, Cycle entry point, Reorder List | Floyd's slow/fast |
| Pattern distance | Middle of LL, Find intersection | slow/fast spacing |
| Copying | Copy List with Random Pointer | interleave original/copy, O(1) extra space |
| Recursively-defined | Reverse in k-groups, Reverse sublist | recursive definition |

### "Remove Nth Node From End" — the one-pass trick
```python
def removeNthFromEnd(head, n):
    dummy = Node(0); dummy.next = head
    fast = slow = dummy
    for _ in range(n + 1): fast = fast.next        # fast is n+1 ahead
    while fast:
        fast = fast.next; slow = slow.next         # walk together
    slow.next = slow.next.next                     # skip target
    return dummy.next
```
Dry run `1->2->3->4->5, n=2`:
| phase | fast | slow |
|-------|------|------|
| advance n+1=3 | 3 | 0(dummy) |
| walk together | 5 | 2 |
| stop (fast=None) | None | 3 -> skip 4 amnd now 3->5 |

Answer: `1 -> 2 -> 3 -> 5`. Complexity: O(n) "one pass", O(1) space.

---

## 6. Interview talk-track (linked list)

> "I'll use a dummy head so removing the first node is uniform. Then to find the node n from the end without a second pass, I run fast n+1 steps ahead; slow and fast then move together so slow stops exactly before the target. That's one pass, O(n) time, O(1) space. Let me draw it."

---

**Practice:** question-bank linked-list section · **Next:** [`05-stacks-queues.md`](05-stacks-queues.md)