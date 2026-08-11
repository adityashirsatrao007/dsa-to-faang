/*
 * 16 · LRU CACHE  —  design an O(1) get/put cache
 *
 * TWO ANSWERS (interviewers want the underlying idea, not the library):
 *   (1) Java built-in: LinkedHashMap with accessOrder=true + removeEldestEntry.
 *       Legal in interviews ("the production answer"), but ALWAYS offer (2).
 *   (2) Manual: HashMap<key, Node> + doubly-linked list. get → move to head;
 *       put → evict tail when full. Every op touches a Map entry + 2-3 pointer
 *       swaps → O(1) each. This is the "write a cache from scratch" answer.
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Why do you need a list at all if the map is O(1)?"  → the map gives
 *      O(1) RANDOM access; the list gives O(1) RECENCY order (which to evict).
 *      Map alone has no order; list alone has no lookup.
 *   Q: "Why doubly-linked not singly?"  → moving a node to the head needs its
 *      PREVIOUS pointer; singly-linked can't do that in O(1).
 *   Q: "Which end evicts?"  → tail = least-recently-used; head = most recent.
 */
import java.util.HashMap;
import java.util.Map;

public class D16LruCache {
    private static final int CAP = 2;
    private final Map<Integer, Integer> cache;

    public D16LruCache() {
        // accessOrder=true → every get()/put() bumps recency automatically
        cache = new java.util.LinkedHashMap<>(16, 0.75f, true) {
            protected boolean removeEldestEntry(Map.Entry<Integer, Integer> e) {
                return size() > CAP;
            }
        };
    }

    public int get(int key) {
        Integer v = cache.get(key);
        return v == null ? -1 : v;
    }

    public void put(int key, int value) {
        cache.put(key, value);
    }

    // ---- the from-scratch version using a manual doubly-linked list ----
    static class Node {
        int k, v; Node prev, next;
        Node(int k, int v) { this.k = k; this.v = v; }
    }

    static class ManualLRU {
        private final int cap;
        private final Map<Integer, Node> m = new HashMap<>();
        private final Node head = new Node(0, 0);   // dummy head
        private final Node tail = new Node(0, 0);   // dummy tail

        ManualLRU(int capacity) {
            cap = capacity;
            head.next = tail; tail.prev = head;
        }

        private void addHead(Node n) {
            n.next = head.next; n.next.prev = n;
            n.prev = head; head.next = n;
        }

        private void remove(Node n) {
            n.prev.next = n.next; n.next.prev = n.prev;
        }

        public int get(int key) {
            Node n = m.get(key);
            if (n == null) return -1;
            remove(n); addHead(n);           // touch → move to front
            return n.v;
        }

        public void put(int key, int value) {
            Node n = m.get(key);
            if (n != null) {
                n.v = value; remove(n); addHead(n);
            } else {
                n = new Node(key, value);
                m.put(key, n); addHead(n);
                if (m.size() > cap) {        // evict tail (least recent)
                    Node last = tail.prev;
                    remove(last); m.remove(last.k);
                }
            }
        }
    }

    public static void main(String[] args) {
        D16LruCache l = new D16LruCache();            // cap 2
        l.put(1, 1); l.put(2, 2);
        assert l.get(1) == 1;                          // [2,1]
        l.put(3, 3);                                   // evict 2
        assert l.get(2) == -1;
        assert l.get(3) == 3;
        l.put(4, 4);                                   // evict 1
        assert l.get(1) == -1 && l.get(3) == 3 && l.get(4) == 4;

        ManualLRU m = new ManualLRU(2);
        m.put(1, 1); m.put(2, 2);
        assert m.get(1) == 1;
        m.put(3, 3);
        assert m.get(2) == -1 && m.get(1) == 1 && m.get(3) == 3;

        System.out.println("LRU(cap=2): put 1,2 → get(1)=1 → put 3 ⇒ get(2)=-1, get(3)=3");
        System.out.println("ManualLRU: same result under custom DLL");
        System.out.println("D16 PASS");
    }
}