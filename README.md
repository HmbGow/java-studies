# ProgrammingLanguagesComparisson

A side-by-side Java transition workbook for an experienced C# backend developer.

**44 matching scenarios, 88 runnable source examples, exactly two projects.** Each pair has the same lesson number, a comparison guide, exact expected output, and a modification exercise. Some outputs deliberately differ to expose semantic differences. The root folder preserves the spelling requested.

Open **[COMPARE.html](COMPARE.html)** in your browser for an offline, searchable side-by-side reader with all 44 source pairs and explanations.

## Start here

Prerequisites: **.NET 10 SDK**, **JDK 21 or newer capable of targeting Java 21**, and a terminal. Maven is optional; Python 3.9+ is needed only for automated verification. No third-party runtime dependencies, API keys, database, or internet access are required to run the examples. The included NuGet.Config clears package sources because this project has no external packages, allowing offline restore when the required SDK/reference packs are installed. Add package sources deliberately if you later introduce dependencies. HTTP lesson 38 requires permission to bind a local loopback port.

From this folder:

```sh
./run.sh both list
./run.sh csharp 01
./run.sh java 01
./run.sh both 30
./run.sh both all
python3 verify.py
# Only in environments that prohibit loopback socket binding:
python3 verify.py --skip-http
```

`both` runs C# then Java. Open the matching source files in editor split view. Use the guide's output blocks to compare; identical scheduling or internals are never implied by identical output.

Windows:

```powershell
powershell -File run.ps1 both 01
python verify.py
```

Start with [lesson 01](lessons/01-variables.md), then follow the numbered lessons. See [the four-week route](STUDY_PLAN.md) and [the semantic differences checklist](DIFFERENCES.md).

## Project layout

- `CSharpExamples/`: one .NET console project; one ExampleNN.cs per scenario.
- `JavaExamples/`: one Java console project; one ExampleNN.java per scenario, plus a Maven descriptor for IDE import.
- `lessons/`: 44 guides with links to both implementations, expected output, caveats, and an exercise.
- `catalog.json`: the shared scenario catalog and expected per-language transcripts.
- `verify.py`: compiles both projects and validates every full output, including intended differences.

## Build without the helper

```sh
dotnet build CSharpExamples/CSharpExamples.csproj
dotnet run --project CSharpExamples -- 07
mkdir -p JavaExamples/target/classes
javac --release 21 -encoding UTF-8 -d JavaExamples/target/classes JavaExamples/src/main/java/comparison/*.java
java -cp JavaExamples/target/classes comparison.Main 07
```

Optional Maven packaging, which may download build plugins:

```sh
mvn -f JavaExamples/pom.xml package
java -jar JavaExamples/target/java-examples-1.0.0.jar 07
```

The dependency-free javac runner is the canonical path. Java code uses no preview features. Modern syntax is intentional; Java feature minimums below are for the individual example, not a promise that the whole project builds under earlier JDKs. C# is targeted and tested as a .NET 10 project, not as a compatibility sample for old C# versions.

## Course index

