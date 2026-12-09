# 42-idempotency: Concurrent idempotent requests with payload validation

[Previous](41-result-types.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **21**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example42.cs](../CSharpExamples/Examples/Example42.cs) | [Example42.java](../JavaExamples/src/main/java/comparison/Example42.java) |

## Run from the root folder

```sh
./run.sh csharp 42
./run.sh java 42
```

On Windows use `powershell -File run.ps1 csharp 42` and `powershell -File run.ps1 java 42`.

## C# expected output

```text
unique results: 1
executions: 1
payload conflict
```

## Java expected output

```text
unique results: 1
executions: 1
payload conflict
```

## What to notice

This is a process-local model serialized with one lock. It validates the payload associated with a reused key. It is NOT crash-safe or cross-instance exactly-once processing. A real payment integration needs persistent uniqueness, transaction boundaries, upstream/provider idempotency, and a recovery policy. In-memory cache eviction would also alter guarantees.

## Change it yourself

Describe a crash between the payment provider response and saving the idempotency result; design recovery without charging twice.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Read-only views versus defensive snapshots](43-immutable-snapshots.md)
