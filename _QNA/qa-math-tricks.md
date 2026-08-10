<details>
<summary><b>The interviewer will ask about Math Tricks — GCD, primes, modular arithmetic</b></summary>

**Q: "How does Euclid's GCD algorithm work and how fast is it?"**
A: "gcd(a, b) = gcd(b, a mod b) until the remainder is 0. Each step shrinks the inputs at least by halving, so it's O(log min(a, b)) — a handful of steps even for numbers in the billions. Iterative version — no recursion overhead — and it handles the 'reduce fractions / find common factors' family."

**Q: "Sieve of Eratosthenes — why is it O(n log log n)?"**
A: "Every composite n is marked by its smallest prime factor. The harmonic-sugar total work ≈ n·(1/2 + 1/3 + 1/5 + …) ≈ n·log log n. The card on interviews: 'find primes up to n' is the sieve, and it beats checking each number by trial division (O(n√n))."

**Q: "Modular arithmetic in coding problems — what's the central rule?"**
A: "(a · b) % m == ((a % m) · (b % m)) % m — you can reduce separately and combine. It prevents overflow, which is exactly why Java solutions to huge multiplication ('product of two large numbers mod 10^9+7') distribute the mod. Also: subtraction needs +m to keep non-negative; division needs modular inverse — avoid division in mod unless you know the inverse (Fermat, for prime m)."

**Q: "Modular exponentiation — how do you do a^b % m fast?"**
A: "Binary exponentiation (exponentiation by squaring): repeatedly square the base, multiply when the current exponent bit is 1. O(log b) — versus O(b) by naive loop. b can be 10^18 with ease. Right-shift the exponent, square-and-maybe-multiply is the memoizable frame."

**Q: "Why do interview problems say 'mod 10^9 + 7'?"**
A: "10^9+7 is a LARGE PRIME. Large so results fit 32-bit-safe (just under 2^30), prime so modular-inverse tricks (Fermat's little theorem) work if division is ever needed, and standard so everyone's answers agree. Seeing it means 'keep numbers bounded with modulo arithmetic'."

**Q: "Counting / combinatorics primitives — permutations vs combinations?"**
A: "Permutations P(n,k) = n!/(n-k)! — ORDER matters (how many ways to arrange k of n). Combinations C(n,k) = n!/(k!(n-k)!) — order doesn't (choose k from n). Interviews rarely require computing them directly; they appear as 'count ways to arrange/select' which is usually DP. But knowing which formula applies to 'arrange' vs 'select' is an easy correctness signal."

</details>