# 10 · Math Tricks — GCD, primes, modular arithmetic for interviews

> Most "math" coding questions are thin disguises for: GCD, prime sieving, modular exponentiation, factorials, and pigeonhole/counting. Learn the five tools below and the rest of the family becomes recognizable.

---

## 1. GCD via Euclid — O(log min(a,b))

```python
def gcd(a, b):
    while b:
        a, b = b, a % b
    return a
```
**Complexity O(log(min(a,b)))** — each step shrinks one operand by at least ~half-like factor (Euclid's lemma). *Derivation talk: "Each iteration replaces (a,b) with (b, a mod b), which is strictly smaller; the number of steps is bounded by log of the smaller number."*

**Uses:** GCD of array, simplify fractions, "pairs whose sum divisible", water-jug problems.

---

## 2. Primes — Sieve of Eratosthenes O(n log log n)

```python
def sieve(n):
    is_prime = [True]*(n+1)
    is_prime[0] = is_prime[1] = False
    for i in range(2, int(n**0.5)+1):
        if is_prime[i]:
            for j in range(i*i, n+1, i):
                is_prime[j] = False
    return [i for i in range(n+1) if is_prime[i]]
```
**Why O(n log log n):** for each prime p, we mark multiples starting at p² — work ≈ n/2 + n/3 + n/5 + … = n × (sum of reciprocals of primes) = n log log n. **Space O(n).**
*The classic interview ask — "count primes below n" — answer the sieve and its complexity correctly; it separates candidates.*

---

## 3. Modular exponentiation — O(log n)

```python
def mypow(a, b, mod):
    res = 1
    while b:
        if b & 1: res = res * a % mod
        a = a * a % mod
        b >>= 1
    return res
```
**Why O(log n):** b halves each step (b >>= 1). Powers double each iteration (`a = a²`). **The dry run** `a=2,b=10,mod=1000`:
| b | a (squared) | res |
|---|-------------|-----|
| 10 (even, skip) | 4 | 1 |
| 5 (odd) res=4 | 16 | 4 |
| 2 (even) res=4 | 256 | 4 |
| 1 (odd) res=4*256=1024 mod 1000=24 | — | 24 |
Result **24** ✓ (2^10=1024). O(log n) time, O(1) space.

**Uses:** pow modulo for crypto-style, "k-th power last digit", p001-style math problems.

---

## 4. Counting / combinatorics primitives

- **nCr** — Pascal's rule `C(n,k) = C(n-1,k-1) + C(n-1,k)` computed by DP table O(nk).
- **Factorials mod p** — precompute `fact[i] = fact[i-1]*i % p`, then inverse (Fermat) — advanced, rarely needed.
- **Pairs/triplets counting** — frequency arrays and products: e.g., "number of pairs summing to X" (hash). 
- **Pigeonhole** — if you have n+1 items in n boxes, one box has ≥2: used in "cycle detection" justification (Floyd's) and "contain duplicates" math.

---

## 5. Other recurring math problems + quick instincts

| Problem | Tool | Why that tool |
|---------|------|--------------|
| Ugly Number, Nth Ugly | DP with pointers | counting sequence |
| Factorial trailing zeroes | count factors of 5 | each 5×2 → one trailing zero |
| Happy Number | hash set / Floyd | cycle detection on squared digits |
| Integer to Roman | greedy table | descending division |
| Reverse Integer | mod/div 10 with overflow guard | digit extraction |
| Missing Number | XOR / sum formula | n(n+1)/2 |
| Find Majority Element | Boyer-Moore O(n) O(1) | candidate + counter |
| Rectangle/area geometry | math formulas | coordinate geometry |

---

## 6. Interview talk-track (math)

> *"Euclid's algorithm: repeatedly (a,b) → (b, a mod b); each step is log-shrinking, so O(log n). For primes I'll use the sieve — for each prime p, mark multiples from p², giving O(n log log n) total and O(n) memory. Modular exponentiation doubles the base and halves the power every step, so it's O(log n)."*

---

**Practice:** question-bank math section · **Next:** [`../_THINKING/01-problem-solving-framework.md`](../_THINKING/01-problem-solving-framework.md)