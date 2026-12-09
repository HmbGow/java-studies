# Four-week comparison route

Budget: Monday–Thursday, approximately two hours per session. Use the remaining time in your existing 18:00–21:00 window for review or existing commitments. These are relative weeks, so the route works whenever you start.

Each evening: 15 minutes predict/read C#, 35 minutes study/run Java, 50 minutes modify and verify both, 20 minutes reproduce/explain without the Java source. The runnable code is a reference, not permission to skip writing.

| Week | Monday | Tuesday | Wednesday | Thursday |
| --- | --- | --- | --- | --- |
| 1 | 01–03: syntax, assignment, methods | 04–06: nulls, strings, collections | 07–10: equality, records, polymorphism, DI | 11–13: generics, variance, lambdas; review |
| 2 | 14–16: pipelines, grouping, laziness | 17–19: patterns, exceptions, cleanup | 20–22: money, time, files | 23–26: serialization boundaries, regex, reflection, metadata |
| 3 | 27–29: future composition, fan-out, partial results | 30–32: cancellation, timeouts, execution models | 33–35: locks, atomics, concurrent maps | 36–37: concurrency caps and backpressure; explain thread behavior |
| 4 | 38–39: HTTP and retry policy | 40–42: commit boundary, outcomes, idempotency | 43–44: immutable snapshots, sorting; reproduce weak topics | Capstone below and final review |

## Checkpoints

- Week 1: implement a Java lookup service with value-equal keys, injected dependencies, and explicit missing results. Explain why wrappers and reference identity matter.
- Week 2: transform a file of domain records, validate data, group totals, and round currency intentionally. Explain which API calls are blocking.
- Week 3: aggregate independent results with partial failure, enforce a concurrency limit, and demonstrate actual worker termination on cancellation. Explain timeout versus source cancellation.
- Week 4: explain every in-memory guarantee and which breaks across processes/crashes. Trace one real HTTP call and its failure policy.

## Capstone: BFF aggregation, familiar from your .NET work

Create a new scenario inside each existing project (no additional project required). Aggregate profile and recommendations from two local endpoints. Profile is mandatory; recommendations may degrade to an explicit unavailable state.

Requirements:

- Start the independent calls before waiting on their combined result.
- Enforce a total request budget and a per-dependency concurrency limit.
- Bound retries on explicitly transient, safe-to-retry calls.
- Distinguish timeout, cancellation, failed dependency, and optional missing data.
- Do not return a successful fabricated profile when its dependency fails.
- Test success, optional failure, mandatory failure, and a slow dependency.
- Explain executor/thread usage and resource lifetime in both implementations.

This capstone is intentionally an exercise, not a claimed implemented feature of the included projects. The individual lessons provide its building blocks.

## When the actual stack becomes known

Confirm Java/JDK version, framework/version, build tool, persistence layer, and blocking/reactive model. Keep the fundamentals, then replace the last week's review time with a small feature in that exact framework. Java 8/11 cannot run this whole Java 21 project unchanged; use each lesson's minimum-version notes to plan adaptations. Modern records and sealed pattern switches would need ordinary classes/if branches on older versions.

For Spring: prioritize bean scopes, constructor injection, request/error mapping, validation, transaction proxies and rollback, entity lifecycle, fetch plans/N+1, and real integration tests. Avoid starting reactive programming unless the team actually uses it.
