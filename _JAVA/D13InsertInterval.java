/*
 * 13 · INSERT INTERVAL  —  the O(n) three-zone sweep
 *
 * Input is ALREADY sorted + non-overlapping. Insert newInterval and merge:
 *   1) BEFORE — copy intervals ending before new.start   (no overlap)
 *   2) MERGE  — absorb every interval whose start <= new.end
 *              new = [min(..., start), max(..., end)]
 *   3) AFTER  — append the merged interval, then the rest.
 *
 * KEY INSIGHT to state out loud: because intervals are sorted and disjoint,
 * the overlaps form ONE contiguous run — no interleaving possible. So a
 * single linear pass over the three zones is O(n); do NOT append+re-merge
 * (that's O(n log n) and shows you didn't exploit the sorted invariant).
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Why can't overlaps be split into two runs?"  → if X overlaps new,
 *      and new overlaps Y, continuity forces X and Y adjacent in sorted
 *      order; a gap between them would contradict non-overlap.
 *   Q: "Why compare intervals[i].end < new.start (strict) not <="?  →
 *      touching intervals [1,2],[3,5] are NOT overlapping; merge only when
 *      intervals[i].start <= new.end.
 */
import java.util.ArrayList;
import java.util.List;

public class D13InsertInterval {

    public static int[][] insert(int[][] intervals, int[] newI) {
        List<int[]> res = new ArrayList<>();
        int i = 0, n = intervals.length, s = newI[0], e = newI[1];

        while (i < n && intervals[i][1] < s) res.add(intervals[i++]);   // BEFORE

        while (i < n && intervals[i][0] <= e) {                         // MERGE run
            s = Math.min(s, intervals[i][0]);
            e = Math.max(e, intervals[i][1]);
            i++;
        }
        res.add(new int[]{s, e});                                       // the merged blob

        while (i < n) res.add(intervals[i++]);                          // AFTER

        return res.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        int[][] g1 = insert(new int[][]{{1,3},{6,9}}, new int[]{2,5});
        assert g1.length == 2 && g1[0][0] == 1 && g1[0][1] == 5 && g1[1][0] == 6 && g1[1][1] == 9;

        int[][] g2 = insert(new int[][]{{1,2},{3,5},{6,7},{8,10},{12,16}}, new int[]{4,8});
        // merge [3,5],[4,8],[6,7],[8,10] → [3,10]; keep [1,2],[12,16]
        assert g2.length == 3 && g2[0][0] == 1 && g2[0][1] == 2
            && g2[1][0] == 3 && g2[1][1] == 10 && g2[2][0] == 12 && g2[2][1] == 16;

        int[][] g3 = insert(new int[][]{}, new int[]{5,7});             // empty input
        assert g3.length == 1 && g3[0][0] == 5 && g3[0][1] == 7;

        int[][] g4 = insert(new int[][]{{1,5}}, new int[]{0,0});        // insert before
        assert g4.length == 2 && g4[0][0] == 0 && g4[0][1] == 0 && g4[1][0] == 1 && g4[1][1] == 5;

        int[][] g5 = insert(new int[][]{{1,5}}, new int[]{6,9});        // insert after
        assert g5.length == 2 && g5[0][0] == 1 && g5[0][1] == 5 && g5[1][0] == 6 && g5[1][1] == 9;

        System.out.println("insert([1,3],[6,9] + [2,5]) = [1,5][6,9]");
        System.out.println("insert([[1,2],[3,5],[6,7],[8,10],[12,16]] + [4,8]) = [1,2][3,10][12,16]");
        System.out.println("D13 PASS");
    }
}