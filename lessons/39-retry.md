# 39-retry: Bounded retries and transient failures

[Previous](38-http.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **8**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example39.cs](../CSharpExamples/Examples/Example39.cs) | [Example39.java](../JavaExamples/src/main/java/comparison/Example39.java) |

## Run from the root folder

```sh
./run.sh csharp 39
./run.sh java 39
```

On Windows use `powershell -File run.ps1 csharp 39` and `powershell -File run.ps1 java 39`.

## C# expected output

```text
result: ok
attempts: 3
```

## Java expected output

```text
result: ok
attempts: 3
```

## What to notice

At most three total attempts, not three retries after an initial attempt. These are simulated transient failures. Java sleeps block the caller; C# Task.Delay is awaitable. Production policies need cancellation, jitter, a total budget, status classification, and idempotency; never retry arbitrary payment writes blindly.

## Change it yourself

Make every attempt fail and verify the original final failure propagates after exactly three attempts.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Atomic commit boundaries with an in-memory model](40-transaction-boundary.md)
