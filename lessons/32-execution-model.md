# 32-execution-model: CPU work and virtual-thread blocking work

[Previous](31-timeouts.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **21**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example32.cs](../CSharpExamples/Examples/Example32.cs) | [Example32.java](../JavaExamples/src/main/java/comparison/Example32.java) |

## Run from the root folder

```sh
./run.sh csharp 32
./run.sh java 32
```

On Windows use `powershell -File run.ps1 csharp 32` and `powershell -File run.ps1 java 32`.

## C# expected output

```text
sum: 5050
model: ThreadPool CPU offload
```

## Java expected output

```text
sum: 5050
model: virtual thread with blocking-style wait
```

## What to notice

This deliberately contrasts scheduling models rather than claiming equivalence. Task.Run offloads CPU work to the .NET ThreadPool; it is not normally needed around asynchronous HTTP in ASP.NET Core. Virtual threads support many blocking-style tasks; they do not accelerate CPU calculations or provide unlimited downstream capacity. Java 21 synchronized blocking can pin carriers; later JDK behavior differs.

## Change it yourself

Explain which approach you would choose for 100 HTTP calls versus one CPU-heavy calculation.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Locks and shared-state invariants](33-locking.md)
