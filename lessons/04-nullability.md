# 04-nullability: Nulls, nullable values, and Optional

[Previous](03-methods.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **8**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example04.cs](../CSharpExamples/Examples/Example04.cs) | [Example04.java](../JavaExamples/src/main/java/comparison/Example04.java) |

## Run from the root folder

```sh
./run.sh csharp 04
./run.sh java 04
```

On Windows use `powershell -File run.ps1 csharp 04` and `powershell -File run.ps1 java 04`.

## C# expected output

```text
UNKNOWN
age: 0
```

## Java expected output

```text
UNKNOWN
age: 0
```

## What to notice

C# nullable reference annotations provide static analysis, not a runtime prohibition on null. Java Optional is a container, not a nullable-reference type system; use it mainly for meaningful optional return values. Optional.of(null) throws.

## Change it yourself

Write a lookup returning string? in C# and Optional<String> in Java; handle a missing result without throwing.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: String equality, Unicode, and builders](05-strings.md)
