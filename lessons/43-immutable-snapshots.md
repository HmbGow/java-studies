# 43-immutable-snapshots: Read-only views versus defensive snapshots

[Previous](42-idempotency.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **10**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example43.cs](../CSharpExamples/Examples/Example43.cs) | [Example43.java](../JavaExamples/src/main/java/comparison/Example43.java) |

## Run from the root folder

```sh
./run.sh csharp 43
./run.sh java 43
```

On Windows use `powershell -File run.ps1 csharp 43` and `powershell -File run.ps1 java 43`.

## C# expected output

```text
view size: 2
snapshot size: 1
```

## Java expected output

```text
view size: 2
snapshot size: 1
```

## What to notice

Read-only wrappers can still reflect changes made through the underlying collection. A defensive snapshot decouples collection membership, but does not deep-copy mutable elements. Java List.copyOf rejects null elements. C# IReadOnlyList alone does not guarantee immutability.

## Change it yourself

Repeat with mutable objects and demonstrate why a shallow snapshot does not freeze their properties.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Comparators and deterministic multi-key sorting](44-sorting.md)
