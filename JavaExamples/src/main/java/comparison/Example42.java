package comparison;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.function.*;
import java.util.stream.*;
import java.io.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.math.*;
import java.time.*;
import java.util.regex.*;
import java.lang.annotation.*;

// 42-idempotency: Concurrent idempotent requests with payload validation
// Read lessons/42-idempotency.md, then compare the matching source in the other project.
final class Example42 {
    static void run() throws Exception {
        var processor = new Processor();
        var results = new ArrayList<Integer>();
        try (var executor = Executors.newFixedThreadPool(4)) {
            var tasks = new ArrayList<Future<Integer>>();
            for (int i = 0; i < 8; i++) tasks.add(executor.submit(() -> processor.process("key-1", 100)));
            for (var task : tasks) results.add(task.get());
        }
        say("unique results: " + new HashSet<>(results).size());
        say("executions: " + processor.executions());
        try { processor.process("key-1", 200); }
        catch (IllegalStateException ex) { say("payload conflict"); }
    }
    static void say(Object value) { System.out.println(value); }
    static final class Processor {
        private record Completed(int amount, int receipt) {}
        private final Map<String, Completed> completed = new HashMap<>();
        private int executions;
        synchronized int executions() { return executions; }
        synchronized int process(String key, int amount) {
            var previous = completed.get(key);
            if (previous != null) {
                if (previous.amount() != amount) throw new IllegalStateException("key payload mismatch");
                return previous.receipt();
            }
            int receipt = ++executions;
            completed.put(key, new Completed(amount, receipt));
            return receipt;
        }
    }
}
