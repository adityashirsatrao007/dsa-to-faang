/*
 * 07 · BINARY SEARCH  —  the 4 shapes + search on the answer
 *
 * PROBLEM:  classic sorted search, plus the interview super-powers:
 *   lower bound (first index where predicate is true),
 *   upper bound (last index where predicate is true),
 *   binary search on the ANSWER (min capacity/week such that ...).
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Why can binary search apply on a NON-sorted array like 'min days
 *      needed given capacity'?"  →  monotonicity: if capacity c works, then
 *      c+1 also works → the predicate is a monotone staircase → binary search.
 *   Q: "What's the invariant for the lower-bound loop?"  →
 *      lo is always 'not good', hi is always 'good'; loop until lo+1 == hi.
 *   Q: "Off-by-one how do you keep it correct?"  →
 *      int mid = lo + (hi - lo) / 2  (NOT (lo+hi)/2 → overflow);
 *      the terminal check is lo+1 < hi.
 *
 * COMPLEXITY:  O(log n) per search.  O(1) space.
 */
public class D07BinarySearch {

    // shape 1: exact value — return index or -1
    public static int exact(int[] a, int target) {
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] == target) return mid;
            else if (a[mid] < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }

    // shape 2: lower bound — first index where pred(mid) is true
    // pred must be a monotone false...true staircase
    public static int lowerBound(int n, java.util.function.Predicate<Integer> pred) {
        int lo = 0, hi = n;                    // hi = n is EXCLUSIVE "true zone"
        while (lo + 1 < hi) {
            int mid = lo + (hi - lo) / 2;      // pre-computed boolean[j] = pred
            if (pred.test(mid)) hi = mid;
            else lo = mid;
        }
        return hi;                              // first index that tested true
    }

    // shape 4: binary search on the answer
    // min capacity such that items can ship within `days`
    public static int shipWithinDays(int[] weights, int days) {
        int lo = 0;                             // sum of remaining = weights[0]
        int hi = 0;
        for (int w : weights) { hi += w; lo = Math.max(lo, w); }
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            int d = 1, sum = 0;
            for (int w : weights) {
                if (sum + w > mid) { d++; sum = 0; }
                sum += w;
            }
            if (d <= days) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }

    // shape 4b: min speed to eat all bananas within h hours
    public static int minEatingSpeed(int[] piles, int h) {
        int lo = 1, hi = 0;
        for (int p : piles) hi = Math.max(hi, p);
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            long hrs = 0;
            for (int p : piles) hrs += (p + mid - 1) / mid;   // ceil division
            if (hrs <= h) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }

    public static void main(String[] args) {
        int[] a = {1, 3, 5, 7, 9};
        assert exact(a, 7) == 3;
        assert exact(a, 4) == -1;
        assert exact(new int[]{1}, 1) == 0;

        // lower bound: first index >= 5 in [0..9]
        int lb = lowerBound(10, i -> i >= 5);
        assert lb == 5;

        assert shipWithinDays(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 5) == 15;
        assert shipWithinDays(new int[]{3, 2, 2, 4, 1, 4}, 3) == 6;
        assert minEatingSpeed(new int[]{3, 6, 7, 11}, 8) == 4;
        assert minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 5) == 30;

        System.out.println("exact([1,3,5,7,9], 7) = 3");
        System.out.println("lowerBound(first >=5) = " + lb);
        System.out.println("shipWithinDays(...)   = 15");
        System.out.println("minEatingSpeed(...)   = 4");

        // classic binary-search dry-run for target=7 on [1,3,5,7,9] (len 5):
        //   lo=0 hi=4 mid=2 a[mid]=5 <7 → lo=3
        //   lo=3 hi=4 mid=3 a[mid]=7 ==7 → return 3
        System.out.println("D07 PASS");
    }
}