# 11-generics: Generic methods and runtime type erasure

[Previous](10-dependency-injection.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **9**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example11.cs](../CSharpExamples/Examples/Example11.cs) | [Example11.java](../JavaExamples/src/main/java/comparison/Example11.java) |

## Run from the root folder

```sh
./run.sh csharp 11
./run.sh java 11
```

On Windows use `powershell -File run.ps1 csharp 11` and `powershell -File run.ps1 java 11`.

## C# expected output

```text
first: 7
same runtime generic type: false
```

## Java expected output

```text
first: 7
same runtime generic type: true
```

## What to notice

The final output intentionally differs: C# false; Java true. .NET constructed generic types retain type arguments; Java generally erases them. Java Class objects here cannot distinguish ArrayList<String> from ArrayList<Integer>. Some declaration metadata still survives erasure.

## Change it yourself

Explain why Java cannot use new T() or instanceof List<String>; compare with C# generic constraints.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Generic variance and producer/consumer roles](12-variance.md)
