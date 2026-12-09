# 15-grouping: Grouping, aggregation, and duplicate keys

[Previous](14-pipelines.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **16**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example15.cs](../CSharpExamples/Examples/Example15.cs) | [Example15.java](../JavaExamples/src/main/java/comparison/Example15.java) |

## Run from the root folder

```sh
./run.sh csharp 15
./run.sh java 15
```

On Windows use `powershell -File run.ps1 csharp 15` and `powershell -File run.ps1 java 15`.

## C# expected output

```text
BR: 20
US: 15
```

## Java expected output

```text
BR: 20
US: 15
```

## What to notice

GroupBy/groupingBy aggregate repeated keys. Direct ToDictionary and Java Collectors.toMap without a merge policy reject duplicates. Sort explicitly when output order matters.

## Change it yourself

Use a map collector with an explicit duplicate-key merge function.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Deferred execution and stream reuse](16-lazy-evaluation.md)
