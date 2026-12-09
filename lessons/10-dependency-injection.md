# 10-dependency-injection: Interfaces and constructor injection

[Previous](09-inheritance.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **10**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example10.cs](../CSharpExamples/Examples/Example10.cs) | [Example10.java](../JavaExamples/src/main/java/comparison/Example10.java) |

## Run from the root folder

```sh
./run.sh csharp 10
./run.sh java 10
```

On Windows use `powershell -File run.ps1 csharp 10` and `powershell -File run.ps1 java 10`.

## C# expected output

```text
price: 42
```

## Java expected output

```text
price: 42
```

## What to notice

This is real constructor injection with manual composition, not a container demo. Interfaces do not need an I prefix in Java. Spring can construct these objects as beans; its default singleton scope is a separate lifecycle decision.

## Change it yourself

Inject a fake pricing dependency and prove that the service uses it.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Generic methods and runtime type erasure](11-generics.md)
