/*
 * 14 · LONGEST VALID PARENTHESES  —  index-anchored stack + sentinel base
 *
 * Classic "isValid" pushes '(' and pops on ')'. For the LONGEST valid
 * substring we must also know WHERE each unmatched char sat. Seed the stack
 * with sentinel -1 so there is ALWAYS a baseline beneath the current run:
 *
 *   for i, c: '(' → push i        ')' → pop
 *       after pop: if stack empty → push i (new baseline)
 *                  else best = max(best, i - stack.peek())
 *
 *   stack.peek() is the index of the LAST UNMATCHED char, so
 *   i - stack.peek() = length of the valid run ending at i.
 *
 *   )()()) : s=-1
 *     i0 ')' pop(empty) → push 0 (base)        best 0
 *     i1 '(' push 1                            [0,1]
 *     i2 ')' pop 1 → base still 0 → best=2     [0]
 *     i3 '(' push 3                            [0,3]
 *     i4 ')' pop 3 → base 0 → best=4           [0]
 *     i5 ')' pop 0(empty) → push 5             best 4 ✓
 *
 * FOLLOW-UP (offer it): O(1)-space left-right counting — count '(' / ')';
 * reset both on a mismatch; do both directions to catch both imbalances.
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Why sentinel -1?"  → it's the index BEFORE position 0, so a match
 *      ending at i measures i - (-1) = i+1 (a full early run).
 *   Q: "Why index-anchored instead of char stack?" → after matching we need
 *      a REMOTE anchor (where the run last broke), not just the matched char.
 */
public class D14LongestValidParentheses {

    public static int longestValidParentheses(String s) {
        java.util.ArrayDeque<Integer> st = new java.util.ArrayDeque<>();
        st.push(-1);                                   // sentinel base
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') st.push(i);
            else {
                st.pop();                              // match — or pops sentinel
                if (st.isEmpty()) st.push(i);          // unmatched ')' → new base
                else best = Math.max(best, i - st.peek());
            }
        }
        return best;
    }

    // O(1) space variant: two passes, reset on imbalance.
    public static int longestValidParenthesesO1(String s) {
        int left = 0, right = 0, best = 0;
        for (int i = 0; i < s.length(); i++) {         // left → right
            if (s.charAt(i) == '(') left++; else right++;
            if (left == right) best = Math.max(best, 2 * right);
            else if (right > left) { left = 0; right = 0; }
        }
        left = right = 0;
        for (int i = s.length() - 1; i >= 0; i--) {    // right → left catches "(()"
            if (s.charAt(i) == '(') left++; else right++;
            if (left == right) best = Math.max(best, 2 * left);
            else if (left > right) { left = 0; right = 0; }
        }
        return best;
    }

    public static void main(String[] args) {
        assert longestValidParentheses("(())") == 4;
        assert longestValidParentheses(")()())") == 4;     // the LeetCode classic
        assert longestValidParentheses("(()") == 2;        // left-imbalanced
        assert longestValidParentheses(")(") == 0;
        assert longestValidParentheses("()(()") == 2;      // embedded valid run
        assert longestValidParentheses("") == 0;

        assert longestValidParenthesesO1("(()") == 2;      // the pass that catches this
        assert longestValidParenthesesO1(")()())") == 4;
        assert longestValidParenthesesO1("((()))") == 6;

        System.out.println("longestValidParentheses(\"(()\")  = " + 2);
        System.out.println("longestValidParentheses(\")()())\") = " + 4);
        System.out.println("longestValidParentheses(\"((()))\") = " + 6);
        System.out.println("D14 PASS");
    }
}