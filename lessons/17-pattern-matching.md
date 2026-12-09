# 17-pattern-matching: Sealed hierarchies and pattern matching

[Previous](16-lazy-evaluation.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **21**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example17.cs](../CSharpExamples/Examples/Example17.cs) | [Example17.java](../JavaExamples/src/main/java/comparison/Example17.java) |

## Run from the root folder

```sh
./run.sh csharp 17
./run.sh java 17
```

On Windows use `powershell -File run.ps1 csharp 17` and `powershell -File run.ps1 java 17`.

## C# expected output

```text
radius: 3
```

## Java expected output

```text
radius: 3
```

## What to notice

Java sealed types constrain permitted subtypes and can enable exhaustive switches. C# record hierarchies do not automatically provide the same closed hierarchy exhaustiveness guarantee. This Java record-pattern switch requires Java 21, without preview flags.

## Change it yourself

Add Rectangle and update both switches; inspect which compiler forces you to handle it.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Checked and unchecked exceptions](18-exceptions.md)
