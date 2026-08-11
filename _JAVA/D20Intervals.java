/*
 * 20 · INTERVALS  —  merge, can-attend-all, and min meeting rooms
 *
 * The interval family runs on ONE idea: SORT BY START (or end) to turn
 * "overlap" into a linear-order check. Merge = walk sorted and extend the
 * current [s,e] when next.start <= e. Meeting Rooms = any overlap → false
 * (compare to previous end). Meeting Rooms II = the CHRONOLOGICAL sweep:
 * sort starts and ends separately, two pointers; each new start that has no
 * freed room allocates one.
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Merge Intervals — why is sort+scan O(n log n) and optimal?"  → after
 *      sorting by start, overlaps are contiguous: any interval starting ≤ the
 *      current end merges. Sorting is the information-theoretic floor for
 *      detecting arbitrary overlaps.
 *   Q: "Meeting Rooms II — why min-heap, not just 'max overlap'?"  → heap of
 *      end-times: when a meeting starts, free the rooms whose end ≤ start
 *      (pop), then assign. Answer = max heap size. The sweep is the O(n log n)
 *      alternative interviewers accept. State both.
 */
import java.util.Arrays;
import java.util.PriorityQueue;

public class D20Intervals {

    public static int[][] merge(int[][] iv) {
        Arrays.sort(iv, (x, y) -> Integer.compare(x[0], y[0]));
        java.util.List<int[]> out = new java.util.ArrayList<>();
        int s = iv[0][0], e = iv[0][1];
        for (int i = 1; i < iv.length; i++) {
            if (iv[i][0] <= e) e = Math.max(e, iv[i][1]);   // overlaps → extend
            else { out.add(new int[]{s, e}); s = iv[i][0]; e = iv[i][1]; }
        }
        out.add(new int[]{s, e});
        return out.toArray(new int[0][]);
    }

    public static boolean canAttendAll(int[][] iv) {
        Arrays.sort(iv, (x, y) -> Integer.compare(x[0], y[0]));
        for (int i = 1; i < iv.length; i++)
            if (iv[i][0] < iv[i - 1][1]) return false;   // start < prev END → clash
        return true;
    }

    public static int minMeetingRooms(int[][] iv) {
        Arrays.sort(iv, (x, y) -> Integer.compare(x[0], y[0]));
        PriorityQueue<Integer> ends = new PriorityQueue<>();   // end-times of active rooms
        int rooms = 0;
        for (int[] m : iv) {
            while (!ends.isEmpty() && ends.peek() <= m[0]) ends.poll();  // free rooms
            ends.offer(m[1]);
            rooms = Math.max(rooms, ends.size());
        }
        return rooms;
    }

    public static void main(String[] args) {
        int[][] merged = merge(new int[][]{{1,3},{2,6},{8,10},{15,18}});
        assert merged.length == 3 && merged[0][0] == 1 && merged[0][1] == 6
            && merged[1][0] == 8 && merged[1][1] == 10 && merged[2][0] == 15 && merged[2][1] == 18;

        assert canAttendAll(new int[][]{{0,30},{5,10},{15,20}}) == false;
        assert canAttendAll(new int[][]{{7,10},{2,4}}) == true;

        assert minMeetingRooms(new int[][]{{0,30},{5,10},{15,20}}) == 2;
        assert minMeetingRooms(new int[][]{{7,10},{2,4}}) == 1;
        assert minMeetingRooms(new int[][]{{0,10},{10,20},{15,25}}) == 2;   // [10,20] vs [15,25]

        System.out.println("merge([[1,3],[2,6],[8,10],[15,18]]) = [1,6][8,10][15,18]");
        System.out.println("canAttendAll(overlap) = false; minMeetingRooms = 2");
        System.out.println("D20 PASS");
    }
}