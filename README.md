# DSA: Zero → FAANG & Top MNCs  [🏠 Home]

> The **only** DSA resource you need. Built to be 100% self-contained: no YouTube, no Udemy, no scattered blogs. Everything — concept → WHY → time-complexity derivation → 0-to-best approach → dry-run → interviewer talk-track — lives inside this repo.

```text
┌────────────────────────────────────────────────────────────────────┐
│  DSA-ZERO-TO-FAANG  ·  Zero knowledge → Top MNC offer               │
│  Concept ▶ Intuition ▶ Complexity derivation ▶ Optimal solution    │
│  ▶ Dry-run ▶ Interview answer    (no rote memorization, ever)       │
└────────────────────────────────────────────────────────────────────┘
```

---

## Table of Contents
1. [How to use this repo (the method)](#-how-to-use-this-repo--the-method)
2. [The 12-Week Roadmap](#2-the-12-week-roadmap)
3. [Complete Syllabus Map (what exists here)](#3-complete-syllabus-map)
4. [Big-O Master Chart](#4-big-o-master-chart)
5. [The Problem-Solving Framework (how to think)](#5-the-problem-solving-framework)
6. [Company Round Structure & What They Ask](#6-company-round-structure--what-they-ask)
7. [Module Library](#7-module-library)
8. [Visuals & Diagrams Index](#8-visuals--diagrams-index)
9. [Daily Practice Protocol](#9-daily-practice-protocol)
10. [Final Interview-Day Checklist](#10-final-interview-day-checklist)

---

## ⭐ How to use this repo — the method

This repo follows the **REVERSE-BLACKBOX method**. For every topic you will find these 7 layers, always in this order:

```mermaid
graph LR
    A[1. INtuITION<br/>WHY does this exist?] --> B[2. DefiniTION<br/>what IS it exactly]
    B --> C[3. TIME COMPLEXITY<br/>how is it DERIVED, not memorized]
    C --> D[4. When to use<br/>signal words + red flags]
    D --> E[5. 0-to-OPTIMAL<br/>brute → optimized walk]
    E --> F[6. DRY RUN<br/>hand-traced example table]
    F --> G[7. INTERVIEW TALK-TRACK<br/>exact words to say]
```

It is numbered `01-` … `07-` inside **every** module file. **Never skip layer 3** — that is the single biggest deal-breaker in FAANG on-sites. Interviewers probe complexity relentlessly.

> **Core belief baked into this repo:** You don't by-heart algorithms. You learn the *signals* that tell you *which tool* to reach for, and the *derivation* that proves *why* it's fast. Interviewers ask "why?" more than "what?".

---

## 2. The 12-Week Roadmap

A zero-to-ready plan. Week N = new topic + mixed revision of prior weeks. Spend **1.5–2 hrs/day**, 6 days/week.

| Week | Topic | Output Milestone |
|------|-------|------------------|
| 1 | Foundations: Big-O, recursion, arrays, strings | Derive complexity of any nested loop by eye |
| 2 | Hash maps (the #1 FAANG tool), two pointers, prefix sums | Same/1-pass/space-time tradeoff instinct |
| 3 | Sliding window (fixed & variable) + binary search | Recognize window vs. search instantly |
| 4 | Linked lists + stacks + queues | Reverse/merge/find-middle blindfolded |
| 5 | Recursion + backtracking (permutations, subsets, combinations, N-Queens) | Draw recursion tree before writing code |
| 6 | Trees: traversals, BST, DFS/BFS on trees | Every traversal iterative + recursive |
| 7 | Heaps + greedy + intervals | Meet-in-the-queue pattern for Top-K |
| 8 | Graphs: BFS/DFS, topo sort, Dijkstra, union-find | Convert any problem to a graph model |
| 9 | Dynamic Programming I: 1D (memoization → tabulation → optimization) | Solve 20 classic 1D problems |
| 10 | DP II: 2D, LCS, LIS, knapsack, matrix | Draw the DP table for any 2D recurrence |
| 11 | Bit manipulation + trie + misc (randomized, math) | Solve bitmask subset / XOR classics |
| 12 | **Full mock interviews** — 2 problems/day, timed, talk-through only | Zero hints needed, clean complexity derivation |

> Full detail + daily timetable: [`_ROADMAP/01-roadmap.md`](_ROADMAP/01-roadmap.md)

---

## 3. Complete Syllabus Map

Everything below exists in this repo as a full module.

```mermaid
flowchart LR
    subgraph Foundations
        F1[Big-O & Complexity]
        F2[Recursion]
        F3[Arrays]
        F4[Strings]
    end
    subgraph Core
        C1[Hash Maps]
        C2[Two Pointers]
        C3[Sliding Window]
        C4[Binary Search]
    end
    subgraph LinearDS
        L1[Linked Lists]
        L2[Stacks & Queues]
    end
    subgraph Explore
        E1[Backtracking]
        E2[Trees & BST]
        E3[Heaps & Greedy]
    end
    subgraph Advanced
        A1[Graphs]
        A2[Dynamic Programming]
        A3[Bit Manipulation]
        A4[Trie & Misc]
    end
    F1 --> C1 --> L1 --> E1 --> A1
    F2 --> E1 --> A2
    F3 --> C2 --> C3 --> C4 --> E2
    E2 --> E3 --> A3
    A1 --> A4
```

---

## 4. Big-O Master Chart

How fast can things get? Full derivations live in [`_FOUNDATIONS/01-time-complexity.md`](_FOUNDATIONS/01-time-complexity.md).

```
O(1)        constant      hash lookup, array index        "one step, always"
O(log n)    logarithmic   binary search, balanced tree    "halve problem each time"
O(n)        linear        single pass                     "touch each item once"
O(n log n)  linearithmic  merge/quick/heap sort           "divide + merge each round"
O(n²)       quadratic     nested loops over same array    "pair them all"
O(n³)       cubic         triple nested loops             "triples"
O(2ⁿ)       exponential   subsets / recursive with 2 branches  "branching tree"
O(n!)       factorial     permutations                    "all orderings"
```

```mermaid
xychart-beta
    title "n = 10⁶ — how many operations per complexity"
    x-axis ["O(1)","O(log n)","O(n)","O(n log n)","O(n²)"]
    y-axis "operations" 0 --> 1e12
    bar [1, 20, 1000000, 20000000, 1000000000000]
```

> **Derivation instinct cheat-sheet:** loops multiply · divide-and-conquer gives `log` · recursion = count nodes in recursion tree · DP = fill grid dimensions · Two pointers = each element visited once.

---

## 5. The Problem-Solving Framework

No matter the problem, follow **S.H.A.R.P.** — six fixed steps you run out loud in an interview.

| Step | Action | What you say |
|------|--------|--------------|
| **S** | State the problem back + clarify | "So I need to find the longest contiguous subarray where … is that right?" |
| **H** | Hash out examples (incl. edge cases) | "If input is empty … if all same … if duplicates …" |
| **A** | Articulate a brute force first | "Naively I'd try every pair/window … that's O(n²) because …" |
| **R** | Reason about the bottleneck | "The nested loop is the problem; each inner step redoes work." |
| **P** | Produce the optimal approach | "What if I keep the running total and just move one pointer?" |
| **T** | Test with a **dry run**, then optimize, then complexity | "Trace: left=0, right=1 … sum=… ; time O(n), space O(1) because …" |

Deep dive with worked example: [`_THINKING/01-problem-solving-framework.md`](_THINKING/01-problem-solving-framework.md)

---

## 6. Company Round Structure & What They Ask

Typical on-site = **4–5 rounds** of 45–60 min. Breakdown below is the real pattern observed across Google/Amazon/Meta/Microsoft/Apple.

| Round | What actually happens | Prep focus in this repo |
|-------|----------------------|-------------------------|
| Coding 1 (usually easiest) | Warm-up, or one medium. Assesses whether you can code what you say | Arrays, Hash, Two Pointers, Strings |
| Coding 2 | One medium→hard, conversation-heavy. **This is where hints are tested.** | Sliding Window, Binary Search, Trees, Backtracking |
| Coding 3 | Hard. Often a "pattern fusion" (e.g., sort + two pointers, tree + DP) | Graphs, Heaps, DP, Greedy |
| System Design (SDE II+) | Design a service; junior roles may skip | See link section |
| Behavioral / Leadership | STAR answers tied to company values | [`_INTERVIEW/05-behavioral.md`](_INTERVIEW/05-behavioral.md) |

**Company personality (what each one loves):**

| Company | Loves | Famous for | Inside this repo |
|---------|-------|-----------|------------------|
| **Google** | Graphs, hard-to-spot optimizations, "GCA" behavioral | Speed + correctness under pressure | [`_INTERVIEW/03-company-breakdown.md`](_INTERVIEW/03-company-breakdown.md) |
| **Amazon** | Trees, LBSP (leadership principles), follow-ups | 14 LPs + code every round | same |
| **Meta** | Fast coding, arrays/strings, pattern speed | 2–3 problems in 45 min | same |
| **Microsoft** | DP, hindsight ("would/could/done differently") | friendly, gets progressively harder | same |
| **Apple** | Practical mutability-of-object problems | tie everything to real devices | same |

> Full breakdown, per-company round scripts, and **100+ tagged company questions**: [`_INTERVIEW/03-company-breakdown.md`](_INTERVIEW/03-company-breakdown.md) and [`_INTERVIEW/06-company-question-bank.md`](_INTERVIEW/06-company-question-bank.md)

---

## 7. Module Library

### Foundations
| # | Module | Core skill | Link |
|---|--------|-----------|------|
| 1 | Time & Space Complexity | Derive any complexity from code | [`_FOUNDATIONS/01-time-complexity.md`](_FOUNDATIONS/01-time-complexity.md) |
| 2 | Complexity Mastery (all asymptotics + proofs) | Prove with math, no guessing | [`_FOUNDATIONS/02-complexity-mastery.md`](_FOUNDATIONS/02-complexity-mastery.md) |
| 3 | Recursion (the gateway to everything) | Draw recursion trees, trust the stack | [`_FOUNDATIONS/03-recursion.md`](_FOUNDATIONS/03-recursion.md) |

### Thinking
| # | Module | Core skill | Link |
|---|--------|-----------|------|
| 4 | Problem-Solving Framework (S.H.A.R.P.) | Never go blank again | [`_THINKING/01-problem-solving-framework.md`](_THINKING/01-problem-solving-framework.md) |
| 5 | Pattern Recognition Map | "Which tool?" decision tree | [`_THINKING/02-pattern-recognition.md`](_THINKING/02-pattern-recognition.md) |

### Data Structures
| # | Module | Core skill | Link |
|---|--------|-----------|------|
| 6 | Arrays | The canvas every problem is drawn on | [`_DATA-STRUCTURES/01-arrays.md`](_DATA-STRUCTURES/01-arrays.md) |
| 7 | Strings | Char tricks, windowing, amortization | [`_DATA-STRUCTURES/02-strings.md`](_DATA-STRUCTURES/02-strings.md) |
| 8 | Hash Maps & Sets | O(1) lookup — the #1 interview weapon | [`_DATA-STRUCTURES/03-hash-maps.md`](_DATA-STRUCTURES/03-hash-maps.md) |
| 9 | Linked Lists | Pointer analysis, slow-fast | [`_DATA-STRUCTURES/04-linked-lists.md`](_DATA-STRUCTURES/04-linked-lists.md) |
| 10 | Stacks & Queues | LIFO/FIFO + monotonic stack | [`_DATA-STRUCTURES/05-stacks-queues.md`](_DATA-STRUCTURES/05-stacks-queues.md) |
| 11 | Heaps & Priority Queues | Top-K, median, scheduling | [`_DATA-STRUCTURES/06-heaps.md`](_DATA-STRUCTURES/06-heaps.md) |
| 12 | Trees & BST | The most-asked structure, period | [`_DATA-STRUCTURES/07-trees.md`](_DATA-STRUCTURES/07-trees.md) |
| 13 | Graphs | Model any problem as a graph | [`_DATA-STRUCTURES/08-graphs.md`](_DATA-STRUCTURES/08-graphs.md) |
| 14 | Tries | Prefix problems, autocomplete | [`_DATA-STRUCTURES/09-trie.md`](_DATA-STRUCTURES/09-trie.md) |
| 15 | Union-Find (Disjoint Set) | Connectivity problems | [`_DATA-STRUCTURES/10-union-find.md`](_DATA-STRUCTURES/10-union-find.md) |

### Algorithms
| # | Module | Core skill | Link |
|---|--------|-----------|------|
| 16 | Two Pointers | Pairing/searching in sorted space | [`_ALGORITHMS/01-two-pointers.md`](_ALGORITHMS/01-two-pointers.md) |
| 17 | Sliding Window | Contiguous subarray/substring | [`_ALGORITHMS/02-sliding-window.md`](_ALGORITHMS/02-sliding-window.md) |
| 18 | Binary Search | The 1-in-1000 classic | [`_ALGORITHMS/03-binary-search.md`](_ALGORITHMS/03-binary-search.md) |
| 19 | Backtracking | Explore all paths with pruning | [`_ALGORITHMS/04-backtracking.md`](_ALGORITHMS/04-backtracking.md) |
| 20 | Greedy Algorithms | Local choice → global optimum | [`_ALGORITHMS/05-greedy.md`](_ALGORITHMS/05-greedy.md) |
| 21 | Dynamic Programming | The hard one, made mechanical | [`_ALGORITHMS/06-dynamic-programming.md`](_ALGORITHMS/06-dynamic-programming.md) |
| 22 | Graph Algorithms | BFS/DFS/Dijkstra/Topo/MST | [`_ALGORITHMS/07-graph-algorithms.md`](_ALGORITHMS/07-graph-algorithms.md) |
| 23 | Sorting & Searching | Know merge/quick/count + when | [`_ALGORITHMS/08-sorting-searching.md`](_ALGORITHMS/08-sorting-searching.md) |
| 24 | Bit Manipulation | The elegant 15 problems | [`_ALGORITHMS/09-bit-manipulation.md`](_ALGORITHMS/09-bit-manipulation.md) |
| 25 | Math & Misc tricks | GCD, primes, modular | [`_ALGORITHMS/10-math-tricks.md`](_ALGORITHMS/10-math-tricks.md) |

### Interview
| # | Module | Core skill | Link |
|---|--------|-----------|------|
| 26 | How to answer (talk-track + STAR) | The exact 5-minute routine | [`_INTERVIEW/01-how-to-answer.md`](_INTERVIEW/01-how-to-answer.md) |
| 27 | Dry-run technique | Trace tables that score points | [`_INTERVIEW/02-dry-run-technique.md`](_INTERVIEW/02-dry-run-technique.md) |
| 28 | Company breakdown | Google/Amazon/Meta/MS/Apple scripts | [`_INTERVIEW/03-company-breakdown.md`](_INTERVIEW/03-company-breakdown.md) |
| 29 | Interviewer psychology | How you're scored, hints, silence | [`_INTERVIEW/04-interviewer-psychology.md`](_INTERVIEW/04-interviewer-psychology.md) |
| 30 | Behavioral (STAR) | Leadership principle answers | [`_INTERVIEW/05-behavioral.md`](_INTERVIEW/05-behavioral.md) |
| 31 | Company Question Bank | 100+ tagged real questions | [`_INTERVIEW/06-company-question-bank.md`](_INTERVIEW/06-company-question-bank.md) |

---

## 8. Visuals & Diagrams Index

All diagrams are stored two ways:
- **Mermaid + ASCII** inline (render automatically on GitHub in any `.md`).
- **Excalidraw** JSON in [`_DIAGRAMS/`](_DIAGRAMS/) — open with [excalidraw.com](https://excalidraw.com) or the VS Code Excalidraw extension to edit.

| Diagram | Where used | Excalidraw file |
|---------|-----------|-----------------|
| Recursion tree for Fibonacci | `_FOUNDATIONS/03-recursion` | `_DIAGRAMS/recursion-tree.excalidraw` |
| Sliding window anatomy | `_ALGORITHMS/02-sliding-window` | `_DIAGRAMS/sliding-window.excalidraw` |
| Binary search halving | `_ALGORITHMS/03-binary-search` | `_DIAGRAMS/binary-search.excalidraw` |
| Tree traversal flows | `_DATA-STRUCTURES/07-trees` | `_DIAGRAMS/tree-traversals.excalidraw` |
| Graph BFS vs DFS | `_DATA-STRUCTURES/13/08-graphs` | `_DIAGRAMS/bfs-dfs.excalidraw` |
| DP recurrence path | `_ALGORITHMS/06-dynamic-programming` | `_DIAGRAMS/dp-grid.excalidraw` |
| Linked list reversal | `_DATA-STRUCTURES/04-linked-lists` | `_DIAGRAMS/linked-list-reverse.excalidraw` |
| Complexity growth chart | `_FOUNDATIONS/01-time-complexity` | `_DIAGRAMS/complexity-growth.excalidraw` |
| Big decision tree | `_THINKING/02-pattern-recognition` | `_DIAGRAMS/pattern-decision.excalidraw` |

---

## 9. Daily Practice Protocol

1. **Pick ONE pattern** from the syllabus. Read its module: intuition → derivation.
2. Solve **2–3 problems** of that pattern from the bank (link at bottom of each module).
3. **Every problem follows S.H.A.R.P.** — including writing the dry-run trace in your notes.
4. Write the **time + space complexity + 1-line why** at the top of each solution.
5. Keep a **rejection log**: every incorrect approach → why it was wrong → what signal you missed.
6. Every Sunday: **re-derive from memory** one algorithm of the week (code it without notes).
7. After 4 weeks, start **speaking solutions out loud** even when solving alone (interview simulation).

---

## 10. Final Interview-Day Checklist

```text
□ S.H.A.R.P. framework memorized as a ritual (starts first 30 seconds)
□ Clarify constraints: n range, sorted?, duplicates?, negative numbers?, unicode?
□ Name brute force + complexity BEFORE optimizing (interviewers grade the journey)
□ Derive complexity out loud for EVERY step change
□ Dry run with ≥ 3 cases including an edge case, using a trace table
□ Never say "I've seen this before"; say "This looks like a sliding window because…"
□ Ask good questions at the end (2-3 prepared, role-specific)
□ Space-time tradeoff conversation ready ("space is fine, but we could…")
```

---

## Contributing / Self-Maintenance

This is your living repo. As you solve new problems, add them to `_INTERVIEW/06-company-question-bank.md` with a `Dry run` + `Complexity` note. That converts raw practice into a permanent asset.

## Credits & Method

Synthesized from: LeetCode frequency data, FAANG interview experiences, the classic 14-pattern canon, and Big-O theory. All complexity derivations are shown step-by-step — nothing is taken on faith.

---

**Start here → [`_ROADMAP/01-roadmap.md`](_ROADMAP/01-roadmap.md)**