# 27-async-composition: Task/await and CompletableFuture composition

[Previous](26-metadata.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **10**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example27.cs](../CSharpExamples/Examples/Example27.cs) | [Example27.java](../JavaExamples/src/main/java/comparison/Example27.java) |

## Run from the root folder

```sh
./run.sh csharp 27
./run.sh java 27
```

On Windows use `powershell -File run.ps1 csharp 27` and `powershell -File run.ps1 java 27`.

## C# expected output

```text
answer: 42
```

## Java expected output

```text
answer: 42
```

## What to notice

The C# helper uses a real asynchronous delay. The Java completedFuture demonstrates composition without scheduling work; thenApply may run on the caller/completing thread. join is a blocking result retrieval, not await. An async suffix alone does not determine the executor.

## Change it yourself

Replace the Java completed future with explicit-executor work and log thread names before/inside/after composition.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Concurrent fan-out and ordered aggregation](28-fan-out.md)
