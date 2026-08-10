/*
 * 01 · TWO SUM  —  Hash Map   (pattern: store what you've seen)
 *
 * PROBLEM:  return indices of the two numbers that sum to target.
 *
 * ITERATION 2 → derive the optimal WITHOUT being told:
 *   Brute force:  for each i, scan j>i  → O(n^2), O(1).
 *   Insight:      when I reach nums[j], what did I need from earlier?
 *                  I need "did I already see (target - nums[j]) somewhere?"
 *                  A HashMap answers that in O(1).  Trade space for time.
 *
 * COMPLEXITY:  O(n) time, O(n) space.
 *
 * INTERVIEWER WILL ASK:  "What if the array is SORTED and you must use
 *   O(1) space?"  →  answer in the two-pointers module (D02/Phase 4.01).
 */
import java.util.*;

public class D01TwoSum {
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int j = 0; j < nums.length; j++) {
            int want = target - nums[j];
            if (seen.containsKey(want)) {
                return new int[]{seen.get(want), j};
            }
            seen.put(nums[j], j);          // store AFTER checking, not before
        }
        return new int[]{-1, -1};          // per constraints this never happens
    }

    public static void main(String[] args) {
        int[] r = twoSum(new int[]{2, 7, 11, 15}, 9);
        System.out.println("indices = [" + r[0] + ", " + r[1] + "]");
        assert r[0] == 0 && r[1] == 1;

        r = twoSum(new int[]{3, 2, 4}, 6);            // not 0,0 — 3+3 not allowed
        assert r[0] == 1 && r[1] == 2;

        r = twoSum(new int[]{3, 3}, 6);               // duplicate value, distinct index
        assert r[0] == 0 && r[1] == 1;

        // dry-run trace (n = 4):
        //   j=0 want=7 seen{}  → put(2→0)
        //   j=1 want=2 FOUND → return [0,1]
        System.out.println("D01 PASS");
    }
}