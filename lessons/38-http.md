# 38-http: Real HTTP calls against a local test server

[Previous](37-producer-consumer.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **21**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example38.cs](../CSharpExamples/Examples/Example38.cs) | [Example38.java](../JavaExamples/src/main/java/comparison/Example38.java) |

## Run from the root folder

```sh
./run.sh csharp 38
./run.sh java 38
```

On Windows use `powershell -File run.ps1 csharp 38` and `powershell -File run.ps1 java 38`.

## C# expected output

```text
status: 200
order: 42
```

## Java expected output

```text
status: 200
order: 42
```

## What to notice

This example makes a real loopback HTTP request, with no external network dependency. The tiny C# TCP responder exists only as a test fixture; it is not a general HTTP implementation. Java sendAsync returns a CompletableFuture; console join blocks at the outer boundary. In production reuse appropriately configured HTTP clients/handlers rather than constructing one per request. Java HTTP errors do not automatically become exceptions.

## Change it yourself

Return 503 and implement an explicit status policy in both clients. Explain connect timeout versus overall request timeout.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Bounded retries and transient failures](39-retry.md)
