# 33-locking: Locks and shared-state invariants

[Previous](32-execution-model.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **21**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example33.cs](../CSharpExamples/Examples/Example33.cs) | [Example33.java](../JavaExamples/src/main/java/comparison/Example33.java) |

## Run from the root folder

```sh
./run.sh csharp 33
./run.sh java 33
```

On Windows use `powershell -File run.ps1 csharp 33` and `powershell -File run.ps1 java 33`.

## C# expected output

```text
counter: 4000
```

## Java expected output

```text
counter: 4000
```

## What to notice

lock and synchronized protect compound operations when all participants use the same lock. Neither volatile alone makes increment atomic. Do not hold these locks around slow I/O; C# cannot await inside lock. The Java array is a mutable holder for lambda capture, not a thread-safety mechanism.

## Change it yourself

Protect a two-field invariant and explain why two independent atomic writes are insufficient.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Atomic counters and compare-and-swap](34-atomics.md)
