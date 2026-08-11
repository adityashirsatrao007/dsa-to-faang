/*
 * 23 · WORD BREAK  —  DP with a trie for "can the string be segmented?"
 *
 * s can be segmented into dictionary words iff some prefix is a word AND the
 * suffix is segmentable. State: dp[i] = segmentable(s[:i]) (prefix of length i).
 * Recurrence: dp[i] = OR over word w in dict of (s endsWith w at i and dp[i-len]).
 *
 * Two implementations interviewers accept:
 *   (1) DP + HashSet of words: dp[i] = any(j<i && dp[j] && s[j:i] in set).
 *   (2) DP + TRIE: walk the trie from each dp[j]==true start, mark dp[k]=true
 *       for every word-end reached — prunes when a prefix isn't in the dict.
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Why can't greedy (take the first matching word) work?"  → word choice
 *      interacts across the string ('catsanddog' → 'cats','and','dog', but
 *      'catsan'... ) — your FIRST pick can block a later split. That 'choice
 *      interacts with future state' signature means DP.
 *   Q: "What if dictionary is huge (100k words)?"  → trie search is O(len of
 *      longest prefix match), not O(len(dict)); per-char branching only.
 */
import java.util.*;

public class D23WordBreak {

    // ---- Trie ----
    static class Trie {
        static class Node { Node[] next = new Node[26]; boolean isWord; }
        final Node root = new Node();

        void insert(String w) {
            Node n = root;
            for (char c : w.toCharArray()) {
                if (n.next[c - 'a'] == null) n.next[c - 'a'] = new Node();
                n = n.next[c - 'a'];
            }
            n.isWord = true;
        }
    }

    // DP over a hash set (simple, O(n²·L) worst with Set.contains(O(L)))
    public static boolean wordBreakSet(String s, List<String> dict) {
        Set<String> set = new HashSet<>(dict);
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;
        for (int i = 1; i <= s.length(); i++)
            for (int j = 0; j < i; j++) {
                if (dp[j] && set.contains(s.substring(j, i))) { dp[i] = true; break; }
            }
        return dp[s.length()];
    }

    // DP + trie (fast on huge dictionaries): from every dp[j]==true index,
    // walk the trie marking every reachable word-end as dp=true.
    public static boolean wordBreakTrie(String s, List<String> dict) {
        Trie t = new Trie();
        for (String w : dict) t.insert(w);

        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;
        for (int j = 0; j < s.length(); j++) {
            if (!dp[j]) continue;
            Trie.Node n = t.root;
            for (int i = j; i < s.length(); i++) {
                n = n.next[s.charAt(i) - 'a'];
                if (n == null) break;                  // no prefix — prune
                if (n.isWord) dp[i + 1] = true;
            }
        }
        return dp[s.length()];
    }

    // follow-up: return ONE valid segmentation ("cats and dog")
    public static List<String> wordBreakPath(String s, List<String> dict) {
        Set<String> set = new HashSet<>(dict);
        return path(s, 0, set, new HashMap<>());
    }

    private static List<String> path(String s, int j, Set<String> set, Map<Integer, List<String>> memo) {
        if (memo.containsKey(j)) return memo.get(j);
        if (j == s.length()) return List.of("");
        for (int i = j + 1; i <= s.length(); i++) {
            String w = s.substring(j, i);
            if (set.contains(w)) {
                for (String rest : path(s, i, set, memo)) {
                    List<String> res = new ArrayList<>();
                    res.add(w + (rest.isEmpty() ? "" : " " + rest));
                    return memo.merge(j, res, (a, b) -> a);   // first found path
                }
            }
        }
        return memo.computeIfAbsent(j, k -> List.of());
    }

    public static void main(String[] args) {
        List<String> dict = List.of("leet", "code");
        assert wordBreakSet("leetcode", dict);
        assert !wordBreakSet("leete", dict);
        assert wordBreakTrie("leetcode", dict);
        assert !wordBreakTrie("catsandog", List.of("cats","dog","sand","and","cat"));
        assert wordBreakTrie("catsanddog", List.of("cats","dog","sand","and","cat"));

        List<String> p = wordBreakPath("catsanddog", List.of("cats","dog","sand","and","cat"));
        assert p.contains("cats and dog") || p.contains("cat sand dog");

        System.out.println("wordBreak(\"leetcode\", [leet,code]) = true");
        System.out.println("wordBreak(\"catsanddog\") trie = true; path = \"cats and dog\"");
        System.out.println("D23 PASS");
    }
}