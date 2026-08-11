/*
 * 22 · STRING WINDOW & PALINDROME CLASSICS  —  min window, longest palindrome
 *
 * Minimum Window Substring (the hardest sliding window): expand right until all
 * required chars present, then shrink left while validity holds, tracking the
 * best window. "required" is a count-map; a single 'have' counter (distinct
 * chars satisfied) avoids an O(26) check per step.
 *
 * Longest Palindromic Substring: EXPAND AROUND CENTER — each index (and each
 * gap between indices) is a potential center; grow outward while mirrored
 * chars match. O(n²) time, O(1) space, often beats the DP table in interviews.
 *
 * Group Anagrams: canonical key = sorted letters; group by key. O(K · L log L).
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Min window — how does 'have/matched' stay correct without rescans?"
 *      → need[c] counts how many MORE of c the window must add. When need[c]
 *        hits 0 that char is satisfied → matched++. Shrinking the left only
 *        breaks a char (matched--) if its need was 0 (exactly satisfied).
 *        The invariant survives because counts are adjusted incrementally.
 *   Q: "Longest palindrome — why two centers per index?"  → a palindrome of
 *        even length has NO middle character: its center is the GAP between
 *        two chars. Odd palindromes center on a char. Check both.
 *   Q: "Fixed-size chars — why arrays over HashMap?"  → ASCII needs int[128],
 *        O(1) hot-path, no boxing. Only switch to maps for Unicode/arbitrary
 *        keys.
 */
import java.util.*;

public class D22StringPatterns {

    // ---- Minimum Window Substring: smallest window of s containing all of t ----
    public static String minWindow(String s, String t) {
        int[] need = new int[128];
        for (char c : t.toCharArray()) need[c]++;
        int have = 0;
        for (int f : need) if (f > 0) have++;          // distinct chars required
        int matched = 0, l = 0, bestL = 0, bestLen = Integer.MAX_VALUE;

        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r);
            need[c]--;                                  // consumed one requirement
            if (need[c] == 0) matched++;                // window NOW satisfies this char
            while (matched == have) {                   // everything present → shrink
                if (r - l + 1 < bestLen) { bestLen = r - l + 1; bestL = l; }
                char cl = s.charAt(l);
                if (need[cl] == 0) matched--;           // was exactly satisfied → broken
                need[cl]++;
                l++;
            }
        }
        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestL, bestL + bestLen);
    }

    // ---- Longest Palindromic Substring (expand around center) ----
    public static String longestPalindrome(String s) {
        int best = 0, at = 0, n = s.length();
        for (int c = 0; c < n; c++) {
            for (int odd : new int[]{1, 0}) {            // odd: center=c; even: gap c|c+1
                int l = c, r = c + odd;
                while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) { l--; r++; }
                int len = r - l - 1;
                if (len > best) { best = len; at = l + 1; }
            }
        }
        return s.substring(at, at + best);
    }

    // ---- Group Anagrams ----
    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> g = new HashMap<>();
        for (String s : strs) {
            char[] cs = s.toCharArray(); Arrays.sort(cs);
            g.computeIfAbsent(new String(cs), k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(g.values());
    }

    public static void main(String[] args) {
        assert minWindow("ADOBECODEBANC", "ABC").equals("BANC");
        assert minWindow("a", "a").equals("a");
        assert minWindow("a", "aa").equals("");
        assert minWindow("aa", "aa").equals("aa");
        assert minWindow("a", "b").equals("");
        assert minWindow("bba", "ab").equals("ba");

        assert longestPalindrome("babad").equals("bab") || longestPalindrome("babad").equals("aba");
        assert longestPalindrome("cbbd").equals("bb");
        assert longestPalindrome("a").equals("a");
        assert longestPalindrome("ab").equals("a") || longestPalindrome("ab").equals("b");

        List<List<String>> ga = groupAnagrams(new String[]{"eat","tea","tan","ate","nat","bat"});
        assert ga.size() == 3
            && ga.stream().anyMatch(x -> x.contains("eat") && x.contains("tea") && x.contains("ate"))
            && ga.stream().anyMatch(x -> x.contains("tan") && x.contains("nat"))
            && ga.stream().anyMatch(x -> x.get(0).equals("bat"));

        System.out.println("minWindow(\"ADOBECODEBANC\",\"ABC\") = \"BANC\"");
        System.out.println("longestPalindrome(\"babad\") = \"bab\"/\"aba\", groupAnagrams → 3 groups");
        System.out.println("D22 PASS");
    }
}