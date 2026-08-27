# hello-world-canary

A teaching example for **spec-driven development**, driven by Harness AI agents.

There is deliberately no application code in this repository yet. That is the
point: the specification comes first, and the implementation is derived from it.

## The loop

```
Features.md          ->  Feature Triage  ->  Plan  ->  Implement  ->  Verify
(plain English)          (agent)             (agent)
```

1. **`Features.md`** — a feature request written in plain English by whoever
   wants the thing. No tickets, no task breakdown, no technical design. Just the
   intent, the constraints, and how we'll know it's done.
2. **Feature Triage** — an agent reads the request and works out what is actually
   being asked for: scope, ambiguities, open questions, what's missing.
3. **Plan** — an agent turns the triaged request into an ordered plan of work.
4. **Implement / Verify** — the plan drives the code, and the "How we'll know
   it's done" section of the spec drives the tests.

Steps 2 and 3 run in the `Spec Driven Development` pipeline in Harness
(org `sandbox`, project `wenyi`).

## Why start from a spec

The acceptance criteria live in `Features.md`, written before anyone knows how
the code will be structured. That keeps the tests honest — they check the
behavior that was asked for, not the behavior that happened to be built.

## What's here

| File          | Purpose                                                  |
|---------------|----------------------------------------------------------|
| `Features.md` | The feature request. The input to the whole pipeline.     |
| `README.md`   | This file.                                               |

Everything else is expected to be produced downstream, from the spec.
