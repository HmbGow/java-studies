# 41-result-types: Explicit outcomes with records and sealed types

[Previous](40-transaction-boundary.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **21**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example41.cs](../CSharpExamples/Examples/Example41.cs) | [Example41.java](../JavaExamples/src/main/java/comparison/Example41.java) |

## Run from the root folder

```sh
./run.sh csharp 41
./run.sh java 41
```

On Windows use `powershell -File run.ps1 csharp 41` and `powershell -File run.ps1 java 41`.

## C# expected output

```text
missing: order-42
```

## Java expected output

```text
missing: order-42
```

## What to notice

An expected not-found result can be modeled as a value rather than an exception. Java sealed hierarchy plus pattern switch supports exhaustive handling here; C# uses a fallback for its open base hierarchy. This is a small domain model, not a universal Result library.

## Change it yourself

Add a validation-failure outcome and carry structured details instead of a single error string.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Concurrent idempotent requests with payload validation](42-idempotency.md)
