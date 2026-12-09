# 30-cancellation: Cooperative cancellation and interruption

[Previous](29-partial-failure.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **21**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example30.cs](../CSharpExamples/Examples/Example30.cs) | [Example30.java](../JavaExamples/src/main/java/comparison/Example30.java) |

## Run from the root folder

```sh
./run.sh csharp 30
./run.sh java 30
```

On Windows use `powershell -File run.ps1 csharp 30` and `powershell -File run.ps1 java 30`.

## C# expected output

```text
worker acknowledged cancellation
```

## Java expected output

```text
worker acknowledged cancellation
```

## What to notice

Cancellation is cooperative in both examples. C# passes a token into an operation that observes it. Java Future.cancel(true) requests interruption of a running task. CompletableFuture.cancel(true) has different semantics and does not use mayInterruptIfRunning to interrupt work. InterruptedException clears the flag; restore it when your policy requires propagation.

## Change it yourself

Replace sleep with CPU work that checks cancellation/interruption; prove the worker actually exits.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Timing out a wait versus stopping work](31-timeouts.md)
