# 40-transaction-boundary: Atomic commit boundaries with an in-memory model

[Previous](39-retry.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **16**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example40.cs](../CSharpExamples/Examples/Example40.cs) | [Example40.java](../JavaExamples/src/main/java/comparison/Example40.java) |

## Run from the root folder

```sh
./run.sh csharp 40
./run.sh java 40
```

On Windows use `powershell -File run.ps1 csharp 40` and `powershell -File run.ps1 java 40`.

## C# expected output

```text
rolled back
balances: 100,0
balances: 70,30
```

## Java expected output

```text
rolled back
balances: 100,0
balances: 70,30
```

## What to notice

This explicitly models an atomic in-memory commit with a private lock and staged state. It is NOT a database transaction, durable storage, EF Core, JPA, or Spring @Transactional. Real database transactions add isolation, persistence, provider behavior, and failure modes this model cannot demonstrate. Spring proxy self-invocation and rollback rules require separate framework examples.

## Change it yourself

Add insufficient-funds validation before committing. Then design a real SQL transaction version using your target framework.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Explicit outcomes with records and sealed types](41-result-types.md)
