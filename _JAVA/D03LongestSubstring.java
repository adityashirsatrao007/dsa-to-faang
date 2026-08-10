/*
 * 03 · LONGEST SUBSTRING WITHOUT REPEATING CHARACTERS  —  Sliding Window
 *
 * PROBLEM:  "abcabcbb" → 3 ("abc"); "bbbbb" → 1; "pwwkew" → 3 ("wke").
 *
 * WINDOW ANATOMY (memorize this shape):
 *   right pointer extends the window one character at a time.
 *   while s[right] already in the window  →  shrink left.
 *   invariant: window always has DISTINCT characters.
 *
 * WHY O(n): right moves n times, left moves at most n times → ≤ 2n steps total.
 *
 * INTERVIEWER WILL ASK: "Prove your window is O(n), not O(n^2)."
 *   → each character enters the window once and leaves at most once.
 *
 * 2-pointer slide = "at most k distinct" family (replace lastSeen with a deque).
 */
import java.util.*;

public class D03LongestSubstring {
    public static int lengthOfLongestSubstring(String s) {
        Set<Character> window = new HashSet<>();
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            while (window.contains(c)) {
                window.remove(s.charAt(left));
                left++;
            }
            window.add(c);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        assert lengthOfLongestSubstring("abcabcbb") == 3;
        assert lengthOfLongestSubstring("bbbbb") == 1;
        assert lengthOfLongestSubstring("pwwkew") == 3;
        assert lengthOfLongestSubstring("") == 0;
        assert lengthOfLongestSubstring("aab") == 2;
        assert lengthOfLongestSubstring("dvdf") == 3;     // the trap: "vdf" not "abd"

        System.out.println("maxLen(\"abcabcbb\") = " + lengthOfLongestSubstring("abcabcbb"));
        System.out.println("maxLen(\"dvdf\")     = " + lengthOfLongestSubstring("dvdf"));

        // dry-run "dvdf":
        //   right=0 'd' → win {d}          best=1
        //   right=1 'v' → win {d,v}        best=2
        //   right=2 'd' → dup! remove 'd' from left (left=1), add back → {v,d} best=2
        //   right=3 'f' → {v,d,f}          best=3
        System.out.println("D03(later in repo passes)");
    }
}