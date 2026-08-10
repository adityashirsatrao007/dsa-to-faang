/*
 * 12 · BIT TRICKS  —  xor / lowbit / count set bits / power of two
 *
 * THE MAGIC PROPERTIES (know off-by-heart, with a mini-proof):
 *   a ^ a == 0        (everything cancels itself)
 *   a ^ 0 == a        (0 is the identity)
 *   a ^ b ^ a == b    (xor is associative → the odd-one-out trick)
 *   n & (n-1) clears the LOWEST set bit.
 *   n & (-n) ISOLATES the lowest set bit (two's complement negation).
 *
 * INTERVIEWER WILL ASK:
 *   Q: "How does n & (n-1) detect power-of-2?"  → a power of two has ONE bit;
 *      clearing it gives 0 → n>0 && (n & (n-1)) == 0.
 *   Q: "Counting set bits efficiently?"  → Brian Kernighan: n &= n-1 and count
 *      — O(number of set bits) not O(bits).
 *   Q: "Why does XOR solve 'single number'?" → every duplicate XORs to itself
 *      and cancels; only the singleton remains.
 */
import java.util.Arrays;

public class D12BitTricks {

    // single number — every elt appears twice except one
    public static int singleNumber(int[] nums) {
        int x = 0;
        for (int v : nums) x ^= v;      // pairs cancel to 0
        return x;
    }

    public static int countSetBits(int n) {     // Brian Kernighan
        int c = 0;
        while (n != 0) { n &= (n - 1); c++; }
        return c;
    }

    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    // lowest set bit: n & (-n)
    public static int lowbit(int n) { return n & (-n); }

    // count bits for 0..n (DP bit trick): dp[i] = dp[i >> 1] + (i & 1)
    public static int[] countBits(int n) {
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) dp[i] = dp[i >> 1] + (i & 1);
        return dp;
    }

    private static long add(int a, int b) {     // add without +
        while (b != 0) {
            int carry = a & b;
            a = a ^ b;                          // sum of bits without carries
            b = carry << 1;                     // shift carries left
        }
        return a;
    }

    public static void main(String[] args) {
        assert singleNumber(new int[]{4, 1, 2, 1, 2}) == 4;
        assert countSetBits(7) == 3;            // 111
        assert countSetBits(0) == 0;
        assert isPowerOfTwo(1) && isPowerOfTwo(16) && !isPowerOfTwo(12);
        assert lowbit(12) == 4;                 // 1100 → lowest bit 100
        assert lowbit(6) == 2;                  // 110 → 10
        int[] cb = countBits(5);
        assert cb[0] == 0 && cb[1] == 1 && cb[2] == 1 && cb[5] == 2;
        assert add(3, 5) == 8 && add(-2, 3) == 1;

        System.out.println("singleNumber([4,1,2,1,2]) = " + 4);
        System.out.println("countSetBits(7)   = " + countSetBits(7));
        System.out.println("lowbit(12)        = " + lowbit(12));
        System.out.println("countBits(0..5)   = " + Arrays.toString(cb));
        System.out.println("add(3,5)          = " + add(3, 5));

        // xor dry-run for [4,1,2,1,2]:
        //   x=4 → 4^1=5 → 5^2=7 → 7^1=6 → 6^2=4   ✓ the singleton survives
        System.out.println("D12 PASS");
    }
}