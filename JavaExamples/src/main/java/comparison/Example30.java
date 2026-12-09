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

// 30-cancellation: Cooperative cancellation and interruption
// Read lessons/30-cancellation.md, then compare the matching source in the other project.
final class Example30 {
    static void run() throws Exception {
        try (var executor = Executors.newSingleThreadExecutor()) {
            var started = new CountDownLatch(1);
            var acknowledged = new CountDownLatch(1);
            var worker = executor.submit(() -> {
                started.countDown();
                try { Thread.sleep(60_000); }
                catch (InterruptedException ex) {
                    Thread.currentThread().interrupt(); // Preserve interruption policy.
                    acknowledged.countDown();
                }
            });
            if (!started.await(5, TimeUnit.SECONDS)) throw new IllegalStateException("worker did not start");
            worker.cancel(true); // Future from ExecutorService, not CompletableFuture.
            if (!acknowledged.await(5, TimeUnit.SECONDS)) throw new IllegalStateException("worker did not acknowledge");
            say("worker acknowledged cancellation");
        }
    }
    static void say(Object value) { System.out.println(value); }

}
