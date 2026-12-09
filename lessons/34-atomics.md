# 34-atomics: Atomic counters and compare-and-swap

[Previous](33-locking.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **10**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example34.cs](../CSharpExamples/Examples/Example34.cs) | [Example34.java](../JavaExamples/src/main/java/comparison/Example34.java) |

## Run from the root folder

```sh
./run.sh csharp 34
./run.sh java 34
```

On Windows use `powershell -File run.ps1 csharp 34` and `powershell -File run.ps1 java 34`.

## C# expected output

```text
won: true
state: 1
```

## Java expected output

```text
won: true
state: 1
```

## What to notice

Interlocked.CompareExchange returns the old value; AtomicInteger.compareAndSet returns success. Atomic reads/writes and ordering do not make an arbitrary multi-step algorithm safe. Understand state transitions and the ABA problem before writing lock-free structures.

## Change it yourself

Race ten workers to claim the state; assert exactly one winner.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Concurrent maps and atomic per-key updates](35-concurrent-maps.md)
