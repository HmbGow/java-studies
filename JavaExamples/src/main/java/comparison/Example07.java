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

// 07-equality: Value equality and hash keys
// Read lessons/07-equality.md, then compare the matching source in the other project.
final class Example07 {
    static void run() throws Exception {
        var quantities = new HashMap<ProductKey, Integer>();
        quantities.put(new ProductKey("SNES", "US"), 10);
        say("quantity: " + quantities.get(new ProductKey("SNES", "US")));
    }
    static void say(Object value) { System.out.println(value); }
    record ProductKey(String console, String region) {}
}
