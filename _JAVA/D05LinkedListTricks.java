/*
 * 05 · LINKED LIST TRICKS  —  reverse / middle / cycle   (the 3 super-tricks)
 *
 * TRICK 1 (dummy head): operate on dummy.next so removing the FIRST node
 *   needs no special case.
 * TRICK 2 (slow/fast): fast walks 2x. When fast lands, slow is at the MIDDLE
 *   (or, with the right offset, the node n-from-the-end).
 * TRICK 3 (reverse in place): save nxt BEFORE breaking cur.next — the most
 *   common bug in DSA interviews.
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Reverse it recursively too?"  →  prev carries across as a param;
 *      base case head.next==null returns head.
 *   Q: "Detect the cycle's START node, not just existence?"  →  after they meet,
 *      reset slow to head; advance BOTH one step; they meet at the cycle entry
 *      (Floyd's proof: distance from head = distance into the cycle).
 */
public class D05LinkedListTricks {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
        ListNode(int v, ListNode n) { val = v; next = n; }
    }

    // TRICK 3: iterative reverse, O(1) space
    public static ListNode reverseIterative(ListNode head) {
        ListNode prev = null, cur = head;
        while (cur != null) {
            ListNode nxt = cur.next;      // SAVE before breaking
            cur.next = prev;
            prev = cur;
            cur = nxt;
        }
        return prev;
    }

    // reverse, recursive flavor
    public static ListNode reverseRecursive(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode rest = reverseRecursive(head.next);
        head.next.next = head;            // make the following node point back at me
        head.next = null;                 // sever the old forward link
        return rest;
    }

    // TRICK 2: middle of the list (2nd middle when even length)
    public static ListNode middleNode(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // TRICK 2 variant: has cycle?
    public static boolean hasCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    // cycle START node
    public static ListNode cycleStart(ListNode head) {
        ListNode slow = head, fast = head;
        boolean cycle = false;
        while (fast != null && fast.next != null) {
            slow = slow.next; fast = fast.next.next;
            if (slow == fast) { cycle = true; break; }
        }
        if (!cycle) return null;
        slow = head;
        while (slow != fast) { slow = slow.next; fast = fast.next; }
        return slow;
    }

    static ListNode of(int... vals) {
        ListNode head = new ListNode(0), t = head;
        for (int v : vals) { t.next = new ListNode(v); t = t.next; }
        return head.next;
    }
    static int[] toArr(ListNode h) {
        java.util.List<Integer> out = new java.util.ArrayList<>();
        for (; h != null; h = h.next) out.add(h.val);
        return out.stream().mapToInt(Integer::intValue).toArray();
    }
    static boolean eq(int[] a, int[] b) { return java.util.Arrays.equals(a, b); }

    public static void main(String[] args) {
        ListNode l = of(1, 2, 3, 4, 5);
        assert eq(toArr(reverseIterative(l)), new int[]{5, 4, 3, 2, 1});
        assert eq(toArr(reverseRecursive(of(1, 2, 3, 4, 5))), new int[]{5, 4, 3, 2, 1});
        assert middleNode(of(1, 2, 3, 4, 5)).val == 3;
        assert middleNode(of(1, 2, 3, 4)).val == 3;
        assert !hasCycle(of(1, 2, 3));
        ListNode cyc = of(3, 2, 0, -4);
        ListNode tail = cyc;
        while (tail.next != null) tail = tail.next;
        tail.next = cyc.next;                         // cycle at index 1
        assert hasCycle(cyc) && cycleStart(cyc).val == 2;

        System.out.println("reverse([1,2,3,4,5]) -> [5,4,3,2,1]");
        System.out.println("cycleStart value -> 2");
        System.out.println("D05 PASS");
    }
}