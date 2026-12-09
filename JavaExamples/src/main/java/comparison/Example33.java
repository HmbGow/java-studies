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

// 33-locking: Locks and shared-state invariants
// Read lessons/33-locking.md, then compare the matching source in the other project.
final class Example33 {
    static void run() throws Exception {
        var gate = new Object();
        int[] counter = { 0 };
        try (var executor = Executors.newFixedThreadPool(4)) {
            var tasks = new ArrayList<Future<?>>();
            for (int worker = 0; worker < 4; worker++) tasks.add(executor.submit(() -> {
                for (int i = 0; i < 1000; i++) synchronized (gate) { counter[0]++; }
            }));
            for (var task : tasks) task.get();
        }
        say("counter: " + counter[0]);
    }
    static void say(Object value) { System.out.println(value); }

}
