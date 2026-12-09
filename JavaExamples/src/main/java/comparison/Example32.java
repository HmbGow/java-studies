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

// 32-execution-model: CPU work and virtual-thread blocking work
// Read lessons/32-execution-model.md, then compare the matching source in the other project.
final class Example32 {
    static void run() throws Exception {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var result = executor.submit(() -> {
                Thread.sleep(10); // Blocking-style wait on a virtual thread.
                return IntStream.rangeClosed(1, 100).sum();
            });
            say("sum: " + result.get());
            say("model: virtual thread with blocking-style wait");
        }
    }
    static void say(Object value) { System.out.println(value); }

}
