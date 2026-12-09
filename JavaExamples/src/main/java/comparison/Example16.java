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

// 16-lazy-evaluation: Deferred execution and stream reuse
// Read lessons/16-lazy-evaluation.md, then compare the matching source in the other project.
final class Example16 {
    static void run() throws Exception {
        var values = new ArrayList<>(List.of(1, 2));
        var query = values.stream().filter(x -> x > 1);
        values.add(3); // Before traversal; ArrayList stream is late-binding.
        say("first: " + query.count());
        try { query.count(); }
        catch (IllegalStateException ex) { say("second: stream already consumed"); }
    }
    static void say(Object value) { System.out.println(value); }

}
