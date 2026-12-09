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

// 36-bounded-concurrency: Semaphores and downstream concurrency limits
// Read lessons/36-bounded-concurrency.md, then compare the matching source in the other project.
final class Example36 {
    static void run() throws Exception {
        var gate = new Semaphore(2);
        var active = new AtomicInteger();
        var maximum = new AtomicInteger();
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var tasks = new ArrayList<Future<?>>();
            for (int i = 0; i < 8; i++) tasks.add(executor.submit(() -> {
                gate.acquire();
                try {
                    int current = active.incrementAndGet();
                    maximum.accumulateAndGet(current, Math::max);
                    Thread.sleep(10);
                    return 0;
                } finally { active.decrementAndGet(); gate.release(); }
            }));
            for (var task : tasks) task.get();
        }
        say("within limit: " + (maximum.get() <= 2 && maximum.get() > 0));
    }
    static void say(Object value) { System.out.println(value); }

}
