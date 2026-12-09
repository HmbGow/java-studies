# 24-regex: Regular expressions and named groups

[Previous](23-serialization.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **10**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example24.cs](../CSharpExamples/Examples/Example24.cs) | [Example24.java](../JavaExamples/src/main/java/comparison/Example24.java) |

## Run from the root folder

```sh
./run.sh csharp 24
./run.sh java 24
```

On Windows use `powershell -File run.ps1 csharp 24` and `powershell -File run.ps1 java 24`.

## C# expected output

```text
id: 42
```

## Java expected output

```text
id: 42
```

## What to notice

C# verbatim strings and Java string escaping differ. Java Matcher.matches checks the entire input, find searches for the next match. For untrusted input, consider regex complexity and .NET timeouts; Java Pattern has no equivalent built-in per-match timeout.

## Change it yourself

Validate an invalid identifier and handle absence without reading an unmatched group.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Reflection and member discovery](25-reflection.md)
