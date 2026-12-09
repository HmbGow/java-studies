using Comparison;

var examples = new (string Id, string Title, Func<Task> Run)[] {
        ("01-variables", "Variables, primitives, and reference assignment", Example01.Run),
        ("02-control-flow", "Conditionals, loops, and switch expressions", Example02.Run),
        ("03-methods", "Methods, overloads, and arguments", Example03.Run),
        ("04-nullability", "Nulls, nullable values, and Optional", Example04.Run),
        ("05-strings", "String equality, Unicode, and builders", Example05.Run),
        ("06-collections", "Lists, sets, maps, and missing keys", Example06.Run),
        ("07-equality", "Value equality and hash keys", Example07.Run),
        ("08-records", "Records and shallow immutability", Example08.Run),
        ("09-inheritance", "Inheritance and virtual dispatch", Example09.Run),
        ("10-dependency-injection", "Interfaces and constructor injection", Example10.Run),
        ("11-generics", "Generic methods and runtime type erasure", Example11.Run),
        ("12-variance", "Generic variance and producer/consumer roles", Example12.Run),
        ("13-lambdas", "Lambdas, delegates, and functional interfaces", Example13.Run),
        ("14-pipelines", "LINQ and Stream filtering and mapping", Example14.Run),
        ("15-grouping", "Grouping, aggregation, and duplicate keys", Example15.Run),
        ("16-lazy-evaluation", "Deferred execution and stream reuse", Example16.Run),
        ("17-pattern-matching", "Sealed hierarchies and pattern matching", Example17.Run),
        ("18-exceptions", "Checked and unchecked exceptions", Example18.Run),
        ("19-resource-cleanup", "Deterministic resource cleanup", Example19.Run),
        ("20-money", "Decimal arithmetic and rounding", Example20.Run),
        ("21-dates", "Instants, offsets, and calendar dates", Example21.Run),
        ("22-files", "UTF-8 files and cleanup", Example22.Run),
        ("23-serialization", "XML parsing and serialization boundaries", Example23.Run),
        ("24-regex", "Regular expressions and named groups", Example24.Run),
        ("25-reflection", "Reflection and member discovery", Example25.Run),
        ("26-metadata", "Attributes and runtime annotations", Example26.Run),
        ("27-async-composition", "Task/await and CompletableFuture composition", Example27.Run),
        ("28-fan-out", "Concurrent fan-out and ordered aggregation", Example28.Run),
        ("29-partial-failure", "Partial results and exception recovery", Example29.Run),
        ("30-cancellation", "Cooperative cancellation and interruption", Example30.Run),
        ("31-timeouts", "Timing out a wait versus stopping work", Example31.Run),
        ("32-execution-model", "CPU work and virtual-thread blocking work", Example32.Run),
        ("33-locking", "Locks and shared-state invariants", Example33.Run),
        ("34-atomics", "Atomic counters and compare-and-swap", Example34.Run),
        ("35-concurrent-maps", "Concurrent maps and atomic per-key updates", Example35.Run),
        ("36-bounded-concurrency", "Semaphores and downstream concurrency limits", Example36.Run),
        ("37-producer-consumer", "Bounded channels and blocking queues", Example37.Run),
        ("38-http", "Real HTTP calls against a local test server", Example38.Run),
        ("39-retry", "Bounded retries and transient failures", Example39.Run),
        ("40-transaction-boundary", "Atomic commit boundaries with an in-memory model", Example40.Run),
        ("41-result-types", "Explicit outcomes with records and sealed types", Example41.Run),
        ("42-idempotency", "Concurrent idempotent requests with payload validation", Example42.Run),
        ("43-immutable-snapshots", "Read-only views versus defensive snapshots", Example43.Run),
        ("44-sorting", "Comparators and deterministic multi-key sorting", Example44.Run),
};
string selection = args.Length == 0 ? "list" : args[0];
if (args.Length > 1) { Console.Error.WriteLine("Supply one selection: list, all, number, or full ID."); return 2; }
if (selection == "list") {
    foreach (var example in examples) Console.WriteLine($"{example.Id} | {example.Title}");
    return 0;
}
var chosen = selection == "all" ? examples : examples.Where(e => e.Id == selection || e.Id.Split('-')[0] == selection.PadLeft(2, '0')).ToArray();
if (chosen.Length == 0) { Console.Error.WriteLine($"Unknown example: {selection}"); return 2; }
try {
    foreach (var example in chosen) {
        Console.WriteLine($"=== {example.Id} ===");
        await example.Run();
    }
    return 0;
} catch (Exception ex) { Console.Error.WriteLine(ex); return 1; }
