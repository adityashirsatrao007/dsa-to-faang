# 03 · Company Breakdown — Google, Amazon, Meta, Microsoft, Apple(+more)

> Each company runs interviews differently. Knowing *their* style lets you spend prep time where it pays. This module synthesizes real interview experiences, public frequency data, and recruiter guidance.

---

## The 4-round common structure (SDE I/II)

| Round | Type | Length | Focus |
|-------|------|--------|-------|
| 1-2   | **Phone screen** (or OA first) | 45-60 min | 1-2 easy-medium problems, generalist |
| 3-4   | **Coding onsite** | 45-60 min each | medium-hard, talk-heavy |
| 5     | **Behavioral / Leadership** | 30-45 min | STAR answers, company values |
| 6     | **System design** (SDE II+ or senior) | 60 min | design a service (see note) |

> For **internships / campus**: often 1-2 coding rounds + 1 HR, no system design. The DSA part is *identical* to what's in this repo.

---

## 1. GOOGLE — the "think out loud" company

**Style:** Google literally instructs: *"communicate your thought process."* Problems are optimized-heavy; they push for the *derivation*, not the memorized solution. L4 interviews historically loaded toward graphs + tricky greedies/Dp. "GCA" (Googleyness) rounds test how you handle ambiguity.

**Prep priorities (by frequency):**
1. Graphs (BFS/DFS, topo, Dijkstra)
2. Arrays / hash / two pointers & windows (bread-and-butter middles)
3. Backtracking + tricky greedy
4. DP (1D more than 2D at junior levels)
5. Binary search on answer

**Signature behaviors they score:** clarifying questions, space-time trade-off conversation, "I can also do X but here's the trade".

> Interviewer golden line from this repo: *"Let me restate, then the naive cost is ..., the waste is ..., so I'll ..."*

---

## 2. AMAZON — trees, LPs, chase the follow-ups

**Style:** every coding round is Booked with **Leadership Principles (LPs)** in the back of the interviewer's mind. They ask follow-ups relentlessly: "how would it change if the data were sorted? if it were 10x bigger? if memory were tight?" Trees are famously common; arrays/hash/sliding windows too.

**Prep priorities:**
1. Trees (BST operations, traversals, LCA, path sums)
2. Arrays / hash / windows / two pointers
3. Stacks (monotonic), heaps
4. DP mediums + greedy

**The Amazon follow-up tell:** always know your complexity *and* the "what if" variations. Practice paraphrasing requirements back (they love "let me make sure I understand").

**Behavioral (14 LPs):** Customer Obsession, Ownership, Invent & Simplify, Are Right A Lot, Learn & Be Curious, Hire & Develop Best, Insist on Highest Standards, Think Big, Bias for Action, Frugality, Earn Trust, Dive Deep, Deliver Results, Have Backbone. **STAR 3 of them cold.** See `05-behavioral.md`.

> Interviewer golden line: *"I'll propose the brute force first — O(n²) — then take it to O(n) with a window because contiguous …"*

---

## 3. META — speed, arrays, and pattern-fusion

**Style:** the fastest expectations. In 45 minutes they want 2-3 problems solved, usually easy-medium, heavy on arrays/strings/windows. They prize *moving quickly and cleanly*. Cadence shocks people — practice timed solves. Behavioral talks run on Meta's "5 values" (Move Fast, Focus on Impact, etc.).

**Prep priorities:**
1. Arrays / strings / hash / two pointers / sliding window (the entire medium canon)
2. Intervals & stacks (service-driver culture → interval/queue patterns)
3. Light graph + tree basics (topological and DFS matters)
4. 1D DP

**Signature drill:** set a 45-min timer; solve 3 mediums with full S.H.A.R.P. in one sitting. Aim to have a full solution by minute 20-25.

---

## 4. MICROSOFT — DP + the "hindsight" question

**Style:** friendlier tone, but harder near the end. Microsoft interviewers are known to ask **DP** proportionally more, plus "what would you do differently / hindsight" reflection at the end of each round. They grade approach + communication heavily and ask you to walk your thought stream.

**Prep priorities:**
1. DP (their signature) — 1D/2D, coin change, subsequence, knapsack, matrix
2. Arrays / hash / windows / two pointers
3. Trees and linked lists
4. Binary search variants

**The "what would you do differently" closing question** — always have one answer ready: *"If I had more time I'd explore the O(log n) space-optimized variant and add property-based tests."*

---

## 5. APPLE — practical, mutable, device-tied

**Style:** Apple leans on OOP-tinted questions (mutable objects, custom structures, design-lite), arrays, trees, and sometimes iOS/embedded-flavored twists. They like candidates who discuss *real-world perf* and trade-offs over pure theory.

**Prep priorities:** same core DSA as above, plus: explain how arrays cache, when a linked list genuinely helps, and how you'd bound memory on constrained devices.

---

## 6. OTHER top MNCs quick reference

| Company | Signature | Prep note |
|---------|-----------|-----------|
| **Uber / Lyft** | lots of graph + shortest-path + streaming-style | practice grid searches & Dp |
| **Bloomberg** | terminal-speed coding, arrays/strings/trees heavy | timed medium sprints |
| **Atlassian** | product-minded, design-lean rounds, DSA standard | nail the behavioral arc |
| **Salesforce / Oracle** | DB-adjacent, SQL touches, classic mediums | arrays + core DSA |
| **Netflix** | strong behavioral, fewer algorithmic extremes | moderate DSA + culture fit |
| **Adobe / Cisco / Intuit** | OCR of the same canon; SQL may appear | same this repo — just lighter |

**Universal truth:** ~80% of problems across all five FAANG + MNCs come from the **same ~60-problem canon**. That's exactly what `06-company-question-bank.md` contains.

---

## 7. Adapt your talk-track per company

| Company | Tone to strike | Example opener |
|---------|----------------|----------------|
| Google | analytical, derivation-forward | "The reason it stays O(n) is amortized — right and left each move n times." |
| Amazon | decisive, LP-tinted | "I want to be customer-obsessed about the data flow here — let's optimize the hot path." |
| Meta | fast, no fluff | "Clearest approach: window + last-seen map. Writing it now." |
| Microsoft | warm, reflective | "Let me walk you through what I'd do differently with hindsight." |
| Apple | practical, product-aware | "On-device, memory is tight — the O(1) space variant matters more than the constant." |

---

**Excalidraw:** none (text) · **Next:** [`04-interviewer-psychology.md`](04-interviewer-psychology.md)