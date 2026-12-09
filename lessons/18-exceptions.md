# 18-exceptions: Checked and unchecked exceptions

[Previous](17-pattern-matching.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **8**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example18.cs](../CSharpExamples/Examples/Example18.cs) | [Example18.java](../JavaExamples/src/main/java/comparison/Example18.java) |

## Run from the root folder

```sh
./run.sh csharp 18
./run.sh java 18
```

On Windows use `powershell -File run.ps1 csharp 18` and `powershell -File run.ps1 java 18`.

## C# expected output

```text
handled I/O failure
```

## Java expected output

```text
handled I/O failure
```

## What to notice

Java IOException is checked: catch it or declare throws. C# does not enforce checked exceptions. RuntimeException is unchecked in Java. Preserve original causes when translating exceptions; avoid broad catches that hide programming bugs.

## Change it yourself

Remove the catch and compare compiler behavior. Then wrap the exception while preserving its cause.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Deterministic resource cleanup](19-resource-cleanup.md)
