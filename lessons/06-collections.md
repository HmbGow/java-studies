# 06-collections: Lists, sets, maps, and missing keys

[Previous](05-strings.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **10**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example06.cs](../CSharpExamples/Examples/Example06.cs) | [Example06.java](../JavaExamples/src/main/java/comparison/Example06.java) |

## Run from the root folder

```sh
./run.sh csharp 06
./run.sh java 06
```

On Windows use `powershell -File run.ps1 csharp 06` and `powershell -File run.ps1 java 06`.

## C# expected output

```text
distinct: 2
Ana: 2
missing: false
```

## Java expected output

```text
distinct: 2
Ana: 2
missing: false
```

## What to notice

Dictionary index lookup throws for a missing key; HashMap.get returns null. HashMap permits null keys/values, ConcurrentHashMap does not. Hash-based iteration order is not a portable sorting guarantee.

## Change it yourself

Implement word frequencies and print keys in explicitly sorted order.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Value equality and hash keys](07-equality.md)
