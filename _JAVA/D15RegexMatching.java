/*
 * 15 · REGULAR EXPRESSION MATCHING  —  the "* ·" 2D DP (LeetCode 10)
 *
 * dp[i][j] = does text s[:i] match pattern p[:j]?  (dp[0][0] = true)
 * Scan the PATTERN (j is the driving axis):
 *
 *   if p[j-1] is a letter or '.'  → dp[i][j] = dp[i-1][j-1] && match(s[i-1], p[j-1])
 *   if p[j-1] == '*'  (preceded by c = p[j-2]):
 *        zero times:  dp[i][j]  |= dp[i][j-2]                       (skip c*)
 *        ≥1 times:    dp[i][j]  |= dp[i-1][j] && match(s[i-1], c)
 *
 * THE THREE TRAPS:
 *   1) empty prefixes — "a*b*" matches "" because each * can skip → dp[0][j]
 *      must be fillable; base row dp[0][0] = T only.
 *   2) '*' never leads a pairing — it always follows c, so j-2 is safe.
 *   3) the ≥1-times rule uses dp[i-1][j] (SAME column), stretching c* across
 *      many text chars — that's why "c*" matches "ccccc".
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Why not greedy single-pass?"  → the * can either skip or consume;
 *      the choice at each * affects every later state → overlapping
 *      subproblems → memoize the (i,j) state.
 *   Q: "Space optimize?"  → 1D row [j] recomputed each i (O(n)); note '*' needs
 *      dp[i-1][j] and dp[i][j-2], both reachable in one row pass.
 */
public class D15RegexMatching {

    public static boolean isMatch(String s, String p) {
        int m = s.length(), n = p.length();
        boolean[][] dp = new boolean[m + 1][n + 1];
        dp[0][0] = true;

        // empty-text base row: "a*b*" state fills via the j-2 skip rule
        for (int j = 2; j <= n; j++)
            if (p.charAt(j - 1) == '*') dp[0][j] = dp[0][j - 2];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                char pc = p.charAt(j - 1);
                if (pc == '*') {
                    char c = p.charAt(j - 2);                      // char before *
                    // zero times (skip)   OR   one+ times (stretch)
                    dp[i][j] = dp[i][j - 2]
                            || (boolMatch(s.charAt(i - 1), c) && dp[i - 1][j]);
                } else {
                    dp[i][j] = boolMatch(s.charAt(i - 1), pc) && dp[i - 1][j - 1];
                }
            }
        }
        return dp[m][n];
    }

    private static boolean boolMatch(char sc, char pc) {   // '.' = any single char
        return pc == '.' || sc == pc;
    }

    public static void main(String[] args) {
        assert !isMatch("aa", "a");            // a doesn't cover aa
        assert isMatch("aa", "a*");            // one a* covers both
        assert isMatch("ab", ".*");            // .* = any run
        assert isMatch("aab", "c*a*b");        // c* zero, a*b
        assert isMatch("mississippi", "mis*is*p*.") == false;
        assert isMatch("mississippi", "mis*is*ip*.");
        assert isMatch("", "a*b*");            // empty text, both star-skip
        assert isMatch("", "");

        System.out.println("isMatch(\"aa\", \"a*\")     = true");
        System.out.println("isMatch(\"ab\", \".*\")     = true");
        System.out.println("isMatch(\"aab\", \"c*a*b\") = true");
        System.out.println("isMatch(\"xaabyc\", \"xa*b.c\") = " + isMatch("xaabyc", "xa*b.c"));
        System.out.println("D15 PASS");
    }
}