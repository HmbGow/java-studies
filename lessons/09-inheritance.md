# 09-inheritance: Inheritance and virtual dispatch

[Previous](08-records.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **8**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example09.cs](../CSharpExamples/Examples/Example09.cs) | [Example09.java](../JavaExamples/src/main/java/comparison/Example09.java) |

## Run from the root folder

```sh
./run.sh csharp 09
./run.sh java 09
```

On Windows use `powershell -File run.ps1 csharp 09` and `powershell -File run.ps1 java 09`.

## C# expected output

```text
woof
```

## Java expected output

```text
woof
```

## What to notice

C# requires virtual/abstract to enable overriding. Java ordinary instance methods are overridable unless final, private, or static. Static methods are hidden, not dynamically overridden. Prefer composition when inheritance does not model substitutability.

## Change it yourself

Add another animal, then prevent further overriding of its implementation.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Interfaces and constructor injection](10-dependency-injection.md)
