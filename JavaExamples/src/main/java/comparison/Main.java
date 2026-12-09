package comparison;
import java.util.*;
public final class Main {
    @FunctionalInterface interface Runner { void run() throws Exception; }
    record Example(String id, String title, Runner runner) {}
    static final List<Example> EXAMPLES = List.of(
        new Example("01-variables", "Variables, primitives, and reference assignment", Example01::run),
        new Example("02-control-flow", "Conditionals, loops, and switch expressions", Example02::run),
        new Example("03-methods", "Methods, overloads, and arguments", Example03::run),
        new Example("04-nullability", "Nulls, nullable values, and Optional", Example04::run),
        new Example("05-strings", "String equality, Unicode, and builders", Example05::run),
        new Example("06-collections", "Lists, sets, maps, and missing keys", Example06::run),
        new Example("07-equality", "Value equality and hash keys", Example07::run),
        new Example("08-records", "Records and shallow immutability", Example08::run),
        new Example("09-inheritance", "Inheritance and virtual dispatch", Example09::run),
        new Example("10-dependency-injection", "Interfaces and constructor injection", Example10::run),
        new Example("11-generics", "Generic methods and runtime type erasure", Example11::run),
        new Example("12-variance", "Generic variance and producer/consumer roles", Example12::run),
        new Example("13-lambdas", "Lambdas, delegates, and functional interfaces", Example13::run),
        new Example("14-pipelines", "LINQ and Stream filtering and mapping", Example14::run),
        new Example("15-grouping", "Grouping, aggregation, and duplicate keys", Example15::run),
        new Example("16-lazy-evaluation", "Deferred execution and stream reuse", Example16::run),
        new Example("17-pattern-matching", "Sealed hierarchies and pattern matching", Example17::run),
        new Example("18-exceptions", "Checked and unchecked exceptions", Example18::run),
        new Example("19-resource-cleanup", "Deterministic resource cleanup", Example19::run),
        new Example("20-money", "Decimal arithmetic and rounding", Example20::run),
        new Example("21-dates", "Instants, offsets, and calendar dates", Example21::run),
        new Example("22-files", "UTF-8 files and cleanup", Example22::run),
        new Example("23-serialization", "XML parsing and serialization boundaries", Example23::run),
        new Example("24-regex", "Regular expressions and named groups", Example24::run),
        new Example("25-reflection", "Reflection and member discovery", Example25::run),
        new Example("26-metadata", "Attributes and runtime annotations", Example26::run),
        new Example("27-async-composition", "Task/await and CompletableFuture composition", Example27::run),
        new Example("28-fan-out", "Concurrent fan-out and ordered aggregation", Example28::run),
        new Example("29-partial-failure", "Partial results and exception recovery", Example29::run),
        new Example("30-cancellation", "Cooperative cancellation and interruption", Example30::run),
        new Example("31-timeouts", "Timing out a wait versus stopping work", Example31::run),
        new Example("32-execution-model", "CPU work and virtual-thread blocking work", Example32::run),
        new Example("33-locking", "Locks and shared-state invariants", Example33::run),
        new Example("34-atomics", "Atomic counters and compare-and-swap", Example34::run),
        new Example("35-concurrent-maps", "Concurrent maps and atomic per-key updates", Example35::run),
        new Example("36-bounded-concurrency", "Semaphores and downstream concurrency limits", Example36::run),
        new Example("37-producer-consumer", "Bounded channels and blocking queues", Example37::run),
        new Example("38-http", "Real HTTP calls against a local test server", Example38::run),
        new Example("39-retry", "Bounded retries and transient failures", Example39::run),
        new Example("40-transaction-boundary", "Atomic commit boundaries with an in-memory model", Example40::run),
        new Example("41-result-types", "Explicit outcomes with records and sealed types", Example41::run),
        new Example("42-idempotency", "Concurrent idempotent requests with payload validation", Example42::run),
        new Example("43-immutable-snapshots", "Read-only views versus defensive snapshots", Example43::run),
        new Example("44-sorting", "Comparators and deterministic multi-key sorting", Example44::run)
    );
    public static void main(String[] args) {
        if (args.length > 1) { System.err.println("Supply one selection: list, all, number, or full ID."); System.exit(2); }
        String selection = args.length == 0 ? "list" : args[0];
        if (selection.equals("list")) {
            EXAMPLES.forEach(e -> System.out.println(e.id() + " | " + e.title())); return;
        }
        String number = selection.matches("[0-9]{1,2}") ? String.format(Locale.ROOT, "%02d", Integer.parseInt(selection)) : selection;
        var chosen = EXAMPLES.stream().filter(e -> selection.equals("all") || e.id().equals(selection) || e.id().split("-")[0].equals(number)).toList();
        if (chosen.isEmpty()) { System.err.println("Unknown example: " + selection); System.exit(2); }
        try {
            for (var e : chosen) { System.out.println("=== " + e.id() + " ==="); e.runner().run(); }
        } catch (Exception ex) { ex.printStackTrace(); System.exit(1); }
    }
}
