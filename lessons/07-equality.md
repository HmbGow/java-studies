# 07-equality: Value equality and hash keys

[Previous](06-collections.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **16**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example07.cs](../CSharpExamples/Examples/Example07.cs) | [Example07.java](../JavaExamples/src/main/java/comparison/Example07.java) |

## Run from the root folder

```sh
./run.sh csharp 07
./run.sh java 07
```

On Windows use `powershell -File run.ps1 csharp 07` and `powershell -File run.ps1 java 07`.

## C# expected output

```text
quantity: 10
```

## Java expected output

```text
quantity: 10
```

## What to notice

Records generate component-based equality and hashing. Custom classes must implement a compatible equality/hash contract. Never mutate equality-relevant key state after insertion. Java records are reference types; arrays inside records still compare by reference.

## Change it yourself

Replace the record with a class and implement equality/hash explicitly in both languages.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Records and shallow immutability](08-records.md)
