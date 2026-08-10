"""
04 · VALID PARENTHESES  —  Stack  (pattern: LIFO nesting)

PROBLEM: does every closing bracket match the most recent open of same type?

1) BRUTE:   try every pair matching — messy, wrong for nesting.
2) INSIGHT: nesting has LIFO structure → a stack is the natural fit.
            A closing bracket must match the TOP of the stack (most recent open).
3) OPTIMAL: push opens; on close, check it matches stack top; empty = valid.
4) DRY RUN  "({[]})":
    char   action         stack
     (      push            ( 
     {      push            ( {
     [      push            ( { [
     ]      pop top '[' ok  ( {
     }      pop top '{' ok  (
     )      pop top '(' ok  (empty)  -> VALID
"""


def is_valid(s: str) -> bool:
    st = []
    pair = {")": "(", "]": "[", "}": "{"}
    for ch in s:
        if ch in pair:                      # closing
            if not st or st.pop() != pair[ch]:
                return False
        else:
            st.append(ch)                   # opening
    return not st


if __name__ == "__main__":
    assert is_valid("()[]{}") is True
    assert is_valid("({[]})") is True
    assert is_valid("(]") is False
    assert is_valid("([)]") is False
    assert is_valid("") is True
    print("Valid Parentheses: all dry-run cases pass. Time O(n), space O(n).")