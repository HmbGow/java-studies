# Differences that can produce real bugs

| C# habit | Java adjustment | Examples |
| --- | --- | --- |
| String == compares text | Use equals/Objects.equals for references | 05, 07 |
| List<int> | List<Integer>; null unboxing can throw | 01, 04, 11 |
| Constructed generic types retain runtime arguments | Type erasure; learn bounds and wildcards | 11, 12 |
| Captured locals can be reassigned | Captured Java locals must be effectively final | 13 |
| Re-enumerate an IEnumerable | Create a fresh Stream after consumption | 14–16 |
| ToList gives a mutable List | Stream.toList gives an unmodifiable list | 14, 43 |
| Records solve immutability | Both record examples can share mutable nested state | 08, 43 |
| Checked exceptions are unfamiliar | Catch or declare checked failures | 18 |
| using/await using | try-with-resources; no matching Java async cleanup syntax | 19 |
| decimal numeric equality | BigDecimal.equals includes scale; compareTo is numeric | 20 |
| Task implies a specific thread | Task/future represents completion, not a universal thread mapping | 27–32 |
| join looks like await | Java join blocks the caller | 27–31, 38 |
| Timeout must stop work | It can only terminate the wait; cancellation is separate | 30, 31 |
| cancel(true) always interrupts | Executor Future and CompletableFuture differ | 30 |
| Volatile makes increment safe | Increment is a compound operation; use locks/atomics | 33, 34 |
| Thread-safe map makes a sequence atomic | Use atomic per-key operations; callbacks have API-specific rules | 35 |
| Virtual threads remove resource limits | Downstream concurrency and connection limits still apply | 32, 36 |
| Read-only interface means frozen data | Wrapper views can reflect underlying mutations | 43 |

## Java library/platform layering

Java is the language; JVM is the managed runtime; JDK is the development kit. Spring is a framework. JPA is a persistence specification; Hibernate is an implementation; Spring Data JPA adds repository abstractions. These layers must not be treated as synonyms.

## Framework topics to map next

| .NET responsibility | Java topic to learn after the language |
| --- | --- |
| ASP.NET Core endpoint pipeline | Spring MVC request dispatch, filters/interceptors/advice |
| DI lifetimes | Spring bean scopes; singleton by default per bean definition/container |
| Options binding | ConfigurationProperties and configuration precedence |
| EF Core tracking/transactions | JPA persistence context, Hibernate, Spring transaction boundaries |
| Built-in JSON serialization | Framework-provided Jackson or JSON-B configuration |
| Authentication/authorization | Target framework's security integration |
| Health and metrics | Actuator/Micrometer if Spring Boot |

These frameworks are not dependencies of the two included console projects. Confirm actual versions before selecting tutorials. In Spring's default proxy model, self-invocation bypasses transaction interception; default rollback rules distinguish checked and unchecked exceptions. The in-memory lesson cannot validate framework behavior.
