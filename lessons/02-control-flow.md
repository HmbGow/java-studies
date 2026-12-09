# 02-control-flow: Conditionals, loops, and switch expressions

[Previous](01-variables.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **14**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example02.cs](../CSharpExamples/Examples/Example02.cs) | [Example02.java](../JavaExamples/src/main/java/comparison/Example02.java) |

## Run from the root folder

```sh
./run.sh csharp 02
./run.sh java 02
```

On Windows use `powershell -File run.ps1 csharp 02` and `powershell -File run.ps1 java 02`.

## C# expected output

```text
total: 10
large
```

## Java expected output

```text
total: 10
large
```

## What to notice

The C# switch uses a relational pattern. This Java switch matches constants; use an if for an arbitrary numeric range. Arrow switch syntax is final from Java 14. Do not infer equivalent predicates from this single input.

## Change it yourself

Change the total to 9 and make both implementations classify every total greater than 5 as large.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Methods, overloads, and arguments](03-methods.md)
