# 31-timeouts: Timing out a wait versus stopping work

[Previous](30-cancellation.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **10**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example31.cs](../CSharpExamples/Examples/Example31.cs) | [Example31.java](../JavaExamples/src/main/java/comparison/Example31.java) |

## Run from the root folder

```sh
./run.sh csharp 31
./run.sh java 31
```

On Windows use `powershell -File run.ps1 csharp 31` and `powershell -File run.ps1 java 31`.

## C# expected output

```text
wait timed out
source result: 42
```

## Java expected output

```text
wait timed out
source result: 42
```

## What to notice

A timeout on the wait does not imply cancellation of the source. CompletableFuture.orTimeout mutates the future it is called on; copy isolates this from the source. C# WaitAsync returns a separate wait task. Real I/O needs its own timeout/cancellation policy.

## Change it yourself

Remove copy in Java and explain why complete(42) cannot replace the timeout result.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: CPU work and virtual-thread blocking work](32-execution-model.md)
