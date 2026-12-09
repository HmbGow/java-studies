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

// 31-timeouts: Timing out a wait versus stopping work
// Read lessons/31-timeouts.md, then compare the matching source in the other project.
final class Example31 {
    static void run() throws Exception {
        var source = new CompletableFuture<Integer>();
        try { source.copy().orTimeout(10, TimeUnit.MILLISECONDS).join(); }
        catch (CompletionException ex) {
            if (!(ex.getCause() instanceof TimeoutException)) throw ex;
            say("wait timed out");
        }
        source.complete(42);
        say("source result: " + source.join());
    }
    static void say(Object value) { System.out.println(value); }

}
