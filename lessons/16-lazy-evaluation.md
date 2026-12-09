# 16-lazy-evaluation: Deferred execution and stream reuse

[Previous](15-grouping.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **10**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example16.cs](../CSharpExamples/Examples/Example16.cs) | [Example16.java](../JavaExamples/src/main/java/comparison/Example16.java) |

## Run from the root folder

```sh
./run.sh csharp 16
./run.sh java 16
```

On Windows use `powershell -File run.ps1 csharp 16` and `powershell -File run.ps1 java 16`.

## C# expected output

```text
first: 2
second: 2
```

## Java expected output

```text
first: 2
second: stream already consumed
```

## What to notice

The second output intentionally differs. This C# IEnumerable can be enumerated again; a Java Stream cannot be reused after its terminal operation. Recreate a Java stream from its source. Do not modify a collection during traversal.

## Change it yourself

Return a supplier of fresh Java streams and compare it with returning one Stream.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Sealed hierarchies and pattern matching](17-pattern-matching.md)
