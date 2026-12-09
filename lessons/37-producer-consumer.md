# 37-producer-consumer: Bounded channels and blocking queues

[Previous](36-bounded-concurrency.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **21**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example37.cs](../CSharpExamples/Examples/Example37.cs) | [Example37.java](../JavaExamples/src/main/java/comparison/Example37.java) |

## Run from the root folder

```sh
./run.sh csharp 37
./run.sh java 37
```

On Windows use `powershell -File run.ps1 csharp 37` and `powershell -File run.ps1 java 37`.

## C# expected output

```text
sum: 6
```

## Java expected output

```text
sum: 6
```

## What to notice

Both use capacity two to apply backpressure. Channel supports asynchronous waits and explicit completion. BlockingQueue blocks and has no built-in completion signal; -1 is a reserved sentinel for this single-consumer toy protocol. Real pipelines need coordinated failure, cancellation, and multi-consumer shutdown.

## Change it yourself

Add producer failure and ensure the consumer terminates rather than waiting forever.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Real HTTP calls against a local test server](38-http.md)
