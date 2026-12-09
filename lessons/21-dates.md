# 21-dates: Instants, offsets, and calendar dates

[Previous](20-money.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **10**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example21.cs](../CSharpExamples/Examples/Example21.cs) | [Example21.java](../JavaExamples/src/main/java/comparison/Example21.java) |

## Run from the root folder

```sh
./run.sh csharp 21
./run.sh java 21
```

On Windows use `powershell -File run.ps1 csharp 21` and `powershell -File run.ps1 java 21`.

## C# expected output

```text
UTC hour: 18
offset hour: 15
days: 1
```

## Java expected output

```text
UTC hour: 18
offset hour: 15
days: 1
```

## What to notice

Instant represents a point on the timeline. LocalDate has no time zone. DateTimeOffset/OffsetDateTime contain offsets, not a full regional time-zone rule set. Use ZoneId/TimeZoneInfo for regional transitions rather than assuming a permanent offset.

## Change it yourself

Convert the instant with America/Sao_Paulo and explain why a local date alone cannot identify an instant.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: UTF-8 files and cleanup](22-files.md)
