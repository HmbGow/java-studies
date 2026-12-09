# 08-records: Records and shallow immutability

[Previous](07-equality.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **16**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example08.cs](../CSharpExamples/Examples/Example08.cs) | [Example08.java](../JavaExamples/src/main/java/comparison/Example08.java) |

## Run from the root folder

```sh
./run.sh csharp 08
./run.sh java 08
```

On Windows use `powershell -File run.ps1 csharp 08` and `powershell -File run.ps1 java 08`.

## C# expected output

```text
original: Henrique
renamed: Henry
shared tags: 2
```

## Java expected output

```text
original: Henrique
renamed: Henry
shared tags: 2
```

## What to notice

C# with performs a shallow copy. Java has no equivalent with expression here; constructing another record also shares the supplied list. A final reference or init-only property does not freeze the referenced object.

## Change it yourself

Defensively copy the list and expose an immutable snapshot.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Inheritance and virtual dispatch](09-inheritance.md)
