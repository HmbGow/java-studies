# 44-sorting: Comparators and deterministic multi-key sorting

[Previous](43-immutable-snapshots.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **16**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example44.cs](../CSharpExamples/Examples/Example44.cs) | [Example44.java](../JavaExamples/src/main/java/comparison/Example44.java) |

## Run from the root folder

```sh
./run.sh csharp 44
./run.sh java 44
```

On Windows use `powershell -File run.ps1 csharp 44` and `powershell -File run.ps1 java 44`.

## C# expected output

```text
Zoe,Ana,Bia
```

## Java expected output

```text
Zoe,Ana,Bia
```

## What to notice

Use explicit tie-breakers when deterministic ordering matters. Java natural String ordering and C# ordinal comparison compare UTF-16 code units; default C# string ordering may be culture-sensitive. Do not implement integer comparison with subtraction because it can overflow.

## Change it yourself

Sort by descending age then ascending name, and define a policy for null names.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?
