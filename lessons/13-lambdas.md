# 13-lambdas: Lambdas, delegates, and functional interfaces

[Previous](12-variance.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **8**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example13.cs](../CSharpExamples/Examples/Example13.cs) | [Example13.java](../JavaExamples/src/main/java/comparison/Example13.java) |

## Run from the root folder

```sh
./run.sh csharp 13
./run.sh java 13
```

On Windows use `powershell -File run.ps1 csharp 13` and `powershell -File run.ps1 java 13`.

## C# expected output

```text
expensive: true
taxed: 14
```

## Java expected output

```text
expensive: true
taxed: 14
```

## What to notice

Java lambdas implement a functional interface with one abstract method. Java captured locals must be effectively final; C# can capture a variable later reassigned. Mutable referenced objects remain mutable in both.

## Change it yourself

Reassign threshold after creating the lambda and compare compilation and behavior.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: LINQ and Stream filtering and mapping](14-pipelines.md)
