# 14-pipelines: LINQ and Stream filtering and mapping

[Previous](13-lambdas.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **16**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example14.cs](../CSharpExamples/Examples/Example14.cs) | [Example14.java](../JavaExamples/src/main/java/comparison/Example14.java) |

## Run from the root folder

```sh
./run.sh csharp 14
./run.sh java 14
```

On Windows use `powershell -File run.ps1 csharp 14` and `powershell -File run.ps1 java 14`.

## C# expected output

```text
20,40
```

## Java expected output

```text
20,40
```

## What to notice

Both pipelines evaluate at a terminal operation/materialization. Java Stream.toList returns an unmodifiable list; C# ToList creates a mutable List. Neither this LINQ-to-Objects nor Java Stream is a database query provider.

## Change it yourself

Produce an explicitly mutable Java list and append another result.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Grouping, aggregation, and duplicate keys](15-grouping.md)
