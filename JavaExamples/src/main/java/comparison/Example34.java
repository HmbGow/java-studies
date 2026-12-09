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

// 34-atomics: Atomic counters and compare-and-swap
// Read lessons/34-atomics.md, then compare the matching source in the other project.
final class Example34 {
    static void run() throws Exception {
        var state = new AtomicInteger(0);
        boolean won = state.compareAndSet(0, 1);
        say("won: " + won);
        say("state: " + state.get());
    }
    static void say(Object value) { System.out.println(value); }

}
