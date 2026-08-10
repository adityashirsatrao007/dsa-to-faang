# 09 · Bit Manipulation — the elegant ~15 problems

> Bit manipulation problems are small in number but high-impact. They are pure pattern-matching: XOR toggles, `&1` parity, `lowbit` to isolate the last set bit, shifts to multiply/divide. Once you internalize the 5 core tricks, the set of known problems becomes trivial.

---

## 1. INTUITION — numbers are binaries

```
5  = 0b101        -5 = two's complement of 5
bit 	1  0  1
           ^  23 (2), 22 (4), 21 (2), 20 (1) weights
```

| Trick | Expression | Use |
|-------|-----------|-----|
| Check i-th bit | `(x >> i) & 1` | read bit |
| Set i-th bit | `x |= 1 << i` | set |
| Clear i-th bit | `x &= ~(1 << i)` | unset |
| Toggle i-th bit | `x ^= 1 << i` | flip |
| Last set bit (lowbit) | `x & -x` | isolate |
| XOR same values cancels | `x ^ x == 0` | find the odd one out |
| Parity | `x & 1` | odd/even |
| Is power of 2 | `x > 0 and (x & (x-1)) == 0` | only one bit set |
| Multiply/divide by 2 | `x << 1` / `x >> 1` | fast scaling |
| Count set bits | `bin(x).count('1')` or `x & (x-1)` loop | popcount |

---

## 2. THE MAGIC PROPERTIES (with proofs)

### XOR as cancellation
`a XOR a = 0`, `a XOR 0 = a`, commutative. So XOR-ing an array where every number appears **twice** except one cancels all pairs => result is the unique number.

**Single Number:**
```python
def singleNumber(nums):
    res = 0
    for x in nums: res ^= x
    return res
```
Dry run `[4,1,2,1,2]`: 
- start 0 ^4=4 ^1=5 ^2=7 ^1=6 ^2=4 → **4** ✓ (pairs canceled)
- **O(n)** time, **O(1)** space — the "beat the hash map" answer.

### Power of two
A power of two has exactly one `1` bit; `x-1` flips all lower bits. So `x & (x-1)` clears the lowest set bit → zero means single bit → power of two.

### lowbit `x & -x`
`-x = ~x + 1` (two's complement). This isolates the *lowest* set bit — used in Fenwick trees, subsets by bitmask, and "divide and conquer on bits" problems.

---

## 3. THE FAMILY OF 15 CLASSIC PROBLEMS

| # | Problem | Trick |
|---|---------|-------|
| 1 | Single Number | XOR |
| 2 | Single Number II (appears 3x) | bit-by-bit count %3 |
| 3 | Counting Bits | `dp[i] = dp[i>>1] + (i&1)` |
| 4 | Power of Two | `x & (x-1)==0` |
| 5 | Reverse Bits | iterate 32 bits, shift-accumulate |
| 6 | Number of 1 Bits | `x &= x-1` loop count |
| 7 | Bitwise AND of Range | clear trailing bits until equal |
| 8 | Missing Number | XOR with indices (cancel pairs) |
| 9 | Sum of Two Integers (no +/-) | carry via `&`, sum via `^` loop |
| 10 | Maximum XOR of Two Numbers | trie over bits (also trie module) |
| 11 | Subsets via bitmask | `for mask in 0..2^n-1` build set |
| 12 | Hamming Distance | popcount of `x^y` |
| 13 | Divide Two Integers (no /) | doubling via shifts |
| 14 | Count Different Bits in Pairs | bit-pair frequency math |
| 15 | Gray code | `i ^ (i>>1)` |

---

## 4. 0 → OPTIMAL: "Counting Bits" (bit-DP — bridge into DP)

**Problem:** for each i in 0..n, count 1-bits.

**v0 Per number popcount:** `bin(i).count('1')` → O(n log n) (each number has log n bits).

**v1 Optimal O(n):** integer i's bits = `i>>1` (all bits shifted down) plus the new last bit.
```python
def countBits(n):
    dp = [0]*(n+1)
    for i in range(1, n+1):
        dp[i] = dp[i >> 1] + (i & 1)
    return dp
```
Dry run `n=5`:
| i | i>>1 | dp[i>>1] | i&1 | dp[i] |
|---|------|----------|-----|-------|
| 1 | 0 | 0 | 1 | 1 |
| 2 | 1 | 1 | 0 | 1 |
| 3 | 1 | 1 | 1 | 2 |
| 4 | 2 | 1 | 0 | 1 |
| 5 | 2 | 1 | 1 | 2 |
Result `[0,1,1,2,1,2]` ✓. **O(n) time, O(n) space.** *Derivation: shifting right by 1 reduces the problem to a smaller already-computed index — this is top-down DP structure at the bit level.*

---

## 5. WHEN bit manipulation is the "aha" — signals

| Signal | Bit move |
|--------|----------|
| "pair everything, one unpaired" | XOR |
| "only appear once/odd count" | XOR / bit counting |
| "power of 2 (no loop/rec)" | `x&(x-1)` |
| "flip/set/clear a specific bit" | masks |
| "subsets", "combinations small n" | bitmask iteration |
| "no division/multiplication" | shift-based doubling |
| "max XOR", "unique number among many" | trie over bits |
| "consecutive numbers 0..n missing one" | XOR with index |

**Anti-signal:** For strings/non-integers or when n big, bit masks blow up (2^n states) — use hashing/backtracking instead.

---

## 6. Interview talk-track

> "Numbers are binary so I look for a bit-level invariant. Since XOR cancels pairs (a^a=0), XORing the whole array leaves the only unpaired element. That's O(n) time and O(1) extra space — better than the hash-map version."

---

**Next:** [`10-math-tricks.md`](10-math-tricks.md)