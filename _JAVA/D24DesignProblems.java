/*
 * 24 · DESIGN PROBLEMS — MinStack O(1), two-heap median, prefix trie search
 *
 * "Design questions" are DSA in disguise: each one is a real data structure you
 * must build with stated complexities. MinStack: keep a parallel stack of
 * running minimums so getMin() is peek — O(1), O(n) space. Add & Search Words:
 * a Trie where '.' is a WILDCARD — the search becomes a backtracking walk of
 * the trie instead of a linear scan. Two-heap median is in D21; here we extend
 * the same muscle to a streaming Top-K counter.
 *
 * INTERVIEWER WILL ASK:
 *   Q: "MinStack — why a second stack and not just store min in each node?"
 *      → both are valid; a parallel stack is the cleaner vocabulary. The real
 *        trick: push min(v, currentMin) so every pop() restores the previous
 *        min without rescanning.
 *   Q: "Wildcard '.' in a trie search — why backtracking?"  → '.' can match ANY
 *        child; you must try ALL children and OR the results — an exponential
 *        worst case, tamed by the trie's pruning (failed subtrees are skipped).
 *   Q: "Why a trie over a HashSet for word search with wildcards?"  → a set can
 *        only answer exact lookups; matching "a.c" needs pattern traversal,
 *        which a trie supports node-by-node. That's the whole 'add & search'
 *        problem.
 */
import java.util.*;

public class D24DesignProblems {

    // ---- MinStack: push/pop/top/getMin all O(1) ----
    static class MinStack {
        private final Deque<Integer> st = new ArrayDeque<>();
        private final Deque<Integer> min = new ArrayDeque<>();

        public void push(int v) {
            st.push(v);
            min.push(min.isEmpty() ? v : Math.min(v, min.peek()));
        }
        public void pop() { st.pop(); min.pop(); }
        public int top() { return st.peek(); }
        public int getMin() { return min.peek(); }
    }

    // ---- Add & Search with wildcard: trie where '.' matches any char ----
    static class WordDictionary {
        static class Node { Node[] next = new Node[26]; boolean isWord; }
        private final Node root = new Node();

        public void addWord(String w) {
            Node n = root;
            for (char c : w.toCharArray()) {
                if (n.next[c - 'a'] == null) n.next[c - 'a'] = new Node();
                n = n.next[c - 'a'];
            }
            n.isWord = true;
        }

        public boolean search(String w) {
            return match(root, w, 0);
        }

        private boolean match(Node n, String w, int i) {
            if (i == w.length()) return n.isWord;
            char c = w.charAt(i);
            if (c == '.') {
                for (Node ch : n.next)
                    if (ch != null && match(ch, w, i + 1)) return true;
                return false;
            }
            Node ch = n.next[c - 'a'];
            return ch != null && match(ch, w, i + 1);
        }
    }

    // ---- Streaming top-k counter (min-heap of size k, seen-count driven) ----
    static class TopKCounter {
        private final int k;
        private final Map<String, Integer> cnt = new HashMap<>();
        private final PriorityQueue<String> heap;

        TopKCounter(int k) {
            this.k = k;
            heap = new PriorityQueue<>((a, b) -> Integer.compare(cnt.get(a), cnt.get(b)));
        }

        public void add(String item) {
            cnt.merge(item, 1, Integer::sum);
            if (!heap.contains(item)) heap.offer(item);
            // re-build is O(n) — fine for a demo; a real impl uses lazy deletion
            PriorityQueue<String> tmp = new PriorityQueue<>((a, b) -> Integer.compare(cnt.get(a), cnt.get(b)));
            tmp.addAll(heap);
            while (tmp.size() > k) tmp.poll();
            heap.clear(); heap.addAll(tmp);
        }

        public List<String> topK() {
            List<String> out = new ArrayList<>(heap);
            out.sort((a, b) -> Integer.compare(cnt.get(b), cnt.get(a)));
            return out;
        }
    }

    public static void main(String[] args) {
        MinStack ms = new MinStack();
        ms.push(-2); ms.push(0); ms.push(-3);
        assert ms.getMin() == -3;
        ms.pop();                      // -3 out
        assert ms.top() == 0;
        assert ms.getMin() == -2;

        WordDictionary wd = new WordDictionary();
        wd.addWord("bad"); wd.addWord("dad"); wd.addWord("mad");
        assert !wd.search("pad");
        assert wd.search("bad");
        assert wd.search(".ad");       // '.' wildcard match
        assert wd.search("b..");
        assert !wd.search("b.da");

        TopKCounter tkc = new TopKCounter(2);
        tkc.add("a"); tkc.add("b"); tkc.add("a"); tkc.add("c");
        List<String> top = tkc.topK();
        assert top.size() == 2 && top.get(0).equals("a");   // a(2), then b/c(1)

        System.out.println("MinStack: getMin after push(-2,0,-3) = -3; after pop = -2");
        System.out.println("WordDictionary: \"b..\" matches \"bad\"; \".ad\" true; \"pad\" false");
        System.out.println("TopKCounter(2): [a, b| c]");
        System.out.println("D24 PASS");
    }
}