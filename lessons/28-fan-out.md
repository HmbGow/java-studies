# 28-fan-out: Concurrent fan-out and ordered aggregation

[Previous](27-async-composition.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **21**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example28.cs](../CSharpExamples/Examples/Example28.cs) | [Example28.java](../JavaExamples/src/main/java/comparison/Example28.java) |

## Run from the root folder

```sh
./run.sh csharp 28
./run.sh java 28
```

On Windows use `powershell -File run.ps1 csharp 28` and `powershell -File run.ps1 java 28`.

## C# expected output

```text
sum: 30
```

## Java expected output

```text
sum: 30
```

## What to notice

Start operations before awaiting their combined result. Task.WhenAll returns typed results; CompletableFuture.allOf returns CompletableFuture<Void>, while thenCombine can combine two values. The Java work here is tiny executor work, not simulated nonblocking I/O. Executors are explicitly closed.

## Change it yourself

Add a third operation and preserve input order even if completion order changes.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Partial results and exception recovery](29-partial-failure.md)
