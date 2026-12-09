# 19-resource-cleanup: Deterministic resource cleanup

[Previous](18-exceptions.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **10**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example19.cs](../CSharpExamples/Examples/Example19.cs) | [Example19.java](../JavaExamples/src/main/java/comparison/Example19.java) |

## Run from the root folder

```sh
./run.sh csharp 19
./run.sh java 19
```

On Windows use `powershell -File run.ps1 csharp 19` and `powershell -File run.ps1 java 19`.

## C# expected output

```text
using resource
closed
```

## Java expected output

```text
using resource
closed
```

## What to notice

C# using invokes Dispose; Java try-with-resources invokes close on AutoCloseable. Both close resources on exceptional exit and in reverse declaration order. Java can attach close failures as suppressed exceptions. C# await using supports IAsyncDisposable; Java has no matching async cleanup syntax.

## Change it yourself

Throw inside the body and prove cleanup still runs.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Decimal arithmetic and rounding](20-money.md)
