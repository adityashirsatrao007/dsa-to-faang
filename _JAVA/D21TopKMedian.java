/*
 * 21 · TOP-K & MEDIAN  —  the "small heap" and "two-heap" patterns
 *
 * Top-K Frequent: count all, then keep a MIN-heap of the k largest counts
 * (pop whenever size > k → the smallest is ejected). O(n log k), better than
 * O(n log n) sort. The fine point is comparing heap entries by the FREQUENCY
 * counted in the map, not by the value itself.
 *
 * Median Finder: two heaps — a MAX-heap of the smaller half, a MIN-heap of the
 * larger half. Keep sizes balanced (±1). peek median from the larger top. Each
 * add() ~ O(log n). This is THE streaming-median answer ("find median of a
 * growing data stream") and ALSO 'Sliding Window Median' with lazy removals.
 */
import java.util.*;

public class D21TopKMedian {

    // ---- Top K Frequent Elements ----
    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int v : nums) cnt.merge(v, 1, Integer::sum);

        PriorityQueue<Integer> heap = new PriorityQueue<>(                            // MIN-heap by count
            (a, b) -> Integer.compare(cnt.get(a), cnt.get(b)));
        for (int key : cnt.keySet()) {
            heap.offer(key);
            if (heap.size() > k) heap.poll();        // eject the least-frequent
        }
        int[] res = new int[k];
        for (int i = 0; i < k; i++) res[i] = heap.poll();
        return res;
    }

    // ---- Find Median from Data Stream (two heaps) ----
    static class MedianFinder {
        private final PriorityQueue<Integer> lo = new PriorityQueue<>(Collections.reverseOrder()); // max-heap: smaller half
        private final PriorityQueue<Integer> hi = new PriorityQueue<>();                            // min-heap: larger half

        public void addNum(int v) {
            lo.offer(v);
            hi.offer(lo.poll());                    // rebalance largest-of-lo → hi
            if (lo.size() < hi.size()) lo.offer(hi.poll());   // sizes differ by ≤1
        }

        public double findMedian() {
            return lo.size() > hi.size() ? lo.peek() : (lo.peek() + hi.peek()) / 2.0;
        }
    }

    public static void main(String[] args) {
        int[] tk = topKFrequent(new int[]{1,1,1,2,2,3}, 2);
        Arrays.sort(tk);
        assert tk.length == 2 && tk[0] == 1 && tk[1] == 2;
        int[] tk2 = topKFrequent(new int[]{1}, 1);
        assert tk2[0] == 1;

        MedianFinder mf = new MedianFinder();
        mf.addNum(5);  assert mf.findMedian() == 5.0;
        mf.addNum(15); assert mf.findMedian() == 10.0;
        mf.addNum(1);  assert mf.findMedian() == 5.0;
        mf.addNum(3);  assert mf.findMedian() == 4.0;
        mf.addNum(10); assert mf.findMedian() == 5.0;

        System.out.println("topKFrequent([1,1,1,2,2,3], 2) = [1, 2]");
        System.out.println("Median(data 5,15,1,3,10) = 5.0 (streaming two-heap)");
        System.out.println("D21 PASS");
    }
}