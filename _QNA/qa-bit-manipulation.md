<details>
<summary><b>The interviewer will ask about Bit Manipulation — the elegant fifteen</b></summary>

**Q: "Why does XOR find the single non-duplicate number?"**
A: "XOR properties: a^a = 0 (pairs cancel), a^0 = a (identity), and XOR is commutative. In 'every number appears twice except one', all pairs XOR to 0 and only the singleton survives: 4^1^2^1^2 = 4. One pass, O(1) space — try saying that's possible with arrays and watch an interviewer smile."

**Q: "n & (n-1) — what does it do and what does it power?"**
A: "Clears the LOWEST set bit. It powers: (1) power-of-2 check — a power of two has exactly one bit, so clearing it gives 0: `n>0 && (n & (n-1)) == 0`; (2) Brian Kernighan's bit-count: repeatedly clear the lowest bit and count — O(number of set bits), not O(32)."

**Q: "How do you isolate the lowest set bit — n & (-n)?"**
A: "In two's complement, -n = ~n + 1, which flips all bits below the lowest 1 and keeps that bit. So n & (-n) yields a power-of-two containing just the lowest set bit. Used in: Fenwick trees, divisor-sum loops (i += i & -i), and 'is the k-th bit set?' alternates."

**Q: "Is n-th bit set? / set or clear a specific bit?"**
A: "(n >> k) & 1 tests the k-th bit. Set: n |= (1 << k). Clear: n &= ~(1 << k). Toggle: n ^= (1 << k). These four one-liners cover 80% of bit manipulation and show you actually understand masks, not just XOR tricks."

**Q: "Counting bits for 0..n can be DP — how?"**
A: "dp[i] = dp[i >> 1] + (i & 1). Because shifting right removes the last bit, and the last bit is 0 or 1. So popcount(5) = popcount(2) + 1 = 1 + 1 = 2. That tiny recurrence converts a 32×n problem into O(n) — and it's a beautiful bridge into 'bit DP'."

**Q: "When does bit manipulation get you points instead of just weird code?"**
A: "When the problem is a genuinely bit-flavored one: powers of two, counts of set bits, XOR-pairing, subset enumeration via a bitmask (2ⁿ subsets). If bit tricks are merely a harder way to write normal math, don't showboat — readability wins. Use them where they ARE the intended insight."

</details>