| Pair | Topic | Focus | Java feature minimum |
| --- | --- | --- | --- |
| 01 | [Variables, primitives, and reference assignment](lessons/01-variables.md) | Foundation | 10+ |
| 02 | [Conditionals, loops, and switch expressions](lessons/02-control-flow.md) | Foundation | 14+ |
| 03 | [Methods, overloads, and arguments](lessons/03-methods.md) | Foundation | 8+ |
| 04 | [Nulls, nullable values, and Optional](lessons/04-nullability.md) | Foundation | 8+ |
| 05 | [String equality, Unicode, and builders](lessons/05-strings.md) | Foundation | 10+ |
| 06 | [Lists, sets, maps, and missing keys](lessons/06-collections.md) | Foundation | 10+ |
| 07 | [Value equality and hash keys](lessons/07-equality.md) | Foundation | 16+ |
| 08 | [Records and shallow immutability](lessons/08-records.md) | Foundation | 16+ |
| 09 | [Inheritance and virtual dispatch](lessons/09-inheritance.md) | Foundation | 8+ |
| 10 | [Interfaces and constructor injection](lessons/10-dependency-injection.md) | Foundation | 10+ |
| 11 | [Generic methods and runtime type erasure](lessons/11-generics.md) | Foundation | 9+ |
| 12 | [Generic variance and producer/consumer roles](lessons/12-variance.md) | Foundation | 9+ |
| 13 | [Lambdas, delegates, and functional interfaces](lessons/13-lambdas.md) | Foundation | 8+ |
| 14 | [LINQ and Stream filtering and mapping](lessons/14-pipelines.md) | Foundation | 16+ |
| 15 | [Grouping, aggregation, and duplicate keys](lessons/15-grouping.md) | Foundation | 16+ |
| 16 | [Deferred execution and stream reuse](lessons/16-lazy-evaluation.md) | Foundation | 10+ |
| 17 | [Sealed hierarchies and pattern matching](lessons/17-pattern-matching.md) | Foundation | 21+ |
| 18 | [Checked and unchecked exceptions](lessons/18-exceptions.md) | Foundation | 8+ |
| 19 | [Deterministic resource cleanup](lessons/19-resource-cleanup.md) | Foundation | 10+ |
| 20 | [Decimal arithmetic and rounding](lessons/20-money.md) | Foundation | 10+ |
| 21 | [Instants, offsets, and calendar dates](lessons/21-dates.md) | Foundation | 10+ |
| 22 | [UTF-8 files and cleanup](lessons/22-files.md) | Foundation | 11+ |
| 23 | [XML parsing and serialization boundaries](lessons/23-serialization.md) | Foundation | 10+ |
| 24 | [Regular expressions and named groups](lessons/24-regex.md) | Foundation | 10+ |
| 25 | [Reflection and member discovery](lessons/25-reflection.md) | Foundation | 16+ |
| 26 | [Attributes and runtime annotations](lessons/26-metadata.md) | Foundation | 10+ |
| 27 | [Task/await and CompletableFuture composition](lessons/27-async-composition.md) | Advanced | 10+ |
| 28 | [Concurrent fan-out and ordered aggregation](lessons/28-fan-out.md) | Advanced | 21+ |
| 29 | [Partial results and exception recovery](lessons/29-partial-failure.md) | Advanced | 10+ |
| 30 | [Cooperative cancellation and interruption](lessons/30-cancellation.md) | Advanced | 21+ |
| 31 | [Timing out a wait versus stopping work](lessons/31-timeouts.md) | Advanced | 10+ |
| 32 | [CPU work and virtual-thread blocking work](lessons/32-execution-model.md) | Advanced | 21+ |
| 33 | [Locks and shared-state invariants](lessons/33-locking.md) | Advanced | 21+ |
| 34 | [Atomic counters and compare-and-swap](lessons/34-atomics.md) | Advanced | 10+ |
| 35 | [Concurrent maps and atomic per-key updates](lessons/35-concurrent-maps.md) | Advanced | 21+ |
| 36 | [Semaphores and downstream concurrency limits](lessons/36-bounded-concurrency.md) | Advanced | 21+ |
| 37 | [Bounded channels and blocking queues](lessons/37-producer-consumer.md) | Advanced | 21+ |
| 38 | [Real HTTP calls against a local test server](lessons/38-http.md) | Backend | 21+ |
| 39 | [Bounded retries and transient failures](lessons/39-retry.md) | Backend | 8+ |
| 40 | [Atomic commit boundaries with an in-memory model](lessons/40-transaction-boundary.md) | Backend | 16+ |
| 41 | [Explicit outcomes with records and sealed types](lessons/41-result-types.md) | Backend | 21+ |
| 42 | [Concurrent idempotent requests with payload validation](lessons/42-idempotency.md) | Backend | 21+ |
| 43 | [Read-only views versus defensive snapshots](lessons/43-immutable-snapshots.md) | Foundation | 10+ |
| 44 | [Comparators and deterministic multi-key sorting](lessons/44-sorting.md) | Foundation | 16+ |

## Scope and honest boundaries

These are small, executable comparisons of language and standard-library behavior. The more advanced examples cover concurrency, cancellation, backpressure, actual HTTP, retries, explicit outcomes, and process-local idempotency. They include cleanup and failure handling appropriate to their scope.

Lesson 40 is explicitly an **in-memory atomic commit model**, not a real database transaction. Lesson 42 is explicitly **process-local idempotency**, not durable exactly-once processing. The HTTP responder is a test fixture. They are learning examples, not production-ready services.

This pair of projects does not implement ASP.NET Core versus Spring Boot, EF Core versus Hibernate, JWT authentication, or distributed messaging. Those are the next layer after identifying the employer's framework/version. The guides identify these boundaries instead of pretending that unrelated standard APIs are interchangeable. Java SE has no built-in general JSON mapper; the XML lesson uses platform libraries and gives a JSON extension exercise rather than inventing a parser.

## How to use a pair

1. Read C# and predict its output.
2. Read Java and mark unfamiliar syntax/APIs.
3. Run each, compare exact output, then read the explanation.
4. Complete the modification exercise in both languages.
5. Close Java and reproduce it using only C# as your reference.
6. Explain exception behavior, resource ownership, and thread usage aloud where relevant.

Do not memorize line-by-line translations. Several examples deliberately choose different idioms and explain why.

## Primary references

- [Dev.java language and API learning](https://dev.java/learn/)
- [Java 21 API documentation](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Java generics erasure](https://dev.java/learn/generics/type-erasure/)
- [Java Stream](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/stream/Stream.html)
- [Java CompletableFuture, including cancellation semantics](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/CompletableFuture.html)
- [Java executors](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/Executors.html)
- [Java HTTP client](https://docs.oracle.com/en/java/javase/21/docs/api/java.net.http/java/net/http/HttpClient.html)
- [C# language reference](https://learn.microsoft.com/en-us/dotnet/csharp/language-reference/)
- [C# async programming](https://learn.microsoft.com/en-us/dotnet/csharp/asynchronous-programming/)
- [Spring bean scopes](https://docs.spring.io/spring-framework/reference/core/beans/factory-scopes.html)
- [Spring declarative transactions](https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/annotations.html)

See [VALIDATION.md](VALIDATION.md) for the actual verification result and limitations.
