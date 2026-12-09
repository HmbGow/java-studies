# 05-strings: String equality, Unicode, and builders

[Previous](04-nullability.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **10**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example05.cs](../CSharpExamples/Examples/Example05.cs) | [Example05.java](../JavaExamples/src/main/java/comparison/Example05.java) |

## Run from the root folder

```sh
./run.sh csharp 05
./run.sh java 05
```

On Windows use `powershell -File run.ps1 csharp 05` and `powershell -File run.ps1 java 05`.

## C# expected output

```text
same text: true
same object: false
Java|C#|
```

## Java expected output

```text
same text: true
same object: false
Java|C#|
```

## What to notice

C# string == compares text; Java reference == compares identity. Use Objects.equals for null-safe Java equality. Strings in both use UTF-16 code units; char is not necessarily a complete Unicode character. Builders are mutable.

## Change it yourself

Compare a null value safely, then inspect the UTF-16 length and code-point count of an emoji.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Lists, sets, maps, and missing keys](06-collections.md)
