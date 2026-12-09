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

// 28-fan-out: Concurrent fan-out and ordered aggregation
// Read lessons/28-fan-out.md, then compare the matching source in the other project.
final class Example28 {
    static void run() throws Exception {
        try (var executor = Executors.newFixedThreadPool(2)) {
            var a = CompletableFuture.supplyAsync(() -> 10, executor);
            var b = CompletableFuture.supplyAsync(() -> 20, executor);
            var sum = a.thenCombine(b, Integer::sum);
            say("sum: " + sum.join());
        }
    }
    static void say(Object value) { System.out.println(value); }

}
