/*
 * 11 · HEAP PROBLEMS  —  k-th largest / find median (two heaps)
 *
 * INTUITION:  a Min-Heap keeps the SMALLEST on top; a Max-Heap the LARGEST.
 *   "Top-K smallest"  →  Max-Heap of size K (evict the biggest to shrink).
 *   "Top-K largest"   →  Min-Heap of size K (evict the smallest to grow... no,
 *   keep K largest → Min-Heap, evict the top when size > K).
 *   Median stream     →  Max-Heap (lower half) + Min-Heap (upper half).
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Heap vs sort vs quickselect for k-th largest?"
 *      →  sort: O(n log n). heap: O(n + k log n) build then pop k times,
 *      or O(log n) per insert for streaming. quickselect: O(n) average.
 *   Q: "How does the two-heap median work?" → at most size-diff 1; the median
 *      is top of the larger heap (or average of both tops when equal).
 *   Q: "PriorityQueue in Java is a MIN-heap by default" → reverse with
 *      Comparator.reverseOrder() for max-heap.
 */
import java.util.*;

public class D11HeapProblems {

    // k-th largest in an array, using a Min-Heap of size k
    public static int kthLargest(int[] nums, int k) {
        PriorityQueue<Integer> min = new PriorityQueue<>();
        for (int v : nums) {
            min.add(v);
            if (min.size() > k) min.poll();        // drop smaller-than-kth items
        }
        return min.peek();
    }

    // find median from a data stream (two heaps)
    static class MedianFinder {
        PriorityQueue<Integer> lower, upper;       // max-heap lower, min-heap upper
        MedianFinder() {
            lower = new PriorityQueue<>(Comparator.reverseOrder());
            upper = new PriorityQueue<>();
        }
        void add(int v) {
            lower.add(v);
            upper.add(lower.poll());               // rebalance: keep halves equal
            if (upper.size() > lower.size()) lower.add(upper.poll());
        }
        double median() {
            if (lower.size() > upper.size()) return lower.peek();        // odd
            return (lower.peek() + upper.peek()) / 2.0;                  // even
        }
    }

    public static void main(String[] args) {
        assert kthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2) == 5;   // sorted: 6,5
        assert kthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4) == 4;
        System.out.println("kthLargest 2nd = " + 5);

        MedianFinder mf = new MedianFinder();
        for (int v : new int[]{5, 15, 1, 3}) mf.add(v);
        System.out.println("median = " + mf.median());
        assert Math.abs(mf.median() - 4.0) < 1e-9;   // sorted 1,3,5,15 → (3+5)/2=4

        MedianFinder m2 = new MedianFinder();
        m2.add(2); m2.add(1); m2.add(4);
        assert Math.abs(m2.median() - 2.0) < 1e-9;   // sorted 1,2,4 → 2
        System.out.println("D11 PASS");
    }
}