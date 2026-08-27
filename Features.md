# Hello World, Canary Deployment

A minimal "Hello, World!" web app used to teach spec-driven development alongside
progressive delivery. Small enough to read end to end in one sitting, but real
enough that the canary behavior is actually exercised rather than just described.

## Who it's for

- Engineers learning the spec-driven loop: spec -> plan -> implement -> verify.
- Solutions engineers demoing canary deployments to prospects.

## What it needs to do

- Serve a page that says "Hello, World!"
- Ship two versions side by side: a **stable** version and a **canary** version.
- The canary version must be visually obvious: it shows a bird emoji on the page.
  The stable version never shows one.
- A router simulates traffic splitting: a configurable percentage of requests go
  to canary, the rest to stable. Default to 10% canary.
- Every response must identify which version served it programmatically, via a
  response header — not just by looking at the rendered page.
- Operators can set the canary weight to 0% (instant rollback) or 100% (full
  rollout) at any time, with no redeploy.

## Why now

We use this example across onboarding and sales demos to show spec-driven
development and progressive delivery together. It needs to stay small.

## Out of scope

- Real infrastructure: load balancers, service mesh, actual deploy automation.
  This simulates the *concept* of a canary rollout.
- Automatic rollback triggered by error rates or other metrics.
- Sticky sessions. A repeat visitor may see either version on any given request.

## How we'll know it's done

- Hitting the app repeatedly at the default weight yields roughly 10% canary
  responses and 90% stable, distinguishable by the response header.
- Setting the weight to 0% yields stable for every request; 100% yields canary
  for every request.
- Only the canary responses contain a bird emoji.
