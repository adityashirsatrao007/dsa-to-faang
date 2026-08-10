/*
 * 02 · MAXIMUM SUBARRAY  —  Kadane's algorithm   (pattern: running best)
 *
 * PROBLEM:  contiguous subarray with the largest sum. [-2,1,-3,4,-1,2,1,-5,4] → 6.
 *
 * WHY KADANE WORKS (the interview proof they want):
 *   Let bestEnd[i] = max subarray that ENDS at index i.
 *   Option A: extend the best ending at i-1  →  bestEnd[i-1] + nums[i].
 *   Option B: start fresh at i              →  nums[i].
 *   So bestEnd[i] = max(nums[i], bestEnd[i-1] + nums[i]).
 *   The answer is the max over all bestEnd[i]. This is a 1-D DP in disguise.
 *
 * COMPLEXITY:  O(n) time, O(1) space.
 *
 * INTERVIEWER FOLLOW-UP:  "Return the actual subarray too?" →
 *   record bestStart whenever you restart; record global index range on update.
 */
public class D02MaxSubarray {
    public static int maxSubArray(int[] nums) {
        int bestEnd = nums[0];   // best subarray ENDING here
        int global = nums[0];    // best subarray seen anywhere
        for (int i = 1; i < nums.length; i++) {
            bestEnd = Math.max(nums[i], bestEnd + nums[i]);   // restart or extend
            global = Math.max(global, bestEnd);
        }
        return global;
    }

    public static int[] maxSubArrayWithRange(int[] nums) {    // follow-up
        int bestEnd = nums[0], global = nums[0];
        int start = 0, gStart = 0, gEnd = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > bestEnd + nums[i]) { start = i; bestEnd = nums[i]; }
            else bestEnd += nums[i];
            if (bestEnd > global) { global = bestEnd; gStart = start; gEnd = i; }
        }
        return new int[]{global, gStart, gEnd};
    }

    public static void main(String[] args) {
        int[] a = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("maxSubArray = " + maxSubArray(a));
        assert maxSubArray(a) == 6;
        assert maxSubArray(new int[]{1}) == 1;
        assert maxSubArray(new int[]{5, 4, -1, 7, 8}) == 23;
        assert maxSubArray(new int[]{-1, -2, -3}) == -1;      // all-negative trap
        assert maxSubArray(new int[]{-2, -1}) == -1;

        int[] r = maxSubArrayWithRange(a);
        System.out.println("max=" + r[0] + " range=[" + r[1] + "," + r[2] + "]");
        assert r[0] == 6 && r[1] == 3 && r[2] == 6;           // 4..6 = 4-1+2+1=6

        // dry-run on [-2,1,-3,4,-1,2,1]:
        // i bestEnd(restart?) global
        // 0    -2                     -2
        // 1    max(1,1)=1            1      ← restart from -2
        // 2    max(-3,-2)=-2         1
        // 3    max(4,2)=4            4      ← restart at 4
        // 4    max(-1,3)=3           4
        // 5    max(2,5)=5            5
        // 6    max(1,6)=6            6
        System.out.println("D02 PASS");
    }
}