# 22-files: UTF-8 files and cleanup

[Previous](21-dates.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **11**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example22.cs](../CSharpExamples/Examples/Example22.cs) | [Example22.java](../JavaExamples/src/main/java/comparison/Example22.java) |

## Run from the root folder

```sh
./run.sh csharp 22
./run.sh java 22
```

On Windows use `powershell -File run.ps1 csharp 22` and `powershell -File run.ps1 java 22`.

## C# expected output

```text
lines: 2
```

## Java expected output

```text
lines: 2
```

## What to notice

The C# file APIs here are asynchronous; these Java Files methods are blocking. They implement the same file operation, not the same scheduling model. Both examples remove only their own temporary file. For large files, stream rather than load everything.

## Change it yourself

Process a large file line by line; ensure a Java Files.lines stream is closed.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: XML parsing and serialization boundaries](23-serialization.md)
