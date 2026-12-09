# 01-variables: Variables, primitives, and reference assignment

[Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **10**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example01.cs](../CSharpExamples/Examples/Example01.cs) | [Example01.java](../JavaExamples/src/main/java/comparison/Example01.java) |

## Run from the root folder

```sh
./run.sh csharp 01
./run.sh java 01
```

On Windows use `powershell -File run.ps1 csharp 01` and `powershell -File run.ps1 java 01`.

## C# expected output

```text
orders: 2
integer division: 2
```

## Java expected output

```text
orders: 2
integer division: 2
```

## What to notice

Both assignments copy a reference value. Java generics use wrappers such as Integer, not int. Java var infers a local type; it is not dynamic typing. Both examples use integer division.

## Change it yourself

Make a separate list copy, mutate it, and prove that the original stays unchanged.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Conditionals, loops, and switch expressions](02-control-flow.md)
