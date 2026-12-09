# 20-money: Decimal arithmetic and rounding

[Previous](19-resource-cleanup.md) · [Course index](../README.md)

## Goal

Run the same scenario in both languages and explain the observable behavior. Minimum Java feature level for this file: **10**. The whole project targets Java 21. C# examples target .NET 10 and use modern syntax.

## Open side by side

| C# | Java |
| --- | --- |
| [Example20.cs](../CSharpExamples/Examples/Example20.cs) | [Example20.java](../JavaExamples/src/main/java/comparison/Example20.java) |

## Run from the root folder

```sh
./run.sh csharp 20
./run.sh java 20
```

On Windows use `powershell -File run.ps1 csharp 20` and `powershell -File run.ps1 java 20`.

## C# expected output

```text
21.89
numeric equality: true
```

## Java expected output

```text
21.89
numeric equality: true
```

## What to notice

BigDecimal is arbitrary precision with explicit scale; C# decimal has bounded precision/range. BigDecimal.equals includes scale, while compareTo compares numeric value. Currency, rounding stage, and rounding mode are domain decisions. HALF_UP and AwayFromZero match these midpoint cases.

## Change it yourself

Compare BigDecimal equals versus compareTo and test negative midpoint rounding.

## Explain before moving on

1. Which parts solve the same problem, and which have different language/runtime semantics?
2. What happens with missing input, failure, or concurrent access where relevant?
3. Could you write the Java version again with only the C# source open?

[Next: Instants, offsets, and calendar dates](21-dates.md)
