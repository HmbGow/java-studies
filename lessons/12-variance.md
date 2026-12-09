# 12-variance: Generic variance and producer/consumer roles

[Previous](11-generics.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **9**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example12.cs](../CSharpExamples/Examples/Example12.cs) | [Example12.java](../JavaExamples/src/main/java/comparison/Example12.java) |

## Run from the root folder

```sh
./run.sh csharp 12
./run.sh java 12
```

On Windows use `powershell -File run.ps1 csharp 12` and `powershell -File run.ps1 java 12`.

## C# expected output

```text
copied: 1
```

## Java expected output

```text
copied: 1
```

## What to notice

C# supports declaration-site out/in on eligible interfaces and delegates. Java uses use-site wildcards: ? extends T produces T, ? super T consumes T. Neither List<Dog> can simply be assigned to List<Animal>.

## Change it yourself

Try unsafe insertion through a producer view and inspect the compiler error.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Lambdas, delegates, and functional interfaces](13-lambdas.md)
