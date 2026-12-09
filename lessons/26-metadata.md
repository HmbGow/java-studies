# 26-metadata: Attributes and runtime annotations

[Previous](25-reflection.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **10**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example26.cs](../CSharpExamples/Examples/Example26.cs) | [Example26.java](../JavaExamples/src/main/java/comparison/Example26.java) |

## Run from the root folder

```sh
./run.sh csharp 26
./run.sh java 26
```

On Windows use `powershell -File run.ps1 csharp 26` and `powershell -File run.ps1 java 26`.

## C# expected output

```text
route: /orders
```

## Java expected output

```text
route: /orders
```

## What to notice

Java annotations need RUNTIME retention to be visible through reflection. An annotation/attribute is metadata; behavior only happens when code or a framework reads it. This example does not create an HTTP route.

## Change it yourself

Remove runtime retention in Java and explain why reflection can no longer find the annotation.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Task/await and CompletableFuture composition](27-async-composition.md)
