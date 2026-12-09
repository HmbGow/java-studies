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

// 35-concurrent-maps: Concurrent maps and atomic per-key updates
// Read lessons/35-concurrent-maps.md, then compare the matching source in the other project.
final class Example35 {
    static void run() throws Exception {
        var counts = new ConcurrentHashMap<String, Integer>();
        try (var executor = Executors.newFixedThreadPool(4)) {
            var tasks = new ArrayList<Future<?>>();
            for (int worker = 0; worker < 4; worker++) tasks.add(executor.submit(() -> {
                for (int i = 0; i < 1000; i++) counts.merge("orders", 1, Integer::sum);
            }));
            for (var task : tasks) task.get();
        }
        say("orders: " + counts.get("orders"));
    }
    static void say(Object value) { System.out.println(value); }

}
