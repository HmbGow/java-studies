# 03-methods: Methods, overloads, and arguments

[Previous](02-control-flow.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **8**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example03.cs](../CSharpExamples/Examples/Example03.cs) | [Example03.java](../JavaExamples/src/main/java/comparison/Example03.java) |

## Run from the root folder

```sh
./run.sh csharp 03
./run.sh java 03
```

On Windows use `powershell -File run.ps1 csharp 03` and `powershell -File run.ps1 java 03`.

## C# expected output

```text
sum: 5
Hi Henrique
Hello Henrique
```

## Java expected output

```text
sum: 5
Hi Henrique
Hello Henrique
```

## What to notice

C# supports optional and named arguments. Java commonly uses overloads, builders, or parameter objects. Neither language passes an object variable itself by reference by default.

## Change it yourself

Add a third greeting variant without duplicating the formatting logic.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Nulls, nullable values, and Optional](04-nullability.md)
