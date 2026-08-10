/*
 * 08 · BACKTRACKING  —  subsets / permutations / N-Queens
 *
 * THE UNIVERSAL SKELETON:
 *   void backtrack(path, choices) {
 *       if (isDone(path)) { add a copy; return; }
 *       for (choice : choices) {
 *           if (invalid(choice)) continue;      // pruning (safety pruning)
 *           makeChoice(choice);                 // push onto path
 *           backtrack(...);                     // recurse
 *           undoChoice(choice);                 // POP — the backtrack
 *       }
 *   }
 *
 * INTERVIEWER WILL ASK:
 *   Q: "What's the time complexity of subsets / permutations / N-Queens?"
 *      →  subsets: O(n · 2^n) (2^n paths, each copied O(n));
 *         permutations: O(n · n!);
 *         N-Queens: O(n!) with pruning (each row tries n, then n-1, ...).
 *   Q: "Why do you remove the element after the recursive call?"  →
 *      the call shares ONE mutable path list; undoing leaves it clean for the
 *      next sibling branch. That remove() IS the 'backtrack'.
 *   Q: "Duplicates in input?"  →  sort first, then skip used[i] || (i>0 &&
 *      nums[i]==nums[i-1] && !used[i-1]) → prevents duplicate permutations.
 */
import java.util.*;

public class D08Backtracking {

    // SUBSETS — order doesn't matter, each element in/out
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> out = new ArrayList<>();
        sub(nums, 0, new ArrayList<>(), out);
        return out;
    }
    private static void sub(int[] nums, int i, List<Integer> path, List<List<Integer>> out) {
        out.add(new ArrayList<>(path));
        for (int j = i; j < nums.length; j++) {
            path.add(nums[j]);
            sub(nums, j + 1, path, out);
            path.remove(path.size() - 1);
        }
    }

    // PERMUTATIONS — order matters, all arrangements
    public static List<List<Integer>> permutations(int[] nums) {
        List<List<Integer>> out = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        perm(nums, used, new ArrayList<>(), out);
        return out;
    }
    private static void perm(int[] nums, boolean[] used, List<Integer> path, List<List<Integer>> out) {
        if (path.size() == nums.length) { out.add(new ArrayList<>(path)); return; }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            used[i] = true;
            path.add(nums[i]);
            perm(nums, used, path, out);
            used[i] = false;
            path.remove(path.size() - 1);        // the 'backtrack'
        }
    }

    // N-QUEENS — safe Queen placement on every row (n = 4 → 2 solutions)
    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> out = new ArrayList<>();
        int[] cols = new int[n];
        queens(0, n, cols, new boolean[n], new boolean[2 * n], new boolean[2 * n], out);
        return out;
    }
    private static void queens(int row, int n, int[] cols,
                               boolean[] col, boolean[] diag1, boolean[] diag2,
                               List<List<String>> out) {
        if (row == n) {
            List<String> board = new ArrayList<>();
            for (int r = 0; r < n; r++) {
                char[] line = new char[n];
                java.util.Arrays.fill(line, '.');
                line[cols[r]] = 'Q';
                board.add(new String(line));
            }
            out.add(board);
            return;
        }
        for (int c = 0; c < n; c++) {
            int d1 = row - c + n;                  // ↘ diagonal key
            int d2 = row + c;                      // ↙ diagonal key
            if (col[c] || diag1[d1] || diag2[d2]) continue;   // pruning
            col[c] = diag1[d1] = diag2[d2] = true;
            cols[row] = c;
            queens(row + 1, n, cols, col, diag1, diag2, out);
            col[c] = diag1[d1] = diag2[d2] = false;
        }
    }

    public static void main(String[] args) {
        List<List<Integer>> ss = subsets(new int[]{1, 2, 3});
        System.out.println("subsets([1,2,3]) count = " + ss.size());
        assert ss.size() == 8;                     // 2^3

        List<List<Integer>> pp = permutations(new int[]{1, 2, 3});
        System.out.println("permutations count = " + pp.size());
        assert pp.size() == 6;                     // 3!

        List<List<String>> ns = solveNQueens(4);
        System.out.println("N-Queens(4) solutions = " + ns.size());
        assert ns.size() == 2;
        for (List<String> board : ns) {
            for (String line : board) System.out.println("  " + line);
            System.out.println("  ---");
        }

        // subsets dry-run for [1,2,3] (this pattern is worth memorizing):
        //   i=0 [] → add []
        //   → push 1 → [1] add
        //     → push 2 → [1,2] add
        //       → push 3 → [1,2,3] add
        //       pop 3
        //     pop 2 → push 3 → [1,3] add
        //     pop 3
        System.out.println("D08 PASS");
    }
}