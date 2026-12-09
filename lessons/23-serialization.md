# 23-serialization: XML parsing and serialization boundaries

[Previous](22-files.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **10**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example23.cs](../CSharpExamples/Examples/Example23.cs) | [Example23.java](../JavaExamples/src/main/java/comparison/Example23.java) |

## Run from the root folder

```sh
./run.sh csharp 23
./run.sh java 23
```

On Windows use `powershell -File run.ps1 csharp 23` and `powershell -File run.ps1 java 23`.

## C# expected output

```text
id: 42
customer: Henrique
```

## Java expected output

```text
id: 42
customer: Henrique
```

## What to notice

Both parse real XML using platform libraries. External XML resources/DTDs are explicitly disabled in Java. For JSON, .NET includes System.Text.Json; Java SE 21 has no general-purpose built-in JSON object mapper. Java backend stacks commonly supply Jackson or JSON-B. This dependency-free project does not hand-roll a JSON parser.

## Change it yourself

Serialize the same DTO to JSON using System.Text.Json and your target Java framework mapper; test unknown fields and null handling.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Regular expressions and named groups](24-regex.md)
