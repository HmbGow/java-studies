# 36-bounded-concurrency: Semaphores and downstream concurrency limits

[Previous](35-concurrent-maps.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **21**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example36.cs](../CSharpExamples/Examples/Example36.cs) | [Example36.java](../JavaExamples/src/main/java/comparison/Example36.java) |

## Run from the root folder

```sh
./run.sh csharp 36
./run.sh java 36
```

On Windows use `powershell -File run.ps1 csharp 36` and `powershell -File run.ps1 java 36`.

## C# expected output

```text
within limit: true
```

## Java expected output

```text
within limit: true
```

## What to notice

SemaphoreSlim.WaitAsync suspends the asynchronous operation; Java Semaphore.acquire blocks the calling thread, which here is virtual. Release only after successful acquisition, always in finally. A concurrency cap is not a requests-per-second rate limit or a bounded waiting queue.

## Change it yourself

Add a bounded wait and report rejected work separately from failed downstream work.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Bounded channels and blocking queues](37-producer-consumer.md)
