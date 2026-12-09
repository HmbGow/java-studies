# 29-partial-failure: Partial results and exception recovery

[Previous](28-fan-out.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **10**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example29.cs](../CSharpExamples/Examples/Example29.cs) | [Example29.java](../JavaExamples/src/main/java/comparison/Example29.java) |

## Run from the root folder

```sh
./run.sh csharp 29
./run.sh java 29
```

On Windows use `powershell -File run.ps1 csharp 29` and `powershell -File run.ps1 java 29`.

## C# expected output

```text
profile: Henrique
recommendations: unavailable
```

## Java expected output

```text
profile: Henrique
recommendations: unavailable
```

## What to notice

Fallback is intentional only for the optional dependency in this scenario. Java exceptionally sees exceptional completion, often through wrapper exceptions. C# await unwraps a thrown exception; inspect Task.Exception to access aggregate failures. Do not replace all errors with successful empty results indiscriminately.

## Change it yourself

Make profile mandatory: demonstrate that its failure propagates while optional recommendations still degrade.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Cooperative cancellation and interruption](30-cancellation.md)
