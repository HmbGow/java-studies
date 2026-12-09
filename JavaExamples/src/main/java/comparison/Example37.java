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

// 37-producer-consumer: Bounded channels and blocking queues
// Read lessons/37-producer-consumer.md, then compare the matching source in the other project.
final class Example37 {
    static void run() throws Exception {
        var queue = new ArrayBlockingQueue<Integer>(2);
        try (var executor = Executors.newFixedThreadPool(2)) {
            var producer = executor.submit(() -> {
                try { for (int i = 1; i <= 3; i++) queue.put(i); queue.put(-1); }
                catch (InterruptedException ex) { Thread.currentThread().interrupt(); throw new RuntimeException(ex); }
            });
            var consumer = executor.submit(() -> {
                int sum = 0;
                for (int item; (item = queue.take()) != -1;) sum += item;
                return sum;
            });
            producer.get();
            say("sum: " + consumer.get());
        }
    }
    static void say(Object value) { System.out.println(value); }

}
