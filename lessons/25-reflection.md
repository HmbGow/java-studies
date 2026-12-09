# 25-reflection: Reflection and member discovery

[Previous](24-regex.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **16**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example25.cs](../CSharpExamples/Examples/Example25.cs) | [Example25.java](../JavaExamples/src/main/java/comparison/Example25.java) |

## Run from the root folder

```sh
./run.sh csharp 25
./run.sh java 25
```

On Windows use `powershell -File run.ps1 csharp 25` and `powershell -File run.ps1 java 25`.

## C# expected output

```text
Henrique
```

## Java expected output

```text
Henrique
```

## What to notice

C# properties are metadata members; Java record accessors are methods. Reflection is runtime work and can interact with access restrictions and trimming/native compilation. Cache metadata when justified; do not assume every framework discovers everything the same way.

## Change it yourself

Discover constructor parameters in both languages without invoking private members.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Attributes and runtime annotations](26-metadata.md)
