# 05 · Behavioral Interviews — the STAR machine + Amazon's 14 LPs

> Behavioral rounds decide offers almost as often as coding. Companies (Amazon doubly so) run "Leadership Principle" interviews and score the stories you tell. You don't need 50 stories — you need **12 solid, quantified, reusable ones** and the STAR skeleton to deploy them.

---

## 1. The STAR skeleton (mandatory)

| Letter | Question | Content |
|--------|----------|---------|
| **S** | Situation | The context (project, team, deadline). 1-2 sentences. |
| **T** | Task | *Your* responsibility (not the team's). One line. |
| **A** | Action | What **you** did — in first person, verbs, with a why. |
| **R** | Result | A **measure**: %, time saved, users helped, offer/cost—plus a lesson. |

**Non-negotiable rules:**
- First person, specific, no "we" when you mean "I".
- Include a number (X%) — it's the credibility fuel.
- End with the lesson/self-growth (interviewers explicitly score learning).
- 90-120 seconds, no rambling.

---

## 2. Twelve story slots (build one story each)

1. **Big leadership / ownership** — led a project against odds; took blame for a failure.
2. **Conflict with a peer/stakeholder** — disagreed, resolved, delivered.
3. **Ambiguity** — had to choose with incomplete info; what process? (Google loves this).
4. **Fast-focus** — shipped urgently, made a priority call (Meta "Move Fast").
5. **Failure + recovery** — real failure; what you learned; what changed.
6. **Challenged a decision** — pushed back on a design and you were right.
7. **Huge-impact delivery** — big scope or scale win (your hackathon wins fit perfectly here).
8. **Dove-deep into a hard technical problem** — analytics, optimization.
9. **Mentorship / team development** — taught, unblocked, raised the bar.
10. **Customer/user focus** — noticed a user pain point (Amazon LP#1).
11. **Bias-for-action / frugality** — made something work with limited resources.
12. **Deliver-results under deadline** — a crunch story that ended well.

> **Your gold mine:** you have hackathon wins (1st place Hack from the Future, Nyaya AI 1st runner-up national), an order-matching engine at 10.9M orders/s, the 40+ repo open-source story, and the NLP paper. We will use these — they are *world-class* behavioral material. Below we map them to LPs.

---

## 3. Your story inventory (pre-built from your real projects)

| Project | LP it maps to | The quantified STAR you can tell |
|---------|--------------|----------------------------------|
| **SentinelX** (1st place, 600+ teams) | Invent & Simplify; Bias for Action | Built AI phishing detection for email/SMS/voice with DistilBERT; beat 600+ teams; shipped in weeks. |
| **Nyaya AI** (1st runner-up, 800+ teams, national) | Deliver Results; Insist on High Standards | Digitized FIRs (OCR EN+Hindi) + IPC detection; 800-team national competition. |
| **Order Matching Engine** (10.9M orders/s) | Dive Deep; Insist on High Standards | Optimized a C++17 limit-order book to ~10.9M orders/sec — quantified raw engineering depth. |
| **RAG Knowledge Assistant** (~92% hit rate) | Customer Obsession; Dive Deep | Retrieval system, ~92% hit-rate, offline-capable. |
| **NYC Taxi Data Pipeline** (2.96M trips/day) | Think Big; Deliver Results | Airflow+dbt+BigQuery pipeline handling 2.96M trips/day. |
| **Real-Time Clickstream** (10K events/s, <500ms p99) | Think Big; Dive Deep | Kafka+Spark streaming, 10K events/sec, p99 <500ms. |
| **40+ repos / ~105 merged PRs OSS** | Learn & Be Curious; Earn Trust | Consistent open-source contribution, 32+ orgs, trusted maintainers accepted my changes. |
| **Multi-domain demo builder** | Bias for Action | "Can ship a landing page/dashboard/ML demo fast" — a bias-for-action proof. |

**How to use:** pick the 4 LPs of the company you're interviewing at (Amazon: all 14 but prep the top-3 = Customer Obsession, Ownership, Bias for Action), and map one story to each. Rehearse them *in STAR form*, not as rambling project stories.

---

## 4. Amazon's 14 Leadership Principles — one-line answers

| LP | One-liner to hit |
|----|------------------|
| Customer Obsession | "I prioritized the user pain point — for example …" |
| Ownership | "I treat the outcome as mine end-to-end, even outside my lane." |
| Invent & Simplify | "I cut the approach to the simplest thing that works and iterated." |
| Are Right, A Lot | "I made the call from analysis, and adjusted on contrary data." |
| Learn & Be Curious | "I taught myself to ship — 40+ repos." |
| Hire & Develop the Best | "I unblocked teammates and raised review standards." |
| Insist on the Highest Standards | "10.9M order/sec — I benchmarked until it was best-in-class." |
| Think Big | "2.96M trips/day pipeline — I scoped the whole system." |
| Bias for Action | "I shipped a working demo in days rather than perfecting forever." |
| Frugality | "I built the RAG stack offline to avoid API costs." |
| Earn Trust | "Across 32+ orgs my ~105 PRs merged — I built reviewer trust." |
| Dive Deep | "I profiled C++17 until the matching engine hit 10.9M ops." |
| Deliver Results | "Shipped SentinelX/Nyaya under hackathon pressure, both podium." |
| Have Backbone | "I pushed back on a design and we moved to a cheaper stack." |

---

## 5. Answering frameworks for the hard behavioral questions

### "Tell me about a failure"
```
S: Built X under a tight window.
T: It was my task to ship the demo for the hackathon.
A: I over-engineered; integration broke the night before; I slept 3 hrs 
   and simplified the pipeline to ship on time.
R: We shipped and won 1st (600+ teams). Lesson: I now ship a thin 
   vertical slice first, then scale — never gold-plate before it works.
```

### "Tell me about a time you disagreed"
```
S: Team wanted a paid API-stack for the RAG assistant.
T: My job: make it viable offline on a student budget.
A: I built the offline Chroma+BM25 version, demoed ~92% hit rate 
   and zero running cost, and we switched.
R: Kept quality while cutting cost to zero — and I learned 
   to bring evidence, not opinions, to disagreements.
```

### "Why do you want to work here?"
Tail in two beats: (1) their product/impact you admire, (2) a specific strength you'd bring. *Never* generic praise.

---

## 6. The behavioral drills (add to your weekly routine)

1. **One-line version of all 12 stories** (S-T-A-R compressed → can be told in 60s).
2. **Live STAR test:** record yourself, verify "I + verb + number + lesson" in every one.
3. **LP lottery:** draw any Amazon LP at random and produce a story for it in 90 seconds.
4. **The "why this company" answer** for your shortlist (Google/Amazon/Meta/Microsoft/Apple) — 3 sentences each.

---

**Next:** [`06-company-question-bank.md`](06-company-question-bank.md)