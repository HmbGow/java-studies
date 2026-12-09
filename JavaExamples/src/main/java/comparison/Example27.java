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

// 27-async-composition: Task/await and CompletableFuture composition
// Read lessons/27-async-composition.md, then compare the matching source in the other project.
final class Example27 {
    static void run() throws Exception {
        var answer = CompletableFuture.completedFuture(21).thenApply(value -> value * 2);
        say("answer: " + answer.join()); // Blocking boundary at this console entry point.
    }
    static void say(Object value) { System.out.println(value); }

}
