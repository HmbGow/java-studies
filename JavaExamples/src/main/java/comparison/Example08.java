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

// 08-records: Records and shallow immutability
// Read lessons/08-records.md, then compare the matching source in the other project.
final class Example08 {
    static void run() throws Exception {
        var original = new Customer("Henrique", new ArrayList<>(List.of("backend")));
        var renamed = new Customer("Henry", original.tags());
        renamed.tags().add("java");
        say("original: " + original.name());
        say("renamed: " + renamed.name());
        say("shared tags: " + original.tags().size());
    }
    static void say(Object value) { System.out.println(value); }
    record Customer(String name, List<String> tags) {}
}
