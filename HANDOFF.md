# dsa-to-faang · Handoff for future sessions

## What this repo is
A self-contained DSA learning kit to crack FAANG + top MNC coding interviews,
built for Aditya. Zero external research needed.

## Reading order
1. `README.md` (hub + roadmap + Big-O chart + S.H.A.R.P.)
2. `_ROADMAP/01-roadmap.md` (the 12-week schedule)
3. `_FOUNDATIONS/*` → `_THINKING/*` → `_DATA-STRUCTURES/*` → `_ALGORITHMS/*` (all 7-layer modules)
4. `_INTERVIEW/01..06/*` (answer playbook, psychology, company breakdown, question bank)
5. `_CODE/*.py` (12 verified reference solutions with dry runs — run with `python3`)

## Conventions every file follows
- 7 layers, always in order: intuition → definition → complexity derivation →
  when-to-use → 0-to-optimal → dry-run → interviewer talk-track.
- Every algorithm ships a **derivation**, never a memorized result.
- S.H.A.R.P. problem-solving framework referenced everywhere.

## Diagrams
- Mermaid + ASCII inline (render on GitHub).
- Excalidraw JSON in `_DIAGRAMS/` (openable at excalidraw.com).

## Verify / regenerate
```bash
cd _CODE && for f in *.py; do python3 -W error "$f"; done   # all asserts pass
```

## Example handoff entry
Completed: full repo built + all code tests green + links checked.
Blocked: none.
Next: practice the top-20 cold list (README + question bank); add new problems
to `_INTERVIEW/06-company-question-bank.md` with a dry-run + complexity note.