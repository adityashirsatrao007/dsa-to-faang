"""
05 · LINKED LIST TRICKS — reverse, middle (slow/fast), cycle detect

PROBLEMS (three classics, one file):
  a) reverse a linked list          -> O(n) time, O(1) space
  b) find the middle node           -> O(n) time, O(1) space
  c) detect a cycle (Floyd's)       -> O(n) time, O(1) space

DRY RUN reverse of 1->2->3->None:
    step  cur   prev   after flip
    init  1     None   1 -> None
    1     2     1      2 -> 1
    2     3     2      3 -> 2
    3     None  3      return prev = 3  (3 -> 2 -> 1)

DRY RUN middle of 1->2->3->4->5:
    fast moves 2, slow moves 1.  slow stops at 3 when fast hits None.

DRY RUN cycle detection 1->2->3->1:
    fast (2x) and slow (1x) enter the loop; gap shrinks 1 per step -> meet.
"""


class Node:
    def __init__(self, val, next=None):
        self.val = val
        self.next = next


def to_list(head):
    out = []
    while head:
        out.append(head.val)
        head = head.next
    return out


def reverse(head):
    prev, cur = None, head
    while cur:
        nxt = cur.next        # SAVE next before breaking the link
        cur.next = prev
        prev, cur = cur, nxt
    return prev


def middle(head):
    slow = fast = head
    while fast and fast.next:
        slow = slow.next
        fast = fast.next.next
    return slow.val


def has_cycle(head):
    slow = fast = head
    while fast and fast.next:
        slow = slow.next
        fast = fast.next.next
        if slow is fast:
            return True
    return False


def build(*vals):
    head = cur = None
    for v in vals:
        if head is None:
            head = cur = Node(v)
        else:
            cur.next = Node(v)
            cur = cur.next
    return head


if __name__ == "__main__":
    h = build(1, 2, 3)
    assert to_list(reverse(h)) == [3, 2, 1]
    h = build(1, 2, 3, 4, 5)
    assert middle(h) == 3
    h = build(1, 2, 3, 4)
    assert middle(h) == 3          # even: second middle

    cyc = Node(1); c2 = Node(2); c3 = Node(3)
    cyc.next = c2; c2.next = c3; c3.next = cyc
    assert has_cycle(cyc) is True
    assert has_cycle(build(1, 2, 3)) is False
    print("Linked-list tricks: all dry-run cases pass (all O(n) time, O(1) space).")