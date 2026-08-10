/*
 * 04 · VALID PARENTHESES  —  Stack   (pattern: matching by symmetry)
 *
 * PROBLEM:  "()[]{}" → true, "(]" → false, "([)]" → false, "{[]}" → true.
 *
 * INTUITION: this is a nested-structure problem. When you see a CLOSER,
 *   the thing it closes must be the MOST-RECENT unclosed opener → LIFO → Stack.
 *
 * INTERVIEWER WILL ASK:
 *   Q: "Why a stack and not a counter?"  →  a single counter can't remember
 *      WHICH kind of bracket is pending; nesting needs order, not just counts.
 *   Q: "Why do you push the closer instead of the opener (the classic trick)?"
 *      →  push the EXPECTED closer; then a reaching character can be compared
 *      with a bare peek() — no if/else chain for three bracket types.
 *   Q: "What if I only have ONE bracket type?"  →  treat it as a counter, O(1) space.
 *
 * COMPLEXITY:  O(n) time, O(n) space.
 */
import java.util.*;

public class D04ValidParentheses {
    public static boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(') stack.push(')');
            else if (c == '[') stack.push(']');
            else if (c == '{') stack.push('}');
            else if (stack.isEmpty() || stack.pop() != c) return false;
            // closer with a matching expected on top → fine; else invalid
        }
        return stack.isEmpty();          // leftover unclosed openers → invalid
    }

    public static void main(String[] args) {
        assert isValid("()") && isValid("()[]{}") && isValid("{[]}");
        assert !isValid("(]");
        assert !isValid("([)]");
        assert !isValid("(");
        assert isValid("((()))");
        assert isValid("");
        System.out.println("isValid(\"{[]}\") = " + isValid("{[]}"));
        System.out.println("isValid(\"([)]\") = " + isValid("([)]"));

        // dry-run "( [ { } ] )":
        //   push ')'    → [ ) ]
        //   push ']'    → [ ) ] ]
        //   push '}'    → [ ) ] } ]
        //   '}' pops }  → [ ) ] ]
        //   ']' pops ]  → [ ) ]
        //   ')' pops )  → [ ]  → empty → true
        System.out.println("D04 PASS");
    }
}