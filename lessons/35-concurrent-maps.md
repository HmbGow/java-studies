# 35-concurrent-maps: Concurrent maps and atomic per-key updates

[Previous](34-atomics.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **21**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example35.cs](../CSharpExamples/Examples/Example35.cs) | [Example35.java](../JavaExamples/src/main/java/comparison/Example35.java) |

## Run from the root folder

```sh
./run.sh csharp 35
./run.sh java 35
```

On Windows use `powershell -File run.ps1 csharp 35` and `powershell -File run.ps1 java 35`.

## C# expected output

```text
orders: 4000
```

## Java expected output

```text
orders: 4000
```

## What to notice

Thread-safe maps do not make get-then-put an atomic increment. Use the map operation designed for it. ConcurrentDictionary factories can run more than once/outside internal locks; Java compute/merge has its own atomicity and callback restrictions. Keep callbacks short and avoid external side effects.

## Change it yourself

Implement get-then-put and explain the lost-update race without relying on a test to reproduce it.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Semaphores and downstream concurrency limits](36-bounded-concurrency.md)
