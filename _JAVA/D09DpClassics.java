/*
 * 09 · DP CLASSICS  —  stairs / knapsack / LCS / coin change / edit distance
 *
 * THE 4-STEP DP MACHINE (memorize — it works on everything):
 *   1. DEFINE the state (what does dp[i] mean? dp[i][j] mean?)
 *   2. WRITE the recurrence (how does dp[i] depend on earlier states?)
 *   3. FIND base cases (the smallest states you fill by hand)
 *   4. ORDER the fills (tabulation bottom-up, or memoization top-down)
 *
 * INTERVIEWER WILL ASK:
 *   Q: "How do you KNOW this is DP?"  → overlapping subproblems +
 *      optimal substructure ("min/max/count ways" + 'choose/not choose').
 *   Q: "Memoize vs tabulate?"  → memo: easier to write from recursion, only
 *      visits reachable states; tabulate: no stack, can compress to 1D/2 vars.
 *   Q: "Can you bring the space down?"  → keep only the previous ROW (or two vars).
 */
public class D09DpClassics {

    // climb stairs: ways to reach step n using 1 or 2 steps
    // dp[i] = dp[i-1] + dp[i-2] ;  dp[1]=1 dp[2]=2
    public static int climbStairs(int n) {
        if (n <= 2) return n;
        int a = 1, b = 2;                     // O(1) space rolling
        for (int i = 3; i <= n; i++) { int c = a + b; a = b; b = c; }
        return b;
    }

    // 0/1 knapsack: max value with capacity W
    public static int knapsack(int W, int[] wt, int[] val) {
        int n = wt.length;
        int[] dp = new int[W + 1];
        for (int i = 0; i < n; i++)
            for (int w = W; w >= wt[i]; w--)        // backward: each item once
                dp[w] = Math.max(dp[w], dp[w - wt[i]] + val[i]);
        return dp[W];
    }

    // longest common subsequence
    public static int lcs(String a, String b) {
        int[][] dp = new int[a.length() + 1][b.length() + 1];
        for (int i = 1; i <= a.length(); i++)
            for (int j = 1; j <= b.length(); j++)
                if (a.charAt(i - 1) == b.charAt(j - 1))
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                else
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
        return dp[a.length()][b.length()];
    }

    // coin change: min coins to make amount (unbounded knapsack)
    public static int coinChange(int[] coins, int amount) {
        int INF = amount + 1;
        int[] dp = new int[amount + 1];
        java.util.Arrays.fill(dp, INF);
        dp[0] = 0;
        for (int a = 1; a <= amount; a++)
            for (int c : coins)
                if (c <= a)
                    dp[a] = Math.min(dp[a], dp[a - c] + 1);
        return dp[amount] > amount ? -1 : dp[amount];
    }

    // edit distance: min insert/delete/replace
    public static int editDistance(String a, String b) {
        int n = a.length(), m = b.length();
        int[][] dp = new int[n + 1][m + 1];
        for (int i = 0; i <= n; i++) dp[i][0] = i;
        for (int j = 0; j <= m; j++) dp[0][j] = j;
        for (int i = 1; i <= n; i++)
            for (int j = 1; j <= m; j++)
                if (a.charAt(i - 1) == b.charAt(j - 1))
                    dp[i][j] = dp[i - 1][j - 1];
                else
                    dp[i][j] = 1 + Math.min(dp[i - 1][j],
                                    Math.min(dp[i][j - 1], dp[i - 1][j - 1]));
        return dp[n][m];
    }

    public static void main(String[] args) {
        assert climbStairs(3) == 3;
        assert climbStairs(4) == 5;
        assert knapsack(7, new int[]{1, 3, 4, 5}, new int[]{1, 4, 5, 7}) == 9;
        assert lcs("abcde", "ace") == 3;
        assert lcs("abc", "abc") == 3;
        assert coinChange(new int[]{1, 2, 5}, 11) == 3;       // 5+5+1
        assert coinChange(new int[]{2}, 3) == -1;
        assert editDistance("horse", "ros") == 3;
        assert editDistance("intention", "execution") == 5;

        System.out.println("climbStairs(4)    = " + climbStairs(4));
        System.out.println("knapsack          = " + knapsack(7, new int[]{1,3,4,5}, new int[]{1,4,5,7}));
        System.out.println("lcs(\"abcde\",\"ace\") = " + lcs("abcde", "ace"));
        System.out.println("coinChange(11)    = " + coinChange(new int[]{1,2,5}, 11));
        System.out.println("editDistance      = " + editDistance("horse", "ros"));

        // climb-stairs dry-run (n=5):
        //   dp[1]=1 dp[2]=2
        //   i=3 → 3      i=4 → 5      i=5 → 8
        System.out.println("D09 PASS");
    }
